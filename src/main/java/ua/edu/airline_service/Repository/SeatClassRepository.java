package ua.edu.airline_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.airline_service.Entity.SeatClass;

public interface SeatClassRepository extends JpaRepository<SeatClass, Long> {
}

