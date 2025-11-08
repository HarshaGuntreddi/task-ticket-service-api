import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document("tasks")
public class Task {

    @Id
    private String id;

    private String title;
    private String description;
    private String createdBy;
    private String assignee;
    private TaskStatus status;
    private TaskPriority priority;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant dueAt;
    private Long slaSeconds; // target
    private Boolean slaBreached;

    private List<String> labels;

    public String getId() {
        return id;
    }

    public void setId(String id) { this.id = id; }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getCreatedBy() { return createdBy; }

    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getAssignee() { return assignee; }

    public void setAssignee(String assignee) { this.assignee = assignee; }

    public TaskStatus getStatus() { return status; }

    public void setStatus(TaskStatus status) { this.status = status; }

    public TaskPriority getPriority() { return priority; }

    public void setPriority(TaskPriority priority) { this.priority = priority; }

    public Instant getCreatedAt() { return createdAt; }

    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public Instant getDueAt() { return dueAt; }

    public void setDueAt(Instant dueAt) { this.dueAt = dueAt; }

    public Long getSlaSeconds() { return slaSeconds; }

    public void setSlaSeconds(Long slaSeconds) { this.slaSeconds = slaSeconds; }

    public Boolean getSlaBreached() { return slaBreached; }

    public void setSlaBreached(Boolean slaBreached) { this.slaBreached = slaBreached; }

    public List<String> getLabels() { return labels; }

    public void setLabels(List<String> labels) { this.labels = labels; }
}
