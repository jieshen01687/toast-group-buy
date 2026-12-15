-- 建立資料庫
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

-- 3. 開團表
CREATE TABLE group_buys (
    id INT PRIMARY KEY AUTO_INCREMENT,
    host_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    target_quantity INT NOT NULL,
    current_quantity INT DEFAULT 0,
    status VARCHAR(20) DEFAULT 'OPEN',
    deadline DATETIME NOT NULL,
    FOREIGN KEY (host_id) REFERENCES users(id)
);

-- 4. 跟團明細
CREATE TABLE order_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    group_buy_id INT NOT NULL,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    note VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (group_buy_id) REFERENCES group_buys(id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES toast_products(id)
);

-- 5. 預設寫入 8 款厚片吐司商品資料
INSERT INTO toast_products (name, price, description, image_url) VALUES
('經典原味厚片', 70.00, '嚴選日本麵粉與鮮乳烘焙，外酥內軟純粹奶香', 'images/original.jpg'),
('法芙娜可可厚片', 70.00, '使用法國頂級法芙娜可可粉，濃郁微苦不甜膩', 'images/valrhona_cocoa.jpg'),
('靜岡抹茶厚片', 70.00, '日本靜岡產地直送抹茶醬，茶韻回甘', 'images/shizuoka_matcha.jpg'),
('法式香蒜厚片', 70.00, '新鮮蒜末搭配發酵奶油與巴西里葉，鹹香酥脆', 'images/french_garlic.jpg'),
('花生熔岩厚片', 70.00, '香濃顆粒花生醬，烘烤後呈現爆漿熔岩口感', 'images/peanut_lava.jpg'),
('皇家伯爵厚片', 70.00, '融入斯里蘭卡伯爵茶葉，帶有淡雅佛手柑香氣', 'images/earl_grey.jpg'),
('京都焙茶厚片', 70.00, '京都宇治低溫烘焙茶粉，溫潤堅果炭焙香', 'images/kyoto_hojicha.jpg'),
('玄米抹茶厚片', 70.00, '靜岡抹茶搭配酥脆炒玄米粒，雙重茶香與口感', 'images/genmai_matcha.jpg');
