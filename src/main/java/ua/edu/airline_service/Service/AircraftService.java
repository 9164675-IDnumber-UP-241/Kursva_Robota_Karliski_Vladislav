package ua.edu.airline_service.Service;

import org.springframework.stereotype.Service;
import ua.edu.airline_service.Entity.Aircraft;
import ua.edu.airline_service.Repository.AircraftRepository;
import ua.edu.airline_service.Repository.FlightRepository;
import ua.edu.airline_service.dto.AircraftCreateRequest;
import ua.edu.airline_service.dto.AircraftResponse;
import ua.edu.airline_service.dto.AircraftUpdateRequest;
import ua.edu.airline_service.dto.FlightResponse;
import ua.edu.airline_service.exception.ConflictOperationException;
import ua.edu.airline_service.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AircraftService {

    private final AircraftRepository aircraftRepository;
    private final FlightRepository flightRepository;

    public AircraftService(AircraftRepository aircraftRepository, FlightRepository flightRepository) {
        this.aircraftRepository = aircraftRepository;
        this.flightRepository = flightRepository;
    }

    public AircraftResponse saveAircraft(AircraftCreateRequest request) {
        Aircraft aircraft = new Aircraft();
        aircraft.setModel(request.model());
        aircraft.setCapacity(request.capacity());
        aircraft.setManufacturer(request.manufacturer());

        Aircraft saved = aircraftRepository.save(aircraft);
        return mapToResponse(saved);
    }

    public AircraftResponse getAircraftById(Long id) {
        Aircraft aircraft = aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Літак з ID " + id + " не знайдено"));
        return mapToResponse(aircraft);
    }

    public List<AircraftResponse> getAllAircrafts() {
        return aircraftRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AircraftResponse updateAircraft(Long id, AircraftUpdateRequest request) {
        Aircraft aircraft = aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Літак з ID " + id + " не знайдено"));

        aircraft.setModel(request.model());
        aircraft.setCapacity(request.capacity());
        aircraft.setManufacturer(request.manufacturer());

        Aircraft updated = aircraftRepository.save(aircraft);
        return mapToResponse(updated);
    }

    public void deleteAircraft(Long id) {
        Aircraft aircraft = aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося видалити: літак з ID " + id + " не знайдено"));

        // Бізнес-правило №4: Заборона видалення, якщо за літаком закріплені активні рейси
        if (aircraft.getFlights() != null && !aircraft.getFlights().isEmpty()) {
            throw new ConflictOperationException("Не можна видалити літак з ID " + id + ", оскільки за ним закріплені заплановані рейси.");
        }

        aircraftRepository.delete(aircraft);
    }

    public List<FlightResponse> getFlightsByAircraftId(Long aircraftId) {
        aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new ResourceNotFoundException("Літак з ID " + aircraftId + " не знайдено"));

        return flightRepository.findByAircraftId(aircraftId).stream()
                .map(flight -> {
                    AircraftResponse aircraftDTO = mapToResponse(flight.getAircraft());
                    return new FlightResponse(
                            flight.getId(),
                            flight.getFlightNumber(),
                            flight.getDepartureCity(),
                            flight.getArrivalCity(),
                            flight.getDepartureTime(),
                            aircraftDTO
                    );
                })
                .collect(Collectors.toList());
    }

    private AircraftResponse mapToResponse(Aircraft aircraft) {
        return new AircraftResponse(
                aircraft.getId(),
                aircraft.getModel(),
                aircraft.getCapacity(),
                aircraft.getManufacturer()
        );
    }
}
