package pl.festiwal.festival_manager.lineup;

import java.time.LocalDateTime;

public class PerformanceSlot {

    private Long id;
    private Stage stage;
    private Artist artist;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int soundcheckMinutes;
    private int changeoverMinutes;
    private int delayMinutes = 0;
    private SlotStatus status = SlotStatus.DRAFT;

    public PerformanceSlot(
            Stage stage,
            Artist artist,
            LocalDateTime startTime,
            LocalDateTime endTime,
            int soundcheckMinutes,
            int changeoverMinutes,
            SlotStatus status
    ) {
        this.stage = stage;
        this.artist = artist;
        this.startTime = startTime;
        this.endTime = endTime;
        this.soundcheckMinutes = soundcheckMinutes;
        this.changeoverMinutes = changeoverMinutes;
        this.status = status != null ? status : SlotStatus.DRAFT;
    }

    /**
     * Początek zajętości sceny z uwzględnieniem soundchecku i opóźnienia.
     */
    public LocalDateTime getEffectiveStart() {
        return startTime.minusMinutes(soundcheckMinutes).plusMinutes(delayMinutes);
    }

    /**
     * Koniec zajętości sceny z uwzględnieniem bufora changeover i opóźnienia.
     */
    public LocalDateTime getEffectiveEnd() {
        return endTime.plusMinutes(changeoverMinutes).plusMinutes(delayMinutes);
    }

    /**
     * Sprawdza, czy dwa sloty nakładają się na tej samej scenie (z buforami).
     */
    public boolean overlapsWith(PerformanceSlot other) {
        if (other == null) {
            return false;
        }
        return this.getEffectiveStart().isBefore(other.getEffectiveEnd())
                && other.getEffectiveStart().isBefore(this.getEffectiveEnd());
    }

    /**
     * Sprawdza kolizję dla artysty/muzyka na różnych scenach z uwzględnieniem czasu przejścia.
     */
    public boolean overlapsWithTransition(PerformanceSlot other, int transitionMinutes) {
        if (other == null) {
            return false;
        }
        LocalDateTime thisStart = startTime.plusMinutes(delayMinutes).minusMinutes(transitionMinutes);
        LocalDateTime thisEnd = endTime.plusMinutes(delayMinutes).plusMinutes(transitionMinutes);
        LocalDateTime otherStart = other.startTime.plusMinutes(other.delayMinutes);
        LocalDateTime otherEnd = other.endTime.plusMinutes(other.delayMinutes);
        return thisStart.isBefore(otherEnd) && otherStart.isBefore(thisEnd);
    }

    public void applyDelay(int minutes) {
        this.delayMinutes = Math.max(0, minutes);
        if (this.delayMinutes > 0 && this.status != SlotStatus.CANCELLED) {
            this.status = SlotStatus.DELAYED;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public int getSoundcheckMinutes() {
        return soundcheckMinutes;
    }

    public void setSoundcheckMinutes(int soundcheckMinutes) {
        this.soundcheckMinutes = soundcheckMinutes;
    }

    public int getChangeoverMinutes() {
        return changeoverMinutes;
    }

    public void setChangeoverMinutes(int changeoverMinutes) {
        this.changeoverMinutes = changeoverMinutes;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    public void setDelayMinutes(int delayMinutes) {
        this.delayMinutes = delayMinutes;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public void setStatus(SlotStatus status) {
        this.status = status;
    }
}
