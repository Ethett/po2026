package pl.festiwal.festival_manager.accreditation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import pl.festiwal.festival_manager.user.Person;

public class AccreditationBadge {

    private Long id;
    private String qrCodeToken;
    private BadgeStatus status = BadgeStatus.ACTIVE;
    private LocalDateTime issuedAt;
    private Person person;
    private final List<ZonePermission> zonePermissions = new ArrayList<>();

    public AccreditationBadge(Person person) {
        this(person, UUID.randomUUID().toString());
    }

    public AccreditationBadge(Person person, String qrCodeToken) {
        this.person = person;
        this.qrCodeToken = qrCodeToken;
        this.status = BadgeStatus.ACTIVE;
        this.issuedAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return this.status == BadgeStatus.ACTIVE;
    }

    public void revoke() {
        this.status = BadgeStatus.REVOKED;
    }

    public boolean hasZonePermission(AccessZone zone) {
        return zonePermissions.stream().anyMatch(permission -> matchesZone(permission, zone));
    }

    public boolean isValidForZoneAt(AccessZone zone, LocalDateTime moment) {
        if (moment == null) {
            return false;
        }
        return zonePermissions.stream()
                .filter(permission -> matchesZone(permission, zone))
                .anyMatch(permission -> permission.isValidAt(moment));
    }

    private boolean matchesZone(ZonePermission permission, AccessZone targetZone) {
        if (permission.getZone() == null || targetZone == null) {
            return false;
        }
        if (permission.getZone().getId() != null && targetZone.getId() != null) {
            return Objects.equals(permission.getZone().getId(), targetZone.getId());
        }
        return permission.getZone() == targetZone;
    }

    public void addZonePermission(AccessZone zone, LocalDateTime validFrom, LocalDateTime validTo) {
        ZonePermission permission = new ZonePermission(this, zone, validFrom, validTo);
        this.zonePermissions.add(permission);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQrCodeToken() {
        return qrCodeToken;
    }

    public void setQrCodeToken(String qrCodeToken) {
        this.qrCodeToken = qrCodeToken;
    }

    public BadgeStatus getStatus() {
        return status;
    }

    public void setStatus(BadgeStatus status) {
        this.status = status;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public List<ZonePermission> getZonePermissions() {
        return zonePermissions;
    }
}
