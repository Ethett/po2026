package pl.festiwal.festival_manager.accreditation;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class AccessZoneRepository extends InMemoryRepository<AccessZone> {

    @Override
    protected Long getId(AccessZone zone) {
        return zone.getId();
    }

    @Override
    protected void setId(AccessZone zone, Long id) {
        zone.setId(id);
    }

    public List<AccessZone> findByFestivalId(Long festivalId) {
        return storage.values().stream()
                .filter(zone -> zone.getFestival() != null
                        && Objects.equals(zone.getFestival().getId(), festivalId))
                .toList();
    }
}
