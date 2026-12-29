package pl.festiwal.festival_manager.accreditation;

import java.time.LocalDateTime;
import pl.festiwal.festival_manager.user.UserAccount;

public class AccessLog {

    private Long id;
    private AccreditationBadge badge;
    private AccessZone zone;
    private UserAccount scannedBy;
    private LocalDateTime scannedAt;
    private AccessDecision decision;
    private String notes;

    public AccessLog(
            AccreditationBadge badge,
            AccessZone zone,
            UserAccount scannedBy,
            LocalDateTime scannedAt,
            AccessDecision decision,
            String notes
    ) {
        this.badge = badge;
        this.zone = zone;
        this.scannedBy = scannedBy;
        this.scannedAt = scannedAt != null ? scannedAt : LocalDateTime.now();
        this.decision = decision;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccreditationBadge getBadge() {
        return badge;
    }

    public void setBadge(AccreditationBadge badge) {
        this.badge = badge;
    }

    public AccessZone getZone() {
        return zone;
    }

    public void setZone(AccessZone zone) {
        this.zone = zone;
    }

    public UserAccount getScannedBy() {
        return scannedBy;
    }

    public void setScannedBy(UserAccount scannedBy) {
        this.scannedBy = scannedBy;
    }

    public LocalDateTime getScannedAt() {
        return scannedAt;
    }

    public void setScannedAt(LocalDateTime scannedAt) {
        this.scannedAt = scannedAt;
    }

    public AccessDecision getDecision() {
        return decision;
    }

    public void setDecision(AccessDecision decision) {
        this.decision = decision;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
