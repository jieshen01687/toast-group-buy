package service;

import model.GroupBuy;
import model.OrderItem;
import java.time.LocalDateTime;

public class GroupBuyService {

    // 訂單規則
    private static final int CAMPAIGN_DAYS = 14;          // 開團期間為期14天
    private static final int PRE_ORDER_THRESHOLD = 300;   // 14天內達300片自動轉預購單
    private static final int FREE_SHIPPING_QTY = 20;      // 單筆滿20片免運
    private static final int SHIPPING_FEE = 60;           // 未滿20片固定運費 60 元
    private static final int PAYMENT_LIMIT_HOURS = 24;    // 24小時內完成轉帳

    public static final String BANK_ACCOUNT = "812-20081234567899";
    public static final String ACCOUNT_NAME = "沈施施";

    /**
     * 建立為期 14 天的開團活動
     */
    public GroupBuy createGroupBuy(int id, int hostId, LocalDateTime startDate) {
        GroupBuy groupBuy = new GroupBuy();
        groupBuy.setId(id);
        groupBuy.setHostId(hostId);
        groupBuy.setCurrentQuantity(0);
        groupBuy.setStatus("OPEN");
        groupBuy.setDeadline(startDate.plusDays(CAMPAIGN_DAYS)); // 14天後截止
        return groupBuy;
    }

    /**
     * 建立跟團訂單（不設最低片數門檻，只要在14天開團期間內皆可訂購）
     */
    public OrderItem createOrder(int id, GroupBuy groupBuy, int userId, int productId,
                                 int quantity, String shippingMethod, String note) {
        LocalDateTime now = LocalDateTime.now();

        if (now.isAfter(groupBuy.getDeadline())) {
            System.out.println("超過 14 天開團期間，已截止訂購。");
            return null;
        }

        if (!"DELIVERY".equalsIgnoreCase(shippingMethod) && !"CVS".equalsIgnoreCase(shippingMethod)) {
            System.out.println("取貨方式僅支援宅配 (DELIVERY) 或超商取貨 (CVS)。");
            return null;
        }

        int shippingFee = calculateShippingFee(quantity);

        OrderItem item = new OrderItem();
        item.setId(id);
        item.setGroupBuyId(groupBuy.getId());
        item.setUserId(userId);
        item.setProductId(productId);
        item.setQuantity(quantity);
        item.setShippingMethod(shippingMethod.toUpperCase());
        item.setShippingFee(shippingFee);
        item.setPaymentMethod("ONLINE_TRANSFER");
        item.setPaymentStatus("UNPAID");
        item.setOrderStatus("PENDING");
        item.setPaymentDeadline(now.plusHours(PAYMENT_LIMIT_HOURS));
        item.setNote(note);
        item.setCreatedAt(now);

        return item;
    }

    /**
     * 確認線上轉帳（只要在 14 天開團期內下單，下單後 24 小時內完成付款皆可成立訂單，累計達 300 片轉預購單）
     */
    public boolean confirmPayment(OrderItem item, LocalDateTime paidTime, GroupBuy groupBuy) {
        // 避免同一筆訂單重複確認付款導致片數重複累加
        if ("CONFIRMED".equalsIgnoreCase(item.getOrderStatus())) {
            System.out.println("訂單 #" + item.getId() + " 已經完成付款成立，無需重複確認。");
            return true;
        }

        // 檢查是否超過「下單後的24小時付款期限」（第14天下單後跨入第15天的24小時內付款->有效）
        if (paidTime.isAfter(item.getPaymentDeadline())) {
            item.setOrderStatus("CANCELLED");
            System.out.println("訂單 #" + item.getId() + " 超過 24 小時未付款，訂單自動取消。");
            return false;
        }

        item.setPaymentStatus("PAID");
        item.setOrderStatus("CONFIRMED");

        int updatedQty = groupBuy.getCurrentQuantity() + item.getQuantity();
        groupBuy.setCurrentQuantity(updatedQty);

        updateGroupBuyStatus(groupBuy);
        System.out.println("訂單 #" + item.getId() + " 已於 24 小時內完成轉帳，訂單正式成立！");
        return true;
    }

    /**
     * 計算單筆運費（單筆購買20片以上免運，未滿20片固定運費 60 元）
     */
    public int calculateShippingFee(int orderQuantity) {
        if (orderQuantity >= FREE_SHIPPING_QTY) {
            return 0;
        }
        return SHIPPING_FEE;
    }

    /**
     * 開團狀態（無最低成團門檻，14天內達300片轉預購單）
     */
    public void updateGroupBuyStatus(GroupBuy groupBuy) {
        if (groupBuy.getCurrentQuantity() >= PRE_ORDER_THRESHOLD) {
            groupBuy.setStatus("PRE_ORDER");
        } else {
            groupBuy.setStatus("OPEN");
        }
    }
}
