package model;

import java.time.LocalDateTime;

public class GroupBuy {
    private int id;
    private int hostId;
    private int currentQuantity;
    private String status; // "OPEN" 或 "PRE_ORDER"
    private LocalDateTime deadline;

    public GroupBuy() {}

    public GroupBuy(int id, int hostId, int currentQuantity, String status, LocalDateTime deadline) {
        this.id = id;
        this.hostId = hostId;
        this.currentQuantity = currentQuantity;
        this.status = status;
        this.deadline = deadline;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHostId() { return hostId; }
    public void setHostId(int hostId) { this.hostId = hostId; }

    public int getCurrentQuantity() { return currentQuantity; }
    public void setCurrentQuantity(int currentQuantity) { this.currentQuantity = currentQuantity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }
}
