import model.GroupBuy;
import model.OrderItem;
import service.GroupBuyService;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        GroupBuyService service = new GroupBuyService();

        //建立為期 14 天的開團活動（無最低成團門檻）
        GroupBuy groupBuy = service.createGroupBuy(1, 1001, LocalDateTime.now());
        System.out.println("開團建立成功！截止時間（14天後）：" + groupBuy.getDeadline());
        System.out.println("轉帳資訊：" + GroupBuyService.BANK_ACCOUNT + "（戶名：" + GroupBuyService.ACCOUNT_NAME + "）\n");

        // 測試訂單 A：買 10 片 + 超商取貨（未滿 20 片，固定運費 60 元），2 小時內轉帳 -> 成立
        OrderItem orderA = service.createOrder(101, groupBuy, 201, 1, 10, "CVS", "要切邊");
        System.out.println("訂單 A 運費：" + orderA.getShippingFee() + " 元");
        service.confirmPayment(orderA, orderA.getCreatedAt().plusHours(2), groupBuy);

        // 測試訂單 B：買 20 片 + 宅配（滿 20 片免運，運費 0 元），5 小時內轉帳 -> 成立
        OrderItem orderB = service.createOrder(102, groupBuy, 202, 2, 20, "DELIVERY", "");
        System.out.println("\n訂單 B 運費：" + orderB.getShippingFee() + " 元");
        service.confirmPayment(orderB, orderB.getCreatedAt().plusHours(5), groupBuy);

        //測試訂單 C：買 15 片 + 宅配，但超過 25 小時才轉帳 -> 逾期自動取消
        OrderItem orderC = service.createOrder(103, groupBuy, 203, 3, 15, "DELIVERY", "");
        System.out.println("");
        service.confirmPayment(orderC, orderC.getCreatedAt().plusHours(25), groupBuy);

        // 測試訂單 D：大單 270 片 + 宅配免運，1 小時內轉帳 -> 總數 300 片，自動轉為預購單！
        OrderItem orderD = service.createOrder(104, groupBuy, 204, 4, 270, "DELIVERY", "公司下午茶");
        System.out.println("");
        service.confirmPayment(orderD, orderD.getCreatedAt().plusHours(1), groupBuy);

        // 測試第 14 天最後 1 小時下單，超過第 14 天後的 24 小時內（第 15 天）完成轉帳 -> 訂單應成功成立！
        GroupBuy lastDayGroupBuy = service.createGroupBuy(3, 1001, LocalDateTime.now().minusDays(13).minusHours(23));
        OrderItem lateOrder = service.createOrder(106, lastDayGroupBuy, 206, 1, 20, "CVS", "第14天壓線下單");
        // 模擬下單後 10 小時才付款（此時已超過 14 天開團期，但仍在下單後 24 小時內）
        boolean isConfirmed = service.confirmPayment(lateOrder, lateOrder.getCreatedAt().plusHours(10), lastDayGroupBuy);
        System.out.println("第 14 天下單、超過 14 天後的 24 小時內付款結果：" + isConfirmed + "（狀態：" + lateOrder.getOrderStatus() + "）");

        System.out.println("\n=== 14 天開團結算 ===");
        System.out.println("確認成立總片數：" + groupBuy.getCurrentQuantity() + " 片");
        System.out.println("目前開團狀態：" + groupBuy.getStatus()); 
    }
}
