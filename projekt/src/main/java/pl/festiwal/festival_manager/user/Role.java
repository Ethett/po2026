package pl.festiwal.festival_manager.user;

public enum Role {
    LINEUP_COORDINATOR("Koordynator Line-upu"),
    ARTIST_MANAGER("Manager Artysty"),
    STAGE_CREW("Obsługa techniczna sceny"),
    PHOTOGRAPHER("Fotograf / Media"),
    ACCREDITATION_COORDINATOR("Koordynator Akredytacji"),
    SECURITY("Pracownik Ochrony");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
