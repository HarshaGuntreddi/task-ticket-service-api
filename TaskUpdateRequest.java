import java.time.Instant;
import java.util.List;

public class TaskUpdateRequest {

    private String title;
    private String description;
    private String assignee;
    private TaskStatus status;
    private TaskPriority priority;
    private Instant dueAt;
    private Long slaSeconds;
    private List<String> labels;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public TaskPriority getPriority() { return priority; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }

    public Instant getDueAt() { return dueAt; }
    public void setDueAt(Instant dueAt) { this.dueAt = dueAt; }

    public Long getSlaSeconds() { return slaSeconds; }
    public void setSlaSeconds(Long slaSeconds) { this.slaSeconds = slaSeconds; }

    public List<String> getLabels() { return labels; }
    public void setLabels(List<String> labels) { this.labels = labels; }
}
