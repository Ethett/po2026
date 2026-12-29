package pl.festiwal.festival_manager.accreditation;

public enum AccessDecision {
    GRANTED("Wejście dozwolone"),
    DENIED_INVALID_QR("Nieznany kod QR"),
    DENIED_REVOKED("Akredytacja unieważniona lub wygasła"),
    DENIED_NO_ZONE_PERMISSION("Brak uprawnień do tej strefy"),
    DENIED_OUTSIDE_TIME_WINDOW("Poza dozwolonymi ramami czasowymi"),
    DENIED_ZONE_FULL("Przekroczony limit pojemności strefy");

    private final String message;

    AccessDecision(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
