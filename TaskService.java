import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository tasks;
    private final TaskAuditRepository audit;
    private final SlaService sla;

    public TaskService(TaskRepository tasks, TaskAuditRepository audit, SlaService sla) {
        this.tasks = tasks;
        this.audit = audit;
        this.sla = sla;
    }

    public Task create(TaskRequest req) {
        Instant now = Instant.now();
        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setCreatedBy(req.getCreatedBy());
        t.setAssignee(req.getAssignee());
        t.setPriority(req.getPriority());
        t.setStatus(TaskStatus.OPEN);
        t.setCreatedAt(now);
        t.setUpdatedAt(now);
        t.setDueAt(req.getDueAt());
        t.setSlaSeconds(req.getSlaSeconds());
        t.setLabels(req.getLabels());
        t.setSlaBreached(sla.isBreached(t, now));

        Task saved = tasks.save(t);
        audit.save(new TaskAuditEntry(saved.getId(), req.getCreatedBy(), "CREATE", "task created", now));
        return saved;
    }

    public Optional<Task> get(String id) {
        return tasks.findById(id);
    }

    public List<Task> list() {
        return tasks.findAll();
    }

    public Task update(String id, String actor, TaskUpdateRequest req) {
        Task t = tasks.findById(id).orElseThrow();
        Instant now = Instant.now();

        if (req.getTitle() != null) t.setTitle(req.getTitle());
        if (req.getDescription() != null) t.setDescription(req.getDescription());
        if (req.getAssignee() != null) t.setAssignee(req.getAssignee());
        if (req.getStatus() != null) t.setStatus(req.getStatus());
        if (req.getPriority() != null) t.setPriority(req.getPriority());
        if (req.getDueAt() != null) t.setDueAt(req.getDueAt());
        if (req.getSlaSeconds() != null) t.setSlaSeconds(req.getSlaSeconds());
        if (req.getLabels() != null) t.setLabels(req.getLabels());

        t.setUpdatedAt(now);
        t.setSlaBreached(sla.isBreached(t, now));

        Task saved = tasks.save(t);

        audit.save(new TaskAuditEntry(saved.getId(), actor, "UPDATE", "task updated", now));
        return saved;
    }

    public List<TaskAuditEntry> audit(String id) {
        return audit.findByTaskIdOrderByAtDesc(id);
    }
}
