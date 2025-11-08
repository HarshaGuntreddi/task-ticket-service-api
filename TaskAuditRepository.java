import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskAuditRepository extends MongoRepository<TaskAuditEntry, String> {
    List<TaskAuditEntry> findByTaskIdOrderByAtDesc(String taskId);
}
