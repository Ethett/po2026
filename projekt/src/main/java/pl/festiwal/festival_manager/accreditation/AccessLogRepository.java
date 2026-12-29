package pl.festiwal.festival_manager.accreditation;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class AccessLogRepository extends InMemoryRepository<AccessLog> {

    @Override
    protected Long getId(AccessLog log) {
        return log.getId();
    }

    @Override
    protected void setId(AccessLog log, Long id) {
        log.setId(id);
    }

    public List<AccessLog> findLatest(int limit) {
        return storage.values().stream()
                .sorted(Comparator.comparing(AccessLog::getScannedAt).reversed())
                .limit(limit)
                .toList();
    }

    public long countByZoneIdAndDecision(Long zoneId, AccessDecision decision) {
        return storage.values().stream()
                .filter(log -> log.getZone() != null && Objects.equals(log.getZone().getId(), zoneId))
                .filter(log -> log.getDecision() == decision)
                .count();
    }
}
