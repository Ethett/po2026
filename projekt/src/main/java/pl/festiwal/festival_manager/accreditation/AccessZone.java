package pl.festiwal.festival_manager.accreditation;

import pl.festiwal.festival_manager.lineup.Festival;
import pl.festiwal.festival_manager.lineup.Stage;

public class AccessZone {

    private Long id;
    private String name;
    private ZoneType type;
    private int maxCapacity;
    private Festival festival;
    private Stage stage;

    public AccessZone(String name, ZoneType type, int maxCapacity, Festival festival, Stage stage) {
        this.name = name;
        this.type = type;
        this.maxCapacity = maxCapacity;
        this.festival = festival;
        this.stage = stage;
    }

    public boolean hasFreeCapacity(int currentOccupancy) {
        return currentOccupancy < maxCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ZoneType getType() {
        return type;
    }

    public void setType(ZoneType type) {
        this.type = type;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Festival getFestival() {
        return festival;
    }

    public void setFestival(Festival festival) {
        this.festival = festival;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}
