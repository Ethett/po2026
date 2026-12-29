package pl.festiwal.festival_manager.lineup;

import java.util.ArrayList;
import java.util.List;

public class Stage {

    private Long id;
    private String name;
    private int capacity;
    private int defaultChangeoverMinutes;
    private Festival festival;
    private final List<PerformanceSlot> slots = new ArrayList<>();

    public Stage(String name, int capacity, int defaultChangeoverMinutes, Festival festival) {
        this.name = name;
        this.capacity = capacity;
        this.defaultChangeoverMinutes = defaultChangeoverMinutes;
        this.festival = festival;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getDefaultChangeoverMinutes() {
        return defaultChangeoverMinutes;
    }

    public void setDefaultChangeoverMinutes(int defaultChangeoverMinutes) {
        this.defaultChangeoverMinutes = defaultChangeoverMinutes;
    }

    public Festival getFestival() {
        return festival;
    }

    public void setFestival(Festival festival) {
        this.festival = festival;
    }

    public List<PerformanceSlot> getSlots() {
        return slots;
    }
}
