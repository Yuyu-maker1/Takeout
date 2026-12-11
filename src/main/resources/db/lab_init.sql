-- 实训3、实训4 实验数据初始化脚本
-- 在已有 meesh_db 数据库执行本脚本即可，不会改动原有 13 张表的数据。

-- ============================================================
-- 实训3：Sa-Token + RBAC 动态权限数据
-- 密码使用 BCrypt 加密（Sa-Token BCrypt.hashpw，PPT 要求）：
--   lab_admin / admin123 -> $2a$10$0XM34pyQovbXigs.gEzkhuGj7jnQSd0jcBjTumSyF5vlss9AVc8MK
--   lab_user  / 123456   -> $2a$10$MZgJGaxntgOaf/po5PqJM.oftkYcuohL8rGhI14VxtWYVT2lUFZl2
--   zhangsan / 123456   -> 与上同哈希（PPT 普通用户演示账号）
-- ============================================================

INSERT IGNORE INTO `sys_user`
  (`id`, `user_name`, `password`, `name`, `status`, `create_time`, `update_time`, `is_deleted`, `version`)
VALUES
  (1001, 'lab_admin', '$2a$10$0XM34pyQovbXigs.gEzkhuGj7jnQSd0jcBjTumSyF5vlss9AVc8MK', '实验室管理员', 1, NOW(), NOW(), 0, 0),
  (1002, 'lab_user',  '$2a$10$MZgJGaxntgOaf/po5PqJM.oftkYcuohL8rGhI14VxtWYVT2lUFZl2', '实验室普通用户', 1, NOW(), NOW(), 0, 0),
  (1003, 'zhangsan',  '$2a$10$MZgJGaxntgOaf/po5PqJM.oftkYcuohL8rGhI14VxtWYVT2lUFZl2', '张三（PPT 普通用户演示账号）', 1, NOW(), NOW(), 0, 0);

CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` bigint NOT NULL,
  `role_name` varchar(50) DEFAULT NULL COMMENT '角色名称',
  `role_code` varchar(50) DEFAULT NULL COMMENT '角色编码',
  `description` varchar(200) DEFAULT NULL COMMENT '角色描述',
  `sort` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  `version` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

CREATE TABLE IF NOT EXISTS `sys_permission` (
  `id` bigint NOT NULL,
  `permission_name` varchar(50) DEFAULT NULL COMMENT '权限名称',
  `permission_code` varchar(100) DEFAULT NULL COMMENT '权限标识，如 user:add',
  `resource_type` varchar(20) DEFAULT NULL COMMENT '资源类型：menu/button/api',
  `path` varchar(200) DEFAULT NULL COMMENT '菜单路径',
  `parent_id` bigint DEFAULT 0 COMMENT '父级id',
  `sort` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  `version` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权限表';

CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `id` bigint NOT NULL,
  `user_id` bigint NOT NULL COMMENT '用户id',
  `role_id` bigint NOT NULL COMMENT '角色id',
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  `version` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_role_user` (`user_id`),
  KEY `idx_user_role_role` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

CREATE TABLE IF NOT EXISTS `sys_role_permission` (
  `id` bigint NOT NULL,
  `role_id` bigint NOT NULL COMMENT '角色id',
  `permission_id` bigint NOT NULL COMMENT '权限id',
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  `version` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_role_perm_role` (`role_id`),
  KEY `idx_role_perm_perm` (`permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色权限关联表';

INSERT IGNORE INTO `sys_role` (`id`,`role_name`,`role_code`,`description`,`sort`,`create_time`,`update_time`,`is_deleted`,`version`) VALUES
  (2001, '管理员', 'ADMIN', '拥有用户新增、修改、删除等全部权限', 1, NOW(), NOW(), 0, 0),
  (2002, '普通用户', 'USER', '仅拥有查询权限', 2, NOW(), NOW(), 0, 0);

INSERT IGNORE INTO `sys_permission`
  (`id`,`permission_name`,`permission_code`,`resource_type`,`path`,`parent_id`,`sort`,`create_time`,`update_time`,`is_deleted`,`version`) VALUES
  (3001, '查看用户', 'user:list',   'api', '/sys_user/page',     0, 1, NOW(), NOW(), 0, 0),
  (3002, '新增用户', 'user:add',    'api', '/sys_user',          0, 2, NOW(), NOW(), 0, 0),
  (3003, '修改用户', 'user:update', 'api', '/sys_user',          0, 3, NOW(), NOW(), 0, 0),
  (3004, '删除用户', 'user:delete', 'api', '/sys_user/{id}',     0, 4, NOW(), NOW(), 0, 0),
  (3005, '删除订单', 'order:delete','api', '/orders/{id}',       0, 5, NOW(), NOW(), 0, 0);

INSERT IGNORE INTO `sys_user_role` (`id`,`user_id`,`role_id`,`create_time`,`update_time`,`is_deleted`,`version`) VALUES
  (4001, 1001, 2001, NOW(), NOW(), 0, 0),
  (4002, 1002, 2002, NOW(), NOW(), 0, 0),
  (4003, 1003, 2002, NOW(), NOW(), 0, 0);

INSERT IGNORE INTO `sys_role_permission` (`id`,`role_id`,`permission_id`,`create_time`,`update_time`,`is_deleted`,`version`) VALUES
  (5001, 2001, 3001, NOW(), NOW(), 0, 0),
  (5002, 2001, 3002, NOW(), NOW(), 0, 0),
  (5003, 2001, 3003, NOW(), NOW(), 0, 0),
  (5004, 2001, 3004, NOW(), NOW(), 0, 0),
  (5005, 2001, 3005, NOW(), NOW(), 0, 0),
  (5006, 2002, 3001, NOW(), NOW(), 0, 0);

-- ============================================================
-- 实训4：RabbitMQ 异步库存与延迟队列数据
-- ============================================================

CREATE TABLE IF NOT EXISTS `dish_inventory` (
  `id` bigint NOT NULL,
  `dish_id` bigint NOT NULL COMMENT '菜品id',
  `available` int NOT NULL DEFAULT 0 COMMENT '可用库存',
  `frozen` int NOT NULL DEFAULT 0 COMMENT '冻结库存',
  `create_time` datetime NOT NULL,
  `update_time` datetime NOT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  `version` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dish_inventory_dish` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品库存表';

INSERT IGNORE INTO `dish_inventory`
  (`id`,`dish_id`,`available`,`frozen`,`create_time`,`update_time`,`is_deleted`,`version`)
VALUES
  (6001, 1397849739276890114, 100, 0, NOW(), NOW(), 0, 0),
  (6002, 1397850140982161409, 100, 0, NOW(), NOW(), 0, 0);
