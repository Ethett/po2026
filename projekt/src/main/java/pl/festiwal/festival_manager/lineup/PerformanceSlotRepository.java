package pl.festiwal.festival_manager.lineup;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class PerformanceSlotRepository extends InMemoryRepository<PerformanceSlot> {

    @Override
    protected Long getId(PerformanceSlot slot) {
        return slot.getId();
    }

    @Override
    protected void setId(PerformanceSlot slot, Long id) {
        slot.setId(id);
    }

    public List<PerformanceSlot> findByStageIdOrderByStartTimeAsc(Long stageId) {
        return storage.values().stream()
                .filter(slot -> slot.getStage() != null && Objects.equals(slot.getStage().getId(), stageId))
                .sorted(Comparator.comparing(PerformanceSlot::getStartTime))
                .toList();
    }

    public List<PerformanceSlot> findActiveByStageAndRange(
            Long stageId,
            LocalDateTime dayStart,
            LocalDateTime dayEnd
    ) {
        return storage.values().stream()
                .filter(slot -> slot.getStage() != null && Objects.equals(slot.getStage().getId(), stageId))
                .filter(slot -> slot.getStatus() != SlotStatus.CANCELLED)
                .filter(slot -> !slot.getStartTime().isBefore(dayStart) && slot.getStartTime().isBefore(dayEnd))
                .sorted(Comparator.comparing(PerformanceSlot::getStartTime))
                .toList();
    }

    public List<PerformanceSlot> findActiveByMemberIdsAndRange(
            Collection<Long> personIds,
            LocalDateTime dayStart,
            LocalDateTime dayEnd
    ) {
        if (personIds == null || personIds.isEmpty()) {
            return List.of();
        }
        return storage.values().stream()
                .filter(slot -> slot.getStatus() != SlotStatus.CANCELLED)
                .filter(slot -> !slot.getStartTime().isBefore(dayStart) && slot.getStartTime().isBefore(dayEnd))
                .filter(slot -> slot.getArtist() != null && slot.getArtist().getMembers().stream()
                        .anyMatch(member -> personIds.contains(member.getId())))
                .sorted(Comparator.comparing(PerformanceSlot::getStartTime))
                .toList();
    }
}
