package pl.festiwal.festival_manager.lineup;

import java.time.LocalDateTime;

public class TechnicalRider {

    private Long id;
    private String stagePlotUrl;
    private String soundRequirements;
    private String lightingRequirements;
    private LocalDateTime uploadedAt;
    private Artist artist;

    public TechnicalRider(String stagePlotUrl, String soundRequirements, String lightingRequirements, Artist artist) {
        this.stagePlotUrl = stagePlotUrl;
        this.soundRequirements = soundRequirements;
        this.lightingRequirements = lightingRequirements;
        this.artist = artist;
        this.uploadedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStagePlotUrl() {
        return stagePlotUrl;
    }

    public void setStagePlotUrl(String stagePlotUrl) {
        this.stagePlotUrl = stagePlotUrl;
    }

    public String getSoundRequirements() {
        return soundRequirements;
    }

    public void setSoundRequirements(String soundRequirements) {
        this.soundRequirements = soundRequirements;
    }

    public String getLightingRequirements() {
        return lightingRequirements;
    }

    public void setLightingRequirements(String lightingRequirements) {
        this.lightingRequirements = lightingRequirements;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
