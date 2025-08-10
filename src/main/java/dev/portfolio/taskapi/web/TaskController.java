
package dev.portfolio.taskapi.web;

import dev.portfolio.taskapi.model.Task;
import dev.portfolio.taskapi.model.TaskStatus;
import dev.portfolio.taskapi.repo.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Basit bir CRUD denemesi; gereksiz katman eklemedim.
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Task> all() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody TaskDto dto) {
        Task t = new Task();
        t.setTitle(dto.title);
        t.setDescription(dto.description);
        if (dto.status != null) t.setStatus(dto.status);
        return ResponseEntity.status(201).body(repo.save(t));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> get(@PathVariable Long id) {
        Optional<Task> t = repo.findById(id);
        return t.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody TaskDto dto) {
        return repo.findById(id).map(t -> {
            if (dto.title != null && !dto.title.isBlank()) t.setTitle(dto.title);
            if (dto.description != null) t.setDescription(dto.description);
            if (dto.status != null) t.setStatus(dto.status);
            return ResponseEntity.ok(repo.save(t));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
