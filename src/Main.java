import model.GroupBuy;
import model.OrderItem;
import service.GroupBuyService;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        GroupBuyService service = new GroupBuyService();

        // 1. 建立為期 14 天的開團活動（無最低成團門檻）
        GroupBuy groupBuy = service.createGroupBuy(1, 1001, LocalDateTime.now());
        System.out.println("開團建立成功！截止時間（14天後）：" + groupBuy.getDeadline());
        System.out.println("轉帳資訊：" + GroupBuyService.BANK_ACCOUNT + "（戶名：" + GroupBuyService.ACCOUNT_NAME + "）\n");

        // 2. 測試訂單 A：買 10 片 + 超商取貨（未滿 20 片，固定運費 60 元），2 小時內轉帳 -> 成立
        OrderItem orderA = service.createOrder(101, groupBuy, 201, 1, 10, "CVS", "要切邊");
        System.out.println("訂單 A 運費：" + orderA.getShippingFee() + " 元");
        service.confirmPayment(orderA, orderA.getCreatedAt().plusHours(2), groupBuy);

        // 3. 測試訂單 B：買 20 片 + 宅配（滿 20 片免運，運費 0 元），5 小時內轉帳 -> 成立
        OrderItem orderB = service.createOrder(102, groupBuy, 202, 2, 20, "DELIVERY", "");
        System.out.println("\n訂單 B 運費：" + orderB.getShippingFee() + " 元");
        service.confirmPayment(orderB, orderB.getCreatedAt().plusHours(5), groupBuy);

        // 4. 測試訂單 C：買 15 片 + 宅配，但超過 25 小時才轉帳 -> 逾期自動取消
        OrderItem orderC = service.createOrder(103, groupBuy, 203, 3, 15, "DELIVERY", "");
        System.out.println("");
        service.confirmPayment(orderC, orderC.getCreatedAt().plusHours(25), groupBuy);

        // 5. 測試訂單 D：大單 270 片 + 宅配免運，1 小時內轉帳 -> 總數 300 片，自動轉為預購單！
        OrderItem orderD = service.createOrder(104, groupBuy, 204, 4, 270, "DELIVERY", "公司下午茶");
        System.out.println("");
        service.confirmPayment(orderD, orderD.getCreatedAt().plusHours(1), groupBuy);

        System.out.println("\n=== 14 天開團結算 ===");
        System.out.println("確認成立總片數：" + groupBuy.getCurrentQuantity() + " 片");
        System.out.println("目前開團狀態：" + groupBuy.getStatus()); // 應顯示 PRE_ORDER

      // 6. 測試重複付款：同一筆訂單按兩次確認，總片數不會被重複計算
        System.out.println("\n=== 特殊狀況測試 ===");
        service.confirmPayment(orderB, orderB.getCreatedAt().plusHours(6), groupBuy);
        System.out.println("重複付款測試後總片數（應維持 300）：" + groupBuy.getCurrentQuantity());

        // 7. 測試第 14 天壓線下單，超過第 14 天後的 24 小時內完成付款 -> 仍可成立訂單
        GroupBuy lastDayGroup = service.createGroupBuy(2, 1001, LocalDateTime.now().minusDays(13).minusHours(23));
        OrderItem lateOrder = service.createOrder(105, lastDayGroup, 205, 1, 20, "CVS", "第14天壓線下單");
        boolean ok = service.confirmPayment(lateOrder, lateOrder.getCreatedAt().plusHours(10), lastDayGroup);
        System.out.println("第 14 天下單、第 15 天（24小時內）付款成立結果：" + ok + "（狀態：" + lateOrder.getOrderStatus() + "）");
    }
}
