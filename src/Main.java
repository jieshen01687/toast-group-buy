import model.GroupBuy;
import model.OrderItem;
import model.ToastProduct;
import service.GroupBuyService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🍞 歡迎使用吐司團購系統 (Toast Group-Buy ) ===\n");

       // 1. 初始化商品資料（全系列以香濃奶酥為基底，均一價 70 元）
        ToastProduct cocoaToast = new ToastProduct(2, "法芙娜可可厚片", new BigDecimal("70.00"), "招牌奶酥基底搭配法國頂級法芙娜可可粉", "images/valrhona_cocoa.jpg");
        ToastProduct matchaToast = new ToastProduct(3, "靜岡抹茶厚片", new BigDecimal("70.00"), "招牌奶酥基底佐日本靜岡抹茶", "images/shizuoka_matcha.jpg");
        // 2. 團主發起一筆新的團購（初始累積數量為 0，狀態為 OPEN）
        GroupBuy fridayGroupBuy = new GroupBuy(
                1,
                101,
                "週五下午茶！超人氣厚片吐司團",
                100, // 成團目標數量
                0,   // 目前累積數量
                "OPEN",
                LocalDateTime.now().plusDays(3)
        );

        System.out.println("【開團成功】" + fridayGroupBuy.getTitle() + "（目前狀態：" + fridayGroupBuy.getStatus() + "）");
        System.out.println("--------------------------------------------------");

        GroupBuyService groupBuyService = new GroupBuyService();

        // 3. 模擬第一筆大單：訂購 180 片法芙娜可可厚片（尚未超過 200 片）
        OrderItem order1 = new OrderItem(1, fridayGroupBuy.getId(), 201, cocoaToast.getId(), 180, "部門下午茶", LocalDateTime.now());
        System.out.println("團員 A 下單了 " + order1.getQuantity() + " 片「" + cocoaToast.getName() + "」...");
        groupBuyService.joinGroupBuy(fridayGroupBuy, order1);

        System.out.println("--------------------------------------------------");

        // 4. 模擬第二筆訂單：訂購 50 片靜岡抹茶厚片（累積達 230 片，觸發超過 200 片轉預購機制！）
        OrderItem order2 = new OrderItem(2, fridayGroupBuy.getId(), 202, matchaToast.getId(), 50, "不切邊", LocalDateTime.now());
        System.out.println("團員 B 下單了 " + order2.getQuantity() + " 片「" + matchaToast.getName() + "」...");
        groupBuyService.joinGroupBuy(fridayGroupBuy, order2);

        System.out.println("--------------------------------------------------");
        System.out.println("【最終團購狀態總覽】");
        System.out.println("團購標題：" + fridayGroupBuy.getTitle());
        System.out.println("累積總片數：" + fridayGroupBuy.getCurrentQuantity() + " 片");
        System.out.println("最終狀態：" + fridayGroupBuy.getStatus());
    }
}
