package model;

public class IntakeLog {
    private int logId;
    private int remId;
    private String logTime;   // store as string (e.g. "2025-11-27 21:30")
    private String status;    // "TAKEN" or "MISSED"

    public IntakeLog() {
    }

    public IntakeLog(int logId, int remId, String logTime, String status) {
        this.logId = logId;
        this.remId = remId;
        this.logTime = logTime;
        this.status = status;
    }

    // Getters & setters
    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public int getRemId() {
        return remId;
    }

    public void setRemId(int remId) {
        this.remId = remId;
    }

    public String getLogTime() {
        return logTime;
    }

    public void setLogTime(String logTime) {
        this.logTime = logTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
