package pl.festiwal.festival_manager.accreditation;

public enum ZoneType {
    STAGE("Scena"),
    FOH("Reżyserka (FOH)"),
    BACKSTAGE("Backstage"),
    PHOTO_PIT("Fosa fotograficzna"),
    PRESS("Strefa prasowa"),
    VIP("VIP");

    private final String displayName;

    ZoneType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
