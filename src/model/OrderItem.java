package model;

import java.time.LocalDateTime;

public class OrderItem {
    private int id;
    private int groupBuyId;
    private int userId;
    private int productId;
    private int quantity;
    private String note;
    private LocalDateTime createdAt;

    // 建構子
    public OrderItem() {}

    public OrderItem(int id, int groupBuyId, int userId, int productId, int quantity, String note, LocalDateTime createdAt) {
        this.id = id;
        this.groupBuyId = groupBuyId;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.note = note;
        this.createdAt = createdAt;
    }

    // Getter 與 Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getGroupBuyId() { return groupBuyId; }
    public void setGroupBuyId(int groupBuyId) { this.groupBuyId = groupBuyId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
