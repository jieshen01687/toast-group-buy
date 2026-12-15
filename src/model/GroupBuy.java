package model;

import java.time.LocalDateTime;

public class GroupBuy {
    private int id;
    private int hostId;
    private String title;
    private int targetQuantity;
    private int currentQuantity;
    private String status; // 例如: "OPEN" (開團中), "PRE_ORDER" (超過200片轉預購), "CLOSED" (已結單)
    private LocalDateTime deadline;

    // 建構子
    public GroupBuy() {}

    public GroupBuy(int id, int hostId, String title, int targetQuantity, int currentQuantity, String status, LocalDateTime deadline) {
        this.id = id;
        this.hostId = hostId;
        this.title = title;
        this.targetQuantity = targetQuantity;
        this.currentQuantity = currentQuantity;
        this.status = status;
        this.deadline = deadline;
    }

    // Getter 與 Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHostId() { return hostId; }
    public void setHostId(int hostId) { this.hostId = hostId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getTargetQuantity() { return targetQuantity; }
    public void setTargetQuantity(int targetQuantity) { this.targetQuantity = targetQuantity; }

    public int getCurrentQuantity() { return currentQuantity; }
    public void setCurrentQuantity(int currentQuantity) { this.currentQuantity = currentQuantity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }
}
