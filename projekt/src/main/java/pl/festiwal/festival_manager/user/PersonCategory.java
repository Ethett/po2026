package pl.festiwal.festival_manager.user;

public enum PersonCategory {
    MUSICIAN("Muzyk"),
    MANAGER("Manager"),
    STAGE_TECH("Techniczny sceny"),
    SOUND_ENGINEER("Realizator dźwięku"),
    PHOTOGRAPHER("Fotograf"),
    PRESS("Media / Prasa"),
    VIP("VIP");

    private final String displayName;

    PersonCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
