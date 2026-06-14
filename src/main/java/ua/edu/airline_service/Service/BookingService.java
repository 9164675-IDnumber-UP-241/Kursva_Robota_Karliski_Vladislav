package ua.edu.airline_service.Service;

import org.springframework.stereotype.Service;
import ua.edu.airline_service.Entity.Booking;
import ua.edu.airline_service.Entity.BookingStatus;
import ua.edu.airline_service.Entity.Flight;
import ua.edu.airline_service.Entity.Passenger;
import ua.edu.airline_service.Repository.BookingRepository;
import ua.edu.airline_service.Repository.FlightRepository;
import ua.edu.airline_service.Repository.PassengerRepository;
import ua.edu.airline_service.dto.*;
import ua.edu.airline_service.exception.ResourceNotFoundException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final FlightRepository flightRepository;

    public BookingService(BookingRepository bookingRepository,
                          PassengerRepository passengerRepository,
                          FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.flightRepository = flightRepository;
    }

    public BookingResponse save(BookingCreateRequest request) {
        // Бізнес-правило №2: Перевірка існування пасажира та рейсу
        Passenger passenger = passengerRepository.findById(request.passengerId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося створити бронювання: пасажира з ID " + request.passengerId() + " не знайдено"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося створити бронювання: рейс з ID " + request.flightId() + " не знайдено"));

        Booking booking = new Booking();
        booking.setPassenger(passenger);
        booking.setFlights(List.of(flight));
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus(BookingStatus.CONFIRMED);

        Booking saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    public BookingResponse findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання з ID " + id + " не знайдено"));
        return mapToResponse(booking);
    }

    public List<BookingResponse> getAll() {
        return bookingRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public BookingResponse update(Long id, BookingUpdateRequest request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання з ID " + id + " не знайдено"));

        // Бізнес-правило №2 для операції оновлення
        Passenger passenger = passengerRepository.findById(request.passengerId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося оновити бронювання: пасажира з ID " + request.passengerId() + " не знайдено"));

        Flight flight = flightRepository.findById(request.flightId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося оновити бронювання: рейс з ID " + request.flightId() + " не знайдено"));

        booking.setPassenger(passenger);
        booking.setFlights(List.of(flight));
        booking.setStatus(BookingStatus.CONFIRMED);

        Booking updated = bookingRepository.save(booking);
        return mapToResponse(updated);
    }

    public List<BookingResponse> getByPassengerId(Long passengerId) {
        passengerRepository.findById(passengerId)
                .orElseThrow(() -> new ResourceNotFoundException("Пасажира з ID " + passengerId + " не знайдено"));
        return bookingRepository.findByPassengerId(passengerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося видалити: бронювання з ID " + id + " не існує"));
        bookingRepository.delete(booking);
    }

    private BookingResponse mapToResponse(Booking booking) {
        PassengerResponse passengerDTO = null;
        if (booking.getPassenger() != null) {
            passengerDTO = new PassengerResponse(
                    booking.getPassenger().getId(),
                    booking.getPassenger().getFirstName(),
                    booking.getPassenger().getLastName(),
                    booking.getPassenger().getEmail(),
                    booking.getPassenger().getPassportNumber()
            );
        }

        List<FlightResponse> flightDTOs = List.of();
        if (booking.getFlights() != null) {
            flightDTOs = booking.getFlights().stream().map(flight -> {
                AircraftResponse aircraftDTO = null;
                if (flight.getAircraft() != null) {
                    aircraftDTO = new AircraftResponse(
                            flight.getAircraft().getId(),
                            flight.getAircraft().getModel(),
                            flight.getAircraft().getCapacity(),
                            flight.getAircraft().getManufacturer()
                    );
                }
                return new FlightResponse(
                        flight.getId(),
                        flight.getFlightNumber(),
                        flight.getDepartureCity(),
                        flight.getArrivalCity(),
                        flight.getDepartureTime(),
                        aircraftDTO
                );
            }).collect(Collectors.toList());
        }

        return new BookingResponse(
                booking.getId(),
                booking.getBookingDate(),
                booking.getStatus().name(),
                passengerDTO,
                flightDTOs
        );
    }
}
