package ua.edu.airline_service.Service;

import org.springframework.stereotype.Service;
import ua.edu.airline_service.Entity.Aircraft;
import ua.edu.airline_service.Entity.Flight;
import ua.edu.airline_service.Repository.AircraftRepository;
import ua.edu.airline_service.Repository.FlightRepository;
import ua.edu.airline_service.dto.AircraftResponse;
import ua.edu.airline_service.dto.FlightCreateRequest;
import ua.edu.airline_service.dto.FlightResponse;
import ua.edu.airline_service.dto.FlightUpdateRequest;
import ua.edu.airline_service.dto.PassengerResponse;
import ua.edu.airline_service.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final AircraftRepository aircraftRepository;

    public FlightService(FlightRepository flightRepository, AircraftRepository aircraftRepository) {
        this.flightRepository = flightRepository;
        this.aircraftRepository = aircraftRepository;
    }

    public FlightResponse save(FlightCreateRequest request) {
        // Бізнес-правило №2: Перевірка існування пов'язаної сутності (Aircraft)
        Aircraft aircraft = aircraftRepository.findById(request.aircraftId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося створити рейс: літак з ID " + request.aircraftId() + " не існує."));

        Flight flight = new Flight();
        flight.setFlightNumber(request.flightNumber());
        flight.setDepartureCity(request.departureCity());
        flight.setArrivalCity(request.arrivalCity());
        flight.setDepartureTime(request.departureTime());
        flight.setAircraft(aircraft);

        Flight saved = flightRepository.save(flight);
        return mapToResponse(saved);
    }

    public FlightResponse findById(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Рейс з ID " + id + " не знайдено"));
        return mapToResponse(flight);
    }

    public List<FlightResponse> getAll() {
        return flightRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public FlightResponse update(Long id, FlightUpdateRequest request) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Рейс з ID " + id + " не знайдено"));

        // Бізнес-правило №2 для операції оновлення
        Aircraft aircraft = aircraftRepository.findById(request.aircraftId())
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося оновити рейс: літак з ID " + request.aircraftId() + " не існує."));

        flight.setFlightNumber(request.flightNumber());
        flight.setDepartureCity(request.departureCity());
        flight.setArrivalCity(request.arrivalCity());
        flight.setDepartureTime(request.departureTime());
        flight.setAircraft(aircraft);

        Flight updated = flightRepository.save(flight);
        return mapToResponse(updated);
    }

    public void delete(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося видалити: рейс з ID " + id + " не знайдено"));
        flightRepository.delete(flight);
    }

    public List<FlightResponse> getFlightsByAircraftId(Long aircraftId) {
        aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new ResourceNotFoundException("Літак з ID " + aircraftId + " не знайдено"));
        return flightRepository.findByAircraftId(aircraftId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<PassengerResponse> getPassengersByFlightId(Long flightId) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResourceNotFoundException("Рейс з ID " + flightId + " не знайдено"));

        return flight.getBookings().stream()
                .map(booking -> booking.getPassenger())
                .filter(p -> p != null)
                .map(p -> new PassengerResponse(
                        p.getId(),
                        p.getFirstName(),
                        p.getLastName(),
                        p.getEmail(),
                        p.getPassportNumber()
                ))
                .distinct()
                .collect(Collectors.toList());
    }

    private FlightResponse mapToResponse(Flight flight) {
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
    }
}