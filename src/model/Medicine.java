package model;

public class Medicine {
    private int medId;
    private int userId;
    private String name;
    private String type;
    private int stockQty;
    private int minStockAlert;
    private String notes;

    public Medicine() {
    }

    public Medicine(int medId, int userId, String name, String type,
                    int stockQty, int minStockAlert, String notes) {
        this.medId = medId;
        this.userId = userId;
        this.name = name;
        this.type = type;
        this.stockQty = stockQty;
        this.minStockAlert = minStockAlert;
        this.notes = notes;
    }

    // Getters & setters
    public int getMedId() {
        return medId;
    }

    public void setMedId(int medId) {
        this.medId = medId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getStockQty() {
        return stockQty;
    }

    public void setStockQty(int stockQty) {
        this.stockQty = stockQty;
    }

    public int getMinStockAlert() {
        return minStockAlert;
    }

    public void setMinStockAlert(int minStockAlert) {
        this.minStockAlert = minStockAlert;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
