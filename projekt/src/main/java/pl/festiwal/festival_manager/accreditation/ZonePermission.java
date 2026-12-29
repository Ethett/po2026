package pl.festiwal.festival_manager.accreditation;

import java.time.LocalDateTime;

public class ZonePermission {

    private Long id;
    private AccreditationBadge badge;
    private AccessZone zone;
    private LocalDateTime validFrom;
    private LocalDateTime validTo;

    public ZonePermission(AccreditationBadge badge, AccessZone zone, LocalDateTime validFrom, LocalDateTime validTo) {
        this.badge = badge;
        this.zone = zone;
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public boolean isValidAt(LocalDateTime moment) {
        if (moment == null) {
            return false;
        }
        return !moment.isBefore(validFrom) && !moment.isAfter(validTo);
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

    public LocalDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDateTime getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDateTime validTo) {
        this.validTo = validTo;
    }
}
