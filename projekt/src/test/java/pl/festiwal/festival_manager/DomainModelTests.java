package pl.festiwal.festival_manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import pl.festiwal.festival_manager.accreditation.AccessZone;
import pl.festiwal.festival_manager.accreditation.ZonePermission;
import pl.festiwal.festival_manager.accreditation.ZoneType;
import pl.festiwal.festival_manager.lineup.Artist;
import pl.festiwal.festival_manager.lineup.Festival;
import pl.festiwal.festival_manager.lineup.PerformanceSlot;
import pl.festiwal.festival_manager.lineup.SlotStatus;
import pl.festiwal.festival_manager.lineup.Stage;

class DomainModelTests {

    @Test
    void detectsOverlapIncludingSoundcheckAndChangeoverBuffers() {
        Festival festival = new Festival("Test Fest", LocalDate.of(2026, 7, 17), LocalDate.of(2026, 7, 19), "Gdańsk");
        Stage stage = new Stage("Main", 5000, 20, festival);
        Artist a1 = new Artist("Band A", "Rock", "", null);
        Artist a2 = new Artist("Band B", "Pop", "", null);

        // 19:00-20:00 + 20 min changeover => zajęte do 20:20
        PerformanceSlot first = new PerformanceSlot(
                stage, a1,
                LocalDateTime.of(2026, 7, 17, 19, 0),
                LocalDateTime.of(2026, 7, 17, 20, 0),
                30, 20, SlotStatus.CONFIRMED
        );
        // 20:30-21:30 - 20 min soundcheck => zajęte od 20:10 (nakłada się na 20:10-20:20!)
        PerformanceSlot overlappingByBuffer = new PerformanceSlot(
                stage, a2,
                LocalDateTime.of(2026, 7, 17, 20, 30),
                LocalDateTime.of(2026, 7, 17, 21, 30),
                20, 15, SlotStatus.DRAFT
        );
        // 20:45-21:45 - 20 min soundcheck => zajęte od 20:25 (brak kolizji)
        PerformanceSlot nonOverlapping = new PerformanceSlot(
                stage, a2,
                LocalDateTime.of(2026, 7, 17, 20, 45),
                LocalDateTime.of(2026, 7, 17, 21, 45),
                20, 15, SlotStatus.DRAFT
        );

        assertTrue(first.overlapsWith(overlappingByBuffer));
        assertFalse(first.overlapsWith(nonOverlapping));
    }

    @Test
    void applyDelayShiftsEffectiveTimesAndUpdatesStatus() {
        Festival festival = new Festival("Test Fest", LocalDate.of(2026, 7, 17), LocalDate.of(2026, 7, 19), "Gdańsk");
        Stage stage = new Stage("Main", 5000, 20, festival);
        Artist a1 = new Artist("Band A", "Rock", "", null);

        PerformanceSlot slot = new PerformanceSlot(
                stage, a1,
                LocalDateTime.of(2026, 7, 17, 19, 0),
                LocalDateTime.of(2026, 7, 17, 20, 0),
                30, 20, SlotStatus.CONFIRMED
        );

        slot.applyDelay(15);

        assertEquals(SlotStatus.DELAYED, slot.getStatus());
        assertEquals(LocalDateTime.of(2026, 7, 17, 18, 45), slot.getEffectiveStart());
        assertEquals(LocalDateTime.of(2026, 7, 17, 20, 35), slot.getEffectiveEnd());
    }

    @Test
    void zoneCapacityAndPermissionTimeWindowWorkCorrectly() {
        Festival festival = new Festival("Test Fest", LocalDate.of(2026, 7, 17), LocalDate.of(2026, 7, 19), "Gdańsk");
        AccessZone zone = new AccessZone("Fosa Foto", ZoneType.PHOTO_PIT, 15, festival, null);

        assertTrue(zone.hasFreeCapacity(14));
        assertFalse(zone.hasFreeCapacity(15));

        ZonePermission permission = new ZonePermission(
                null,
                zone,
                LocalDateTime.of(2026, 7, 17, 19, 0),
                LocalDateTime.of(2026, 7, 17, 19, 20)
        );
        assertTrue(permission.isValidAt(LocalDateTime.of(2026, 7, 17, 19, 10)));
        assertFalse(permission.isValidAt(LocalDateTime.of(2026, 7, 17, 19, 25)));
    }
}
