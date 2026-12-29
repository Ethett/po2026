package pl.festiwal.festival_manager.accreditation;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class AccreditationBadgeRepository extends InMemoryRepository<AccreditationBadge> {

    @Override
    protected Long getId(AccreditationBadge badge) {
        return badge.getId();
    }

    @Override
    protected void setId(AccreditationBadge badge, Long id) {
        badge.setId(id);
    }

    public Optional<AccreditationBadge> findByQrCodeToken(String qrCodeToken) {
        return storage.values().stream()
                .filter(badge -> Objects.equals(badge.getQrCodeToken(), qrCodeToken))
                .findFirst();
    }

    public List<AccreditationBadge> findByPersonId(Long personId) {
        return storage.values().stream()
                .filter(badge -> badge.getPerson() != null
                        && Objects.equals(badge.getPerson().getId(), personId))
                .toList();
    }
}
