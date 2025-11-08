import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService svc;

    public TaskController(TaskService svc) {
        this.svc = svc;
    }

    @PostMapping
    public ResponseEntity<Task> create(@Validated @RequestBody TaskRequest req) {
        Task t = svc.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @GetMapping
    public List<Task> list() {
        return svc.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> get(@PathVariable String id) {
        return svc.get(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable String id,
            @RequestHeader(value = "X-Actor", required = false, defaultValue = "system") String actor,
            @RequestBody TaskUpdateRequest req) {
        try {
            Task t = svc.update(id, actor, req);
            return ResponseEntity.ok(t);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/audit")
    public List<TaskAuditEntry> audit(@PathVariable String id) {
        return svc.audit(id);
    }
}
