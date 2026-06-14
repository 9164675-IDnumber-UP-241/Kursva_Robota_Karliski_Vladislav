package ua.edu.airline_service.Service;

import org.springframework.stereotype.Service;
import ua.edu.airline_service.Entity.SeatClass;
import ua.edu.airline_service.Repository.SeatClassRepository;
import ua.edu.airline_service.dto.SeatClassCreateRequest;
import ua.edu.airline_service.dto.SeatClassResponse;
import ua.edu.airline_service.dto.SeatClassUpdateRequest;
import ua.edu.airline_service.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeatClassService {

    private final SeatClassRepository repo;

    public SeatClassService(SeatClassRepository repo) {
        this.repo = repo;
    }

    public SeatClassResponse save(SeatClassCreateRequest request) {
        SeatClass seatClass = new SeatClass();
        seatClass.setName(request.name());
        seatClass.setDescription(request.description());

        SeatClass saved = repo.save(seatClass);
        return mapToResponse(saved);
    }

    public SeatClassResponse findById(Long id) {
        SeatClass seatClass = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клас місця з ID " + id + " не знайдено"));
        return mapToResponse(seatClass);
    }

    public List<SeatClassResponse> getAll() {
        return repo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SeatClassResponse update(Long id, SeatClassUpdateRequest request) {
        SeatClass seatClass = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клас місця з ID " + id + " не знайдено"));

        seatClass.setName(request.name());
        seatClass.setDescription(request.description());

        SeatClass updated = repo.save(seatClass);
        return mapToResponse(updated);
    }

    public void delete(Long id) {
        SeatClass seatClass = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не вдалося видалити: клас місця з ID " + id + " не знайдено"));
        repo.delete(seatClass);
    }

    private SeatClassResponse mapToResponse(SeatClass seatClass) {
        return new SeatClassResponse(
                seatClass.getId(),
                seatClass.getName(),
                seatClass.getDescription()
        );
    }
}