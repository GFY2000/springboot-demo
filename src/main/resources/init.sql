-- 创建数据库
CREATE DATABASE IF NOT EXISTS springboot_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE springboot_demo;

-- 创建用户表（可选，Spring Boot会自动创建）
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入测试数据
INSERT INTO users (username, email, name, phone, address, created_at, updated_at) VALUES
('admin', 'admin@example.com', '管理员', '13800138001', '北京市朝阳区', NOW(), NOW()),
('zhangsan', 'zhangsan@example.com', '张三', '13800138002', '上海市浦东新区', NOW(), NOW()),
('lisi', 'lisi@example.com', '李四', '13800138003', '广州市天河区', NOW(), NOW()),
('wangwu', 'wangwu@example.com', '王五', '13800138004', '深圳市南山区', NOW(), NOW()),
('zhaoliu', 'zhaoliu@example.com', '赵六', '13800138005', '杭州市西湖区', NOW(), NOW());
