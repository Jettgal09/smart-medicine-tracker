package model;

public class Reminder {
    private int remId;
    private int medId;
    private String timeOfDay;   // "08:00", "21:30"
    private String frequency;   // Daily, Morning, etc.
    private boolean active;

    public Reminder() {
    }

    public Reminder(int remId, int medId, String timeOfDay,
                    String frequency, boolean active) {
        this.remId = remId;
        this.medId = medId;
        this.timeOfDay = timeOfDay;
        this.frequency = frequency;
        this.active = active;
    }

    // Getters & setters
    public int getRemId() {
        return remId;
    }

    public void setRemId(int remId) {
        this.remId = remId;
    }

    public int getMedId() {
        return medId;
    }

    public void setMedId(int medId) {
        this.medId = medId;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
