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
