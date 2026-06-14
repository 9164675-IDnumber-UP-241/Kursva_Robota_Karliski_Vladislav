package ua.edu.airline_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.airline_service.Entity.Aircraft;

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
}