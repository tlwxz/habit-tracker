-- 用户表
CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       phone VARCHAR(20),
                       avatar VARCHAR(200),
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 行为类型表（删除 unit 字段）
CREATE TABLE behavior_types (
                                id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                name VARCHAR(50) NOT NULL,
                                description TEXT,
                                icon VARCHAR(100),
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 行为记录表
CREATE TABLE behavior_records (
                                  id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                  user_id BIGINT NOT NULL,
                                  behavior_type_id BIGINT NOT NULL,
                                  quantity DECIMAL(10,2) DEFAULT 1,
                                  unit VARCHAR(20), -- 保留 unit 字段用于记录单位，但不强制约束
                                  description TEXT,
                                  image_proof VARCHAR(200),
                                  record_date DATE NOT NULL,
                                  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                  FOREIGN KEY (user_id) REFERENCES users(id),
                                  FOREIGN KEY (behavior_type_id) REFERENCES behavior_types(id)
);

-- 成就徽章表（添加 behavior_type_id 外键）
CREATE TABLE achievements (
                              id BIGINT PRIMARY KEY AUTO_INCREMENT,
                              name VARCHAR(50) NOT NULL,
                              description TEXT,
                              icon VARCHAR(100),
                              requirement_type VARCHAR(50) NOT NULL, -- COUNT 或 QUANTITY
                              requirement_value INT NOT NULL,
                              rarity VARCHAR(20) DEFAULT '普通',
                              behavior_type_id BIGINT NOT NULL,
                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              FOREIGN KEY (behavior_type_id) REFERENCES behavior_types(id)
);

-- 用户成就表
CREATE TABLE user_achievements (
                                   id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                   user_id BIGINT NOT NULL,
                                   achievement_id BIGINT NOT NULL,
                                   earned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                   FOREIGN KEY (user_id) REFERENCES users(id),
                                   FOREIGN KEY (achievement_id) REFERENCES achievements(id),
                                   UNIQUE KEY unique_user_achievement (user_id, achievement_id)
);

-- 管理员表
CREATE TABLE admins (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                        username VARCHAR(50) UNIQUE NOT NULL,
                        password VARCHAR(100) NOT NULL,
                        role VARCHAR(20) DEFAULT 'ADMIN',
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 操作日志表
CREATE TABLE operation_logs (
                                id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                admin_id BIGINT,
                                operation_type VARCHAR(50) NOT NULL,
                                operation_desc TEXT,
                                ip_address VARCHAR(45),
                                user_agent TEXT,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                FOREIGN KEY (admin_id) REFERENCES admins(id)
);

-- 插入测试数据
INSERT INTO behavior_types (name, description, icon) VALUES
                                                         ('阅读', '每日阅读打卡', 'book'),
                                                         ('运动', '运动健身打卡', 'dumbbell'),
                                                         ('学习', '学习新知识', 'graduation-cap'),
                                                         ('早起', '早起打卡', 'sun'),
                                                         ('喝水', '每日饮水', 'tint');

INSERT INTO achievements (name, description, icon, requirement_type, requirement_value, rarity, behavior_type_id) VALUES
                                                                                                                      ('阅读新手', '累计阅读7天', 'book-medal', 'DAYS', 7, '普通', 1),
                                                                                                                      ('阅读达人', '累计阅读30天', 'book-star', 'DAYS', 30, '稀有', 1),
                                                                                                                      ('运动健将', '累计运动20次', 'dumbbell-medal', 'COUNT', 20, '稀有', 2),
                                                                                                                      ('学习标兵', '累计学习50小时', 'graduation-star', 'QUANTITY', 50, '史诗', 3),
                                                                                                                      ('早起之星', '连续早起7天', 'sun-medal', 'DAYS', 7, '稀有', 4),
                                                                                                                      ('水神', '累计喝水100杯', 'tint-star', 'COUNT', 100, '普通', 5);

INSERT INTO admins (username, password) VALUES
    ('admin', '$2a$10$FYLi1maO8ZnfL7fsv/6Bx.UiiLrhLwt7/TZdolbpaVbgd.O3DGOxm'); -- password: admin123
