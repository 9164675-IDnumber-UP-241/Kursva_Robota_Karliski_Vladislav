package ua.edu.airline_service.Service;

import org.springframework.stereotype.Service;
import ua.edu.airline_service.Entity.Passenger;
import ua.edu.airline_service.Repository.BookingRepository;
import ua.edu.airline_service.Repository.PassengerRepository;
import ua.edu.airline_service.dto.*;
import ua.edu.airline_service.exception.ConflictOperationException;
import ua.edu.airline_service.exception.DuplicateResourceException;
import ua.edu.airline_service.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final BookingRepository bookingRepository;

    public PassengerService(PassengerRepository passengerRepository, BookingRepository bookingRepository) {
        this.passengerRepository = passengerRepository;
        this.bookingRepository = bookingRepository;
    }

    public PassengerResponse save(PassengerCreateRequest request) {
        // Бізнес-правило №1: Перевірка унікальності email
        if (passengerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Пасажир з email " + request.email() + " вже існує в системі.");
        }

        Passenger passenger = new Passenger();
        passenger.setFirstName(request.firstName());
        passenger.setLastName(request.lastName());
        passenger.setEmail(request.email());
        passenger.setPassportNumber(request.passportNumber());

        Passenger savedPassenger = passengerRepository.save(passenger);
        return mapToResponse(savedPassenger);
    }

    public PassengerResponse findById(Long id) {
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пасажира з ID " + id + " не знайдено."));
        return mapToResponse(passenger);
    }

    public List<PassengerResponse> findAll() {
        return passengerRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PassengerResponse update(Long id, PassengerUpdateRequest request) {
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пасажира з ID " + id + " не знайдено."));

        if (!passenger.getEmail().equals(request.email()) && passengerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Електронна пошта " + request.email() + " вже зайнята.");
        }

        passenger.setFirstName(request.firstName());
        passenger.setLastName(request.lastName());
        passenger.setEmail(request.email());
        passenger.setPassportNumber(request.passportNumber());

        Passenger updatedPassenger = passengerRepository.save(passenger);
        return mapToResponse(updatedPassenger);
    }

    public void deleteById(Long id) {
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пасажира з ID " + id + " не знайдено."));

        // Бізнес-правило №4: Заборона видалення, якщо є активні пов'язані записи (бронювання)
        if (passenger.getBookings() != null && !passenger.getBookings().isEmpty()) {
            throw new ConflictOperationException("Не можна видалити пасажира з ID " + id + ", оскільки за ним закріплені активні бронювання квитків.");
        }

        passengerRepository.delete(passenger);
    }

    public List<BookingResponse> getBookingsByPassengerId(Long passengerId) {
        passengerRepository.findById(passengerId)
                .orElseThrow(() -> new ResourceNotFoundException("Пасажира з ID " + passengerId + " не знайдено."));

        return bookingRepository.findByPassengerId(passengerId).stream()
                .map(booking -> {
                    PassengerResponse passengerDTO = mapToResponse(booking.getPassenger());

                    List<FlightResponse> flightDTOs = booking.getFlights() == null ? List.of() :
                            booking.getFlights().stream().map(flight -> {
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

                    return new BookingResponse(
                            booking.getId(),
                            booking.getBookingDate(),
                            booking.getStatus().name(),
                            passengerDTO,
                            flightDTOs
                    );
                }).collect(Collectors.toList());
    }

    private PassengerResponse mapToResponse(Passenger passenger) {
        return new PassengerResponse(
                passenger.getId(),
                passenger.getFirstName(),
                passenger.getLastName(),
                passenger.getEmail(),
                passenger.getPassportNumber()
        );
    }
}