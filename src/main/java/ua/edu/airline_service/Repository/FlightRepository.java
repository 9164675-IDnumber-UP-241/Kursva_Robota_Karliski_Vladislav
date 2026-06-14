package ua.edu.airline_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.airline_service.Entity.Flight;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByAircraftId(Long aircraftId);
}