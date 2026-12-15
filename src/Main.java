import model.GroupBuy;
import model.OrderItem;
import model.ToastProduct;
import service.GroupBuyService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🍞 歡迎使用吐司團購平台 (Toast Group-Buy) ===\n");

        // 1. 初始化商品資料（全系列以香濃奶酥為基底，均一價 70 元）
        ToastProduct cocoaToast = new ToastProduct(2, "法芙娜可可厚片", new BigDecimal("70.00"), "招牌奶酥基底搭配法國頂級法芙娜可可粉", "images/valrhona_cocoa.jpg");
        ToastProduct matchaToast = new ToastProduct(3, "靜岡抹茶厚片", new BigDecimal("70.00"), "招牌奶酥基底佐日本靜岡抹茶", "images/shizuoka_matcha.jpg");

        // 2. 團主發起一筆新的團購（成團目標 35 片，初始累積數量為 0，狀態為 OPEN）
        GroupBuy fridayGroupBuy = new GroupBuy(
                1,
                101,
                "週五下午茶！超人氣厚片吐司團",
                35,  // 成團目標數量（與資料庫預設 35 片一致）
                0,   // 目前累積數量
                "OPEN",
                LocalDateTime.now().plusDays(3)
        );

        System.out.println("【開團成功】" + fridayGroupBuy.getTitle() + "（成團門檻：" + fridayGroupBuy.getTargetQuantity() + " 片，目前狀態：" + fridayGroupBuy.getStatus() + "）");
        System.out.println("--------------------------------------------------");

        GroupBuyService groupBuyService = new GroupBuyService();

        // 3. 模擬第一筆訂單：訂購 20 片（未達 35 片門檻，維持 OPEN）
        OrderItem order1 = new OrderItem(1, fridayGroupBuy.getId(), 201, cocoaToast.getId(), 20, "部門下午茶", LocalDateTime.now());
        System.out.println("團員 A 下單了 " + order1.getQuantity() + " 片「" + cocoaToast.getName() + "」...");
        groupBuyService.joinGroupBuy(fridayGroupBuy, order1);
        System.out.println("--------------------------------------------------");

        // 4. 模擬第二筆訂單：訂購 20 片（累積達 40 片，突破 35 片門檻，自動成團 GROUPED！）
        OrderItem order2 = new OrderItem(2, fridayGroupBuy.getId(), 202, matchaToast.getId(), 20, "不切邊", LocalDateTime.now());
        System.out.println("團員 B 下單了 " + order2.getQuantity() + " 片「" + matchaToast.getName() + "」...");
        groupBuyService.joinGroupBuy(fridayGroupBuy, order2);
        System.out.println("--------------------------------------------------");

        // 5. 模擬第三筆大單：訂購 180 片（累積達 220 片，超過 200 片，自動轉為預購單 PRE_ORDER！）
        OrderItem order3 = new OrderItem(3, fridayGroupBuy.getId(), 203, cocoaToast.getId(), 180, "公司活動訂購", LocalDateTime.now());
        System.out.println("團員 C 下單了 " + order3.getQuantity() + " 片「" + cocoaToast.getName() + "」...");
        groupBuyService.joinGroupBuy(fridayGroupBuy, order3);
        System.out.println("--------------------------------------------------");

        System.out.println("【最終團購狀態總覽】");
        System.out.println("團購標題：" + fridayGroupBuy.getTitle());
        System.out.println("累積總片數：" + fridayGroupBuy.getCurrentQuantity() + " 片");
        System.out.println("最終狀態：" + fridayGroupBuy.getStatus());
    }
}
