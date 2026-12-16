package model;

import java.time.LocalDateTime;

public class OrderItem {
    private int id;
    private int groupBuyId;
    private int userId;
    private int productId;
    private int quantity;
    private String shippingMethod; // 新增：取貨方式 ("DELIVERY" 宅配 / "CVS" 超商取貨)
    private int shippingFee;       // 新增：運費 (單筆滿 20 片為 0)
    private String paymentMethod;  // 新增：付款方式 (固定為 "ONLINE_TRANSFER" 線上轉帳)
    private String paymentStatus;  // 新增：付款狀態 ("UNPAID" 未轉帳 / "PAID" 已轉帳)
    private String note;
    private LocalDateTime createdAt;

    // 建構子
    public OrderItem() {}

    public OrderItem(int id, int groupBuyId, int userId, int productId, int quantity,
                     String shippingMethod, int shippingFee, String paymentMethod, String paymentStatus,
                     String note, LocalDateTime createdAt) {
        this.id = id;
        this.groupBuyId = groupBuyId;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.shippingMethod = shippingMethod;
        this.shippingFee = shippingFee;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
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

    public String getShippingMethod() { return shippingMethod; }
    public void setShippingMethod(String shippingMethod) { this.shippingMethod = shippingMethod; }

    public int getShippingFee() { return shippingFee; }
    public void setShippingFee(int shippingFee) { this.shippingFee = shippingFee; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
