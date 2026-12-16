CREATE DATABASE IF NOT EXISTS toast_group_buy DEFAULT CHARACTER SET utf8mb4;
USE toast_group_buy;

-- 1. 會員資料表
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER'
);

-- 2. 商品表
CREATE TABLE toast_products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT,
    image_url VARCHAR(255)
);

-- 3. 開團表（取消35片成團門檻，改為固定14天開團期，達300片轉預購單）
CREATE TABLE group_buys (
    id INT PRIMARY KEY AUTO_INCREMENT,
    host_id INT NOT NULL,
    pre_order_threshold INT NOT NULL DEFAULT 300 COMMENT '預購單門檻 (14天內達300片轉預購)',
    current_quantity INT NOT NULL DEFAULT 0 COMMENT '目前已確認成立之總片數',
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN' COMMENT 'OPEN(開團中-不限片數皆可訂購) / PRE_ORDER(預購單)',
    bank_account VARCHAR(50) NOT NULL DEFAULT '812-20081234567899' COMMENT '指定轉帳帳號',
    account_name VARCHAR(50) NOT NULL DEFAULT '沈施施' COMMENT '指定戶名',
    start_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '開團開始時間',
    deadline DATETIME NOT NULL COMMENT '開團截止時間 (開團後14天)',
    FOREIGN KEY (host_id) REFERENCES users(id)
);

-- 4. 跟團明細（單筆20片免運、未滿固定運費60元、24小時線上轉帳）
CREATE TABLE order_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    group_buy_id INT NOT NULL,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    shipping_method VARCHAR(20) NOT NULL COMMENT 'DELIVERY(宅配) 或 CVS(超商取貨)',
    shipping_fee INT NOT NULL DEFAULT 0 COMMENT '運費 (單筆滿20片免運，未滿固定60元)',
    payment_method VARCHAR(20) NOT NULL DEFAULT 'ONLINE_TRANSFER' COMMENT '僅限線上轉帳',
    payment_status VARCHAR(20) NOT NULL DEFAULT 'UNPAID' COMMENT 'UNPAID(未轉帳) / PAID(已轉帳)',
    payment_deadline TIMESTAMP NOT NULL COMMENT '付款期限 (下單後24小時內)',
    order_status VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING(待付款未成立) / CONFIRMED(已付款成立) / CANCELLED(逾期取消)',
    note VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_shipping_method CHECK (shipping_method IN ('DELIVERY', 'CVS')),
    CONSTRAINT chk_payment_method CHECK (payment_method = 'ONLINE_TRANSFER'),
    FOREIGN KEY (group_buy_id) REFERENCES group_buys(id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES toast_products(id)
);

-- 5.8款厚片吐司商品資料（全系列香濃奶酥基底，均一價 70 元）
INSERT INTO toast_products (name, price, description, image_url) VALUES
('經典原味厚片', 70.00, '純粹香濃招牌奶酥基底，外酥內軟最經典', 'images/original.jpg'),
('法芙娜可可厚片', 70.00, '招牌奶酥基底搭配法國頂級法芙娜可可粉，濃郁微苦不甜膩', 'images/valrhona_cocoa.jpg'),
('靜岡抹茶厚片', 70.00, '招牌奶酥基底佐日本靜岡產地直送抹茶，茶韻回甘', 'images/shizuoka_matcha.jpg'),
('法式香蒜厚片', 70.00, '招牌奶酥基底融合新鮮蒜末與巴西里葉，鹹甜交織超涮嘴', 'images/french_garlic.jpg'),
('花生熔岩厚片', 70.00, '招牌奶酥基底疊加香濃顆粒花生醬，烘烤後呈現爆漿熔岩口感', 'images/peanut_lava.jpg'),
('皇家伯爵厚片', 70.00, '招牌奶酥基底融入斯里蘭卡伯爵茶葉，帶有淡雅佛手柑香氣', 'images/earl_grey.jpg'),
('京都焙茶厚片', 70.00, '招牌奶酥基底結合京都宇治低溫烘焙茶粉，溫潤堅果炭焙香', 'images/kyoto_hojicha.jpg'),
('玄米抹茶厚片', 70.00, '招牌奶酥基底搭配靜岡抹茶與酥脆炒玄米粒，雙重茶香與口感', 'images/genmai_matcha.jpg');
