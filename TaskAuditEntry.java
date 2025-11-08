import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("task_audit")
public class TaskAuditEntry {

    @Id
    private String id;

    private String taskId;
    private String actor;
    private String action;
    private String details;
    private Instant at;

    public TaskAuditEntry() {}

    public TaskAuditEntry(String taskId, String actor, String action, String details, Instant at) {
        this.taskId = taskId;
        this.actor = actor;
        this.action = action;
        this.details = details;
        this.at = at;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }

    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public Instant getAt() { return at; }
    public void setAt(Instant at) { this.at = at; }
}
