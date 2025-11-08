import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SlaService {

    public boolean isBreached(Task t, Instant now) {
        if (t.getSlaSeconds() == null || t.getSlaSeconds() <= 0) return false;
        if (t.getCreatedAt() == null) return false;
        if (t.getStatus() == TaskStatus.RESOLVED || t.getStatus() == TaskStatus.CLOSED) {
            // closed within?
            Instant end = t.getUpdatedAt() != null ? t.getUpdatedAt() : now;
            long elapsed = end.getEpochSecond() - t.getCreatedAt().getEpochSecond();
            return elapsed > t.getSlaSeconds();
        } else {
            long elapsed = now.getEpochSecond() - t.getCreatedAt().getEpochSecond();
            return elapsed > t.getSlaSeconds();
        }
    }
}
