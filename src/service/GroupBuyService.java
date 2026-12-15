package service;

import model.GroupBuy;
import model.OrderItem;

public class GroupBuyService {

    // 定義預購門檻常數：超過 200 片就自動轉為預購
    private static final int PRE_ORDER_THRESHOLD = 200;

    /**
     * 處理跟團下單邏輯：累加數量，並依序判斷是否達到成團門檻（預設 35 片）或超過 200 片轉為預購
     *
     * @param groupBuy 目前的開團資訊
     * @param newOrder 新的跟團明細
     * @return 更新後的開團資訊
     */
    public GroupBuy joinGroupBuy(GroupBuy groupBuy, OrderItem newOrder) {
        // 1. 檢查團購是否已經結單
        if ("CLOSED".equals(groupBuy.getStatus())) {
            System.out.println("此團購已經結單，無法再跟團！");
            return groupBuy;
        }

        // 2. 累加最新的訂購數量
        int updatedQuantity = groupBuy.getCurrentQuantity() + newOrder.getQuantity();
        groupBuy.setCurrentQuantity(updatedQuantity);

        // 3. 核心商業邏輯：優先判斷單量是否超過 200 片（轉為預購單）
        if (updatedQuantity > PRE_ORDER_THRESHOLD && !"PRE_ORDER".equals(groupBuy.getStatus())) {
            groupBuy.setStatus("PRE_ORDER");
            System.out.println("【平台通知】團購「" + groupBuy.getTitle() + "」累積已達 " + updatedQuantity + " 片（超過 200 片），狀態已自動轉為預購單（PRE_ORDER）！");
        } 
        // 4. 判斷是否達到成團門檻（預設 35 片，讀取 groupBuy.getTargetQuantity()）
        else if (updatedQuantity >= groupBuy.getTargetQuantity() && "OPEN".equals(groupBuy.getStatus())) {
            groupBuy.setStatus("GROUPED");
            System.out.println("【平台通知】團購「" + groupBuy.getTitle() + "」累積已達 " + updatedQuantity + " 片（達到 " + groupBuy.getTargetQuantity() + " 片門檻），已正式成團（GROUPED）！");
        } 
        else {
            System.out.println("跟團成功！目前累積總數：" + updatedQuantity + " 片，目前狀態：" + groupBuy.getStatus());
        }

        return groupBuy;
    }

    /**
     * 單獨檢查並更新開團狀態的方法（可用於從資料庫讀取後驗證）
     */
    public void checkAndUpdateStatus(GroupBuy groupBuy) {
        if ("CLOSED".equals(groupBuy.getStatus())) {
            return;
        }
        if (groupBuy.getCurrentQuantity() > PRE_ORDER_THRESHOLD) {
            groupBuy.setStatus("PRE_ORDER");
        } else if (groupBuy.getCurrentQuantity() >= groupBuy.getTargetQuantity()) {
            groupBuy.setStatus("GROUPED");
        }
    }
}
