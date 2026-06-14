package ua.edu.airline_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.airline_service.Entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    boolean existsByEmail(String email);
}
