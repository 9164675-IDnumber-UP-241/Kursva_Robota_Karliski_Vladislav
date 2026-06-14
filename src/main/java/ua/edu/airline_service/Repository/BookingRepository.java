package ua.edu.airline_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.airline_service.Entity.Booking;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPassengerId(Long passengerId);
}