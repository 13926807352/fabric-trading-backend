/*
 Navicat Premium Dump SQL

 Source Server         : 创新10月班
 Source Server Type    : MySQL
 Source Server Version : 80043 (8.0.43)
 Source Host           : localhost:3306
 Source Schema         : disha

 Target Server Type    : MySQL
 Target Server Version : 80043 (8.0.43)
 File Encoding         : 65001

 Date: 01/07/2026 13:43:28
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for agent
-- ----------------------------
DROP TABLE IF EXISTS `agent`;
CREATE TABLE `agent`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '关联用户ID',
  `agent_level` tinyint NULL DEFAULT 1 COMMENT '代理等级(1:一级 2:二级)',
  `total_commission` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '累计佣金',
  `unsettled_commission` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '未结算佣金',
  `settled_commission` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '已结算佣金',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态(1:正常 0:禁用)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代理商表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of agent
-- ----------------------------

-- ----------------------------
-- Table structure for agent_statistics
-- ----------------------------
DROP TABLE IF EXISTS `agent_statistics`;
CREATE TABLE `agent_statistics`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `agent_id` bigint NOT NULL COMMENT '代理商ID',
  `month` varchar(7) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '统计月份(yyyy-MM)',
  `total_order` int NULL DEFAULT 0 COMMENT '累计订单数',
  `total_commission` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '累计佣金',
  `new_user` int NULL DEFAULT 0 COMMENT '新增下级用户数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_agent_month`(`agent_id` ASC, `month` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代理商统计报表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of agent_statistics
-- ----------------------------

-- ----------------------------
-- Table structure for app_category_item
-- ----------------------------
DROP TABLE IF EXISTS `app_category_item`;
CREATE TABLE `app_category_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `category_id` bigint NOT NULL COMMENT '分类ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_category_goods`(`category_id` ASC, `goods_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '分类关联商品' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of app_category_item
-- ----------------------------

-- ----------------------------
-- Table structure for category
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `pid` bigint NULL DEFAULT 0 COMMENT '父分类ID，0=顶级',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '分类图片',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '1启用 0禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of category
-- ----------------------------
INSERT INTO `category` VALUES (1, '123', 0, '', 0, 1, NULL, NULL, 1);
INSERT INTO `category` VALUES (2, '默认分类', 0, '', 0, 1, NULL, NULL, 0);
INSERT INTO `category` VALUES (3, '12', 0, '', 0, 1, NULL, NULL, 0);
INSERT INTO `category` VALUES (4, '123', 0, '', 0, 1, NULL, NULL, 1);

-- ----------------------------
-- Table structure for coupon
-- ----------------------------
DROP TABLE IF EXISTS `coupon`;
CREATE TABLE `coupon`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '优惠券ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '优惠券名称',
  `type` tinyint NOT NULL COMMENT '优惠券类型（1-满减 2-折扣 3-无门槛）',
  `amount` decimal(10, 2) NOT NULL COMMENT '优惠券金额/折扣率',
  `min_order_amount` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '最低使用订单金额',
  `start_time` datetime NOT NULL COMMENT '生效时间',
  `end_time` datetime NOT NULL COMMENT '失效时间',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态（0-禁用 1-启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_time`(`start_time` ASC, `end_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '优惠券表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon
-- ----------------------------
INSERT INTO `coupon` VALUES (2, '2.', 0, 0.00, 0.00, '1970-01-01 08:00:00', '1970-01-01 08:00:00', 1, '2026-05-18 17:38:07', '2026-05-18 17:38:07');

-- ----------------------------
-- Table structure for distribution_setting
-- ----------------------------
DROP TABLE IF EXISTS `distribution_setting`;
CREATE TABLE `distribution_setting`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `commission_ratio` decimal(10, 2) NULL DEFAULT NULL COMMENT '分销佣金比例(%)',
  `level1_ratio` decimal(10, 2) NULL DEFAULT NULL COMMENT '一级分销比例(%)',
  `level2_ratio` decimal(10, 2) NULL DEFAULT NULL COMMENT '二级分销比例(%)',
  `min_withdraw` decimal(10, 2) NULL DEFAULT NULL COMMENT '最低提现金额',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态(1:启用 0:禁用)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '分销配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of distribution_setting
-- ----------------------------
INSERT INTO `distribution_setting` VALUES (1, NULL, NULL, NULL, NULL, 1, NULL, NULL);
INSERT INTO `distribution_setting` VALUES (2, NULL, NULL, NULL, NULL, 1, NULL, NULL);
INSERT INTO `distribution_setting` VALUES (3, NULL, NULL, NULL, NULL, 1, NULL, NULL);
INSERT INTO `distribution_setting` VALUES (4, NULL, NULL, NULL, NULL, 1, NULL, NULL);
INSERT INTO `distribution_setting` VALUES (5, NULL, NULL, NULL, NULL, 1, NULL, NULL);

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `category_id` bigint NOT NULL COMMENT '分类ID',
  `price` decimal(10, 2) NOT NULL COMMENT '商品售价',
  `original_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '商品原价',
  `stock` int NOT NULL DEFAULT 0 COMMENT '库存',
  `sales` int NOT NULL DEFAULT 0 COMMENT '销量',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态：1-上架 0-下架',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '商品描述',
  `cover_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '软删除：0-未删除 1-已删除',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '件' COMMENT '商品单位',
  `min_stock` int NULL DEFAULT 10 COMMENT '库存预警值',
  `stock_display` tinyint NULL DEFAULT 1 COMMENT '库存显示 0隐藏1显示',
  `sku_type` int NULL DEFAULT 0 COMMENT '规格类型 0=单规格 1=多规格',
  `oprice` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '市场价',
  `pprice` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '成本价',
  `cprice` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '会员价',
  `weight` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '重量',
  `volume` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '体积',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_deleted`(`deleted` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods
-- ----------------------------
INSERT INTO `goods` VALUES (1, '测试商品1', 1, 99.00, 199.00, 99, 0, 1, '这是一个测试商品', 'https://via.placeholder.com/400', '2026-05-09 16:24:24', NULL, 0, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (2, '测试商品2', 1, 129.00, 259.00, 50, 10, 1, '这是第二个测试商品', 'https://via.placeholder.com/400', '2026-05-09 16:24:24', '2026-05-09 16:24:24', 0, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (3, '测试商品3', 2, 59.00, 99.00, 200, 25, 0, '这是第三个测试商品', 'https://via.placeholder.com/400', '2026-05-09 16:24:24', '2026-05-09 16:24:24', 0, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (4, '123', 0, 0.00, 0.00, 100, 0, 1, NULL, '/static/images/default-goods.png', NULL, '2026-05-20 17:40:41', 1, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (5, '123', 2, 3.00, 2.00, 100, 0, 1, NULL, '/static/images/default-goods.png', NULL, '2026-05-20 17:40:41', 1, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (6, '123', 0, 0.00, 0.00, 100, 0, 1, NULL, '/static/images/default-goods.png', NULL, '2026-05-20 17:40:41', 1, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (7, '2', 0, 0.00, 0.00, 100, 0, 1, NULL, '/static/images/default-goods.png', NULL, '2026-05-20 17:40:41', 1, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (8, '123', 0, 0.00, 0.00, 100, 0, 1, NULL, '/static/images/default-goods.png', NULL, '2026-05-20 17:40:41', 1, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);
INSERT INTO `goods` VALUES (9, '12', 0, 0.00, 0.00, 100, 0, 1, NULL, NULL, NULL, NULL, 0, '件', 10, 1, 0, 0.00, 0.00, 0.00, 0.00, 0.00);

-- ----------------------------
-- Table structure for goods_banner
-- ----------------------------
DROP TABLE IF EXISTS `goods_banner`;
CREATE TABLE `goods_banner`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '轮播图ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '轮播图地址',
  `sort` int NULL DEFAULT 0 COMMENT '排序（升序）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品轮播图表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods_banner
-- ----------------------------
INSERT INTO `goods_banner` VALUES (1, 1, 'https://via.placeholder.com/800x400?text=Banner1', 1, '2026-05-24 17:08:33');
INSERT INTO `goods_banner` VALUES (2, 1, 'https://via.placeholder.com/800x400?text=Banner2', 2, '2026-05-24 17:08:33');

-- ----------------------------
-- Table structure for goods_comment
-- ----------------------------
DROP TABLE IF EXISTS `goods_comment`;
CREATE TABLE `goods_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `score` tinyint NULL DEFAULT NULL COMMENT '评分(1-5)',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态 0-待审核 1-已通过 2-已拒绝',
  `review_content` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods_comment
-- ----------------------------

-- ----------------------------
-- Table structure for goods_skus
-- ----------------------------
DROP TABLE IF EXISTS `goods_skus`;
CREATE TABLE `goods_skus`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'SKU ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `sku_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'SKU编码',
  `price` decimal(10, 2) NOT NULL COMMENT 'SKU售价',
  `stock` int NOT NULL DEFAULT 0 COMMENT 'SKU库存',
  `spec_value_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格值ID集合（逗号分隔）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_sku_code`(`sku_code` ASC) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品SKU表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods_skus
-- ----------------------------

-- ----------------------------
-- Table structure for goods_skus_card
-- ----------------------------
DROP TABLE IF EXISTS `goods_skus_card`;
CREATE TABLE `goods_skus_card`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '规格卡ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '规格名称（如：颜色、尺寸）',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `goods_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品规格卡表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods_skus_card
-- ----------------------------
INSERT INTO `goods_skus_card` VALUES (1, '规格选项', 50, NULL, NULL, 9);
INSERT INTO `goods_skus_card` VALUES (2, '规格选项', 50, NULL, NULL, 9);

-- ----------------------------
-- Table structure for goods_skus_card_value
-- ----------------------------
DROP TABLE IF EXISTS `goods_skus_card_value`;
CREATE TABLE `goods_skus_card_value`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '规格值ID',
  `card_id` bigint NOT NULL COMMENT '规格卡ID',
  `value` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '规格值（如：红色、XL）',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_card_id`(`card_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品规格值表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods_skus_card_value
-- ----------------------------
INSERT INTO `goods_skus_card_value` VALUES (1, 1, '12', 50, '2026-05-21 16:31:02');
INSERT INTO `goods_skus_card_value` VALUES (2, 1, '', 50, '2026-05-21 16:31:04');

-- ----------------------------
-- Table structure for image
-- ----------------------------
DROP TABLE IF EXISTS `image`;
CREATE TABLE `image`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '图片ID',
  `class_id` bigint NOT NULL COMMENT '所属分类ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片名称',
  `url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片存储路径/URL',
  `size` bigint NULL DEFAULT 0 COMMENT '图片大小（字节）',
  `file_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '文件类型（jpg/png等）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_class_id`(`class_id` ASC) USING BTREE,
  CONSTRAINT `fk_image_class` FOREIGN KEY (`class_id`) REFERENCES `image_class` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '图片表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of image
-- ----------------------------

-- ----------------------------
-- Table structure for image_class
-- ----------------------------
DROP TABLE IF EXISTS `image_class`;
CREATE TABLE `image_class`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '图片分类ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `sort` int NULL DEFAULT 0 COMMENT '排序号（升序）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) NULL DEFAULT 0 COMMENT '是否删除（0-未删，1-已删）',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_name`(`name` ASC) USING BTREE,
  INDEX `idx_sort`(`sort` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '图片分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of image_class
-- ----------------------------
INSERT INTO `image_class` VALUES (1, '布料', NULL, '2026-05-11 17:11:23', '2026-05-11 17:21:36', 1);
INSERT INTO `image_class` VALUES (2, '尼龙', NULL, '2026-05-11 17:22:37', '2026-05-11 17:31:15', 1);
INSERT INTO `image_class` VALUES (3, '尼龙', NULL, '2026-05-11 17:31:21', '2026-05-11 17:35:45', 1);
INSERT INTO `image_class` VALUES (4, '尼龙', NULL, '2026-05-11 17:35:52', '2026-05-11 17:35:52', 0);

-- ----------------------------
-- Table structure for manager
-- ----------------------------
DROP TABLE IF EXISTS `manager`;
CREATE TABLE `manager`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '管理员账号',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码（BCrypt加密）',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '昵称',
  `role_id` bigint NULL DEFAULT NULL COMMENT '角色ID',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态 1-启用 0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `last_login_time` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of manager
-- ----------------------------
INSERT INTO `manager` VALUES (1, 'admin', '$2a$10$cB3UE4CROUKu/O29nEniqOaXODrciOmKmvaPz3hyXRKU/9aI6Ltnm', '超级管理员', 1, 1, '2026-04-22 19:36:08', NULL, '2026-07-01 11:29:18', NULL, NULL, NULL);
INSERT INTO `manager` VALUES (3, '23', '$2a$10$BuZ02spA/VonM1vKwm5cS.hOeEOaszDdTdWKGVaZFHxlGxyYlOGae', NULL, NULL, 1, NULL, NULL, NULL, '', NULL, NULL);

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '通知ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '通知标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '通知内容',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态（1：启用，0：禁用）',
  `admin_id` bigint NULL DEFAULT NULL COMMENT '发布管理员ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统通知表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (1, '说的', '是的是的', '2026-05-12 13:45:15', '2026-05-12 13:45:15', 1, NULL);
INSERT INTO `notice` VALUES (2, '操作', '大大', '2026-05-12 15:06:24', '2026-05-12 15:06:24', 1, NULL);

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态 1-启用 0-禁用',
  `rule_ids` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '关联权限规则ID集合（逗号分隔）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (1, '根据', 1, NULL, '2026-05-12 17:09:34', '2026-05-12 17:09:34');
INSERT INTO `role` VALUES (2, '12', 1, NULL, '2026-05-12 17:37:21', '2026-05-12 17:37:21');
INSERT INTO `role` VALUES (3, '13', 1, NULL, '2026-05-18 17:39:47', '2026-05-18 17:39:47');

-- ----------------------------
-- Table structure for rule
-- ----------------------------
DROP TABLE IF EXISTS `rule`;
CREATE TABLE `rule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '规则ID',
  `rule_id` bigint NULL DEFAULT 0 COMMENT '父规则ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '未命名',
  `menu` tinyint(1) NULL DEFAULT 1 COMMENT '菜单/规则 1-菜单 0-规则',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图标',
  `frontpath` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '前端路由',
  `condition` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '后端规则',
  `method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'GET' COMMENT '请求方式',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态 1-启用 0-禁用',
  `order` int NULL DEFAULT 50 COMMENT '排序',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_rule_id`(`rule_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '权限规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rule
-- ----------------------------
INSERT INTO `rule` VALUES (1, 21, '主控台', 1, 'HomeFilled', '/', NULL, NULL, 1, 1, '2026-05-12 17:05:47', '2026-05-14 15:01:53');
INSERT INTO `rule` VALUES (2, 22, '商品管理', 1, 'Goods', '/goods/list', NULL, NULL, 1, 2, '2026-05-12 17:05:47', '2026-05-14 13:50:46');
INSERT INTO `rule` VALUES (3, 22, '分类管理', 1, 'Menu', '/category/list', NULL, NULL, 1, 3, '2026-05-12 17:05:47', '2026-05-14 15:01:58');
INSERT INTO `rule` VALUES (4, 23, '用户列表', 1, 'User', '/user/list', NULL, NULL, 1, 4, '2026-05-12 17:05:47', '2026-05-14 13:51:02');
INSERT INTO `rule` VALUES (5, 24, '订单列表', 1, 'Order', '/order/list', NULL, NULL, 1, 5, '2026-05-12 17:05:47', '2026-05-14 13:51:11');
INSERT INTO `rule` VALUES (6, 24, '评论管理', 1, 'Comment', '/comment/list', NULL, NULL, 1, 6, '2026-05-12 17:05:47', '2026-05-14 15:02:05');
INSERT INTO `rule` VALUES (7, 28, '图库管理', 1, 'Picture', '/image/list', NULL, NULL, 1, 7, '2026-05-12 17:05:47', '2026-05-14 15:02:28');
INSERT INTO `rule` VALUES (8, 28, '公告管理', 1, 'Message', '/notice/list', NULL, NULL, 1, 8, '2026-05-12 17:05:47', '2026-05-14 15:02:33');
INSERT INTO `rule` VALUES (9, 26, '基础设置', 1, 'Setting', '/setting/base', NULL, NULL, 1, 9, '2026-05-12 17:05:47', '2026-05-14 15:02:16');
INSERT INTO `rule` VALUES (10, 22, '优惠券列表', 1, 'Coupon', '/coupon/list', NULL, NULL, 1, 10, '2026-05-12 17:05:47', '2026-05-14 15:02:40');
INSERT INTO `rule` VALUES (11, 25, '管理员管理', 1, 'Manager', '/manager/list', NULL, NULL, 1, 11, '2026-05-12 17:05:47', '2026-05-14 13:55:02');
INSERT INTO `rule` VALUES (12, 25, '权限管理', 1, 'Access', '/access/list', NULL, NULL, 1, 12, '2026-05-12 17:05:47', '2026-05-14 15:02:11');
INSERT INTO `rule` VALUES (13, 25, '角色管理', 1, 'Role', '/role/list', NULL, NULL, 1, 13, '2026-05-12 17:05:47', '2026-05-14 13:55:04');
INSERT INTO `rule` VALUES (14, 22, '规格管理', 1, 'Sku', '/skus/list', NULL, NULL, 1, 14, '2026-05-12 17:05:47', '2026-05-14 15:02:40');
INSERT INTO `rule` VALUES (15, 23, '会员等级', 1, 'Level', '/level/list', NULL, NULL, 1, 15, '2026-05-12 17:05:47', '2026-05-14 15:01:18');
INSERT INTO `rule` VALUES (16, 26, '交易设置', 1, 'Pay', '/setting/buy', NULL, NULL, 1, 16, '2026-05-12 17:05:47', '2026-05-14 15:02:22');
INSERT INTO `rule` VALUES (17, 26, '物流设置', 1, 'Ship', '/setting/ship', NULL, NULL, 1, 17, '2026-05-12 17:05:47', '2026-05-14 13:58:01');
INSERT INTO `rule` VALUES (18, 27, '分销员管理', 1, 'Distribution', '/distribution/index', NULL, NULL, 1, 18, '2026-05-12 17:05:47', '2026-05-14 13:58:12');
INSERT INTO `rule` VALUES (19, 27, '分销设置', 1, 'DistributionSetting', '/distribution/setting', NULL, NULL, 1, 19, '2026-05-12 17:05:47', '2026-05-14 13:58:12');
INSERT INTO `rule` VALUES (21, 0, '后台面板', 1, 'Odometer', '', NULL, 'GET', 1, 1, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (22, 0, '商品管理', 1, 'ShoppingCart', '', NULL, 'GET', 1, 2, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (23, 0, '用户管理', 1, 'UserFilled', '', NULL, 'GET', 1, 3, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (24, 0, '订单管理', 1, 'List', '', NULL, 'GET', 1, 4, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (25, 0, '管理员管理', 1, 'User', '', NULL, 'GET', 1, 5, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (26, 0, '系统设置', 1, 'Setting', '', NULL, 'GET', 1, 6, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (27, 0, '分销模块', 1, 'ShoppingCart', '', NULL, 'GET', 1, 7, '2026-05-14 13:49:49', '2026-05-14 13:49:49');
INSERT INTO `rule` VALUES (28, 0, '其他模块', 1, 'More', '', NULL, 'GET', 1, 8, '2026-05-14 13:49:49', '2026-05-14 13:49:49');

-- ----------------------------
-- Table structure for skus
-- ----------------------------
DROP TABLE IF EXISTS `skus`;
CREATE TABLE `skus`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '规格ID',
  `goods_id` bigint NOT NULL DEFAULT 0 COMMENT '关联商品ID',
  `sku_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '默认规格' COMMENT '规格名称',
  `sku_price` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '规格价格',
  `stock` int NULL DEFAULT 0 COMMENT '库存数量',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-启用，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品规格表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of skus
-- ----------------------------
INSERT INTO `skus` VALUES (1, 0, '默认规格', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (2, 0, '默认规格', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (3, 0, '12', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (4, 0, '5', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (5, 0, '21', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (6, 0, '54', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (7, 0, '1', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (8, 0, '54', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (9, 0, '64', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (10, 0, '51', 0.00, 0, 1, NULL, NULL);
INSERT INTO `skus` VALUES (11, 0, '5', 0.00, 0, 1, NULL, NULL);

-- ----------------------------
-- Table structure for statistics1
-- ----------------------------
DROP TABLE IF EXISTS `statistics1`;
CREATE TABLE `statistics1`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `total_goods` int NULL DEFAULT 0 COMMENT '商品总数',
  `total_order` int NULL DEFAULT 0 COMMENT '订单总数',
  `total_user` int NULL DEFAULT 0 COMMENT '用户总数',
  `total_sales` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '总销售额',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '统计时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '统计数据表1（基础概览）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of statistics1
-- ----------------------------

-- ----------------------------
-- Table structure for statistics2
-- ----------------------------
DROP TABLE IF EXISTS `statistics2`;
CREATE TABLE `statistics2`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `date` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '统计日期（日/周/月）',
  `order_count` int NULL DEFAULT 0 COMMENT '当日/周/月订单数',
  `sales_amount` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '当日/周/月销售额',
  `user_add` int NULL DEFAULT 0 COMMENT '当日/周/月新增用户数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_date`(`date` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '统计数据表2（趋势统计）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of statistics2
-- ----------------------------

-- ----------------------------
-- Table structure for statistics3
-- ----------------------------
DROP TABLE IF EXISTS `statistics3`;
CREATE TABLE `statistics3`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '统计类型（商品分类/用户等级/支付方式等）',
  `dimension` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '维度值（分类ID/等级名称等）',
  `value` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '统计值（销售额/订单数等）',
  `proportion` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '占比（%）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_type`(`type` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '统计数据表3（维度分类统计）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of statistics3
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `config_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置键（如site_name、upload_size）',
  `config_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '配置值',
  `config_desc` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '配置描述',
  `upload_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '上传文件存储路径',
  `upload_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '文件类型（如image、file）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) NULL DEFAULT 0 COMMENT '逻辑删除（0-未删，1-已删）',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_config_key`(`config_key` ASC) USING BTREE COMMENT '配置键唯一'
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'open_reg', '1', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (2, 'reg_method', 'username', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (3, 'password_min', '7', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (4, 'password_encrypt', ',0,1', '', '', '', '2026-05-12 14:03:20', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (5, 'upload_method', 'oss', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (6, 'upload_config', '{\"Bucket\":\"\",\"ACCESS_KEY\":\"\",\"SECRET_KEY\":\"\",\"http\":\"\"}', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (7, 'api_safe', '1', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (8, 'api_secret', '', '', '', '', '2026-05-12 14:03:20', '2026-05-12 14:14:42', 0);
INSERT INTO `sys_config` VALUES (9, 'close_order_minute', '30', '', '', '', '2026-05-13 15:11:23', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (10, 'auto_received_day', '7', '', '', '', '2026-05-13 15:11:23', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (11, 'after_sale_day', '7', '', '', '', '2026-05-13 15:11:23', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (12, 'alipay', '{\"app_id\":\"\"}', '', '', '', '2026-05-13 15:11:23', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (13, 'wxpay', '{}', '', '', '', '2026-05-13 15:11:23', '2026-05-13 15:11:54', 0);
INSERT INTO `sys_config` VALUES (14, 'ship', '123', '', '', '', '2026-05-13 15:21:26', '2026-05-13 15:21:26', 0);

-- ----------------------------
-- Table structure for sys_goods
-- ----------------------------
DROP TABLE IF EXISTS `sys_goods`;
CREATE TABLE `sys_goods`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '商品名称',
  `category_id` int NULL DEFAULT NULL COMMENT '分类ID',
  `price` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '商品价格',
  `stock` int NOT NULL DEFAULT 0 COMMENT '库存',
  `sales` int NOT NULL DEFAULT 0 COMMENT '销量',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态: 0=下架, 1=上架',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_goods
-- ----------------------------
INSERT INTO `sys_goods` VALUES (1, '商品1', 1, 99.99, 5, 50, 1, '2025-12-01 10:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (2, '商品2', 1, 199.99, 5, 30, 1, '2025-12-02 11:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (3, '商品3', 2, 299.99, 5, 20, 1, '2025-12-03 12:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (4, '商品4', 2, 399.99, 5, 10, 1, '2025-12-04 13:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (5, '审核商品1', 1, 129.99, 3, 0, 2, '2026-03-25 10:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (6, '审核商品2', 1, 89.99, 8, 0, 2, '2026-03-25 11:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (7, '审核商品3', 2, 199.99, 2, 0, 2, '2026-03-25 12:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (8, '审核商品4', 2, 149.99, 7, 0, 2, '2026-03-25 13:00:00', '2026-03-30 09:57:12');
INSERT INTO `sys_goods` VALUES (9, '审核商品5', 1, 179.99, 60, 0, 2, '2026-03-25 14:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (10, '审核商品6', 3, 219.99, 40, 0, 2, '2026-03-25 15:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (11, '审核商品7', 3, 259.99, 20, 0, 2, '2026-03-25 16:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (12, '审核商品8', 1, 299.99, 10, 0, 2, '2026-03-25 17:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (13, '审核商品9', 2, 129.99, 90, 0, 2, '2026-03-25 18:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (14, '审核商品10', 3, 159.99, 70, 0, 2, '2026-03-25 19:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (15, '审核商品11', 1, 189.99, 50, 0, 2, '2026-03-26 10:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (16, '审核商品12', 2, 219.99, 30, 0, 2, '2026-03-26 11:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (17, '审核商品13', 3, 249.99, 10, 0, 2, '2026-03-26 12:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (18, '审核商品14', 1, 279.99, 5, 0, 2, '2026-03-26 13:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (19, '审核商品15', 2, 309.99, 2, 0, 2, '2026-03-26 14:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (20, '热销商品1', 1, 99.99, 150, 80, 1, '2026-03-20 10:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (21, '热销商品2', 1, 129.99, 120, 60, 1, '2026-03-20 11:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (22, '热销商品3', 2, 159.99, 90, 40, 1, '2026-03-20 12:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (23, '热销商品4', 2, 189.99, 60, 20, 1, '2026-03-20 13:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (24, '热销商品5', 3, 219.99, 30, 10, 1, '2026-03-20 14:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (25, '热销商品6', 3, 249.99, 20, 5, 1, '2026-03-20 15:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (26, '热销商品7', 1, 279.99, 10, 2, 1, '2026-03-20 16:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (27, '热销商品8', 2, 309.99, 5, 1, 1, '2026-03-20 17:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (28, '热销商品9', 3, 339.99, 3, 0, 1, '2026-03-20 18:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (29, '热销商品10', 1, 369.99, 2, 0, 1, '2026-03-20 19:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (30, '下架商品1', 1, 99.99, 0, 0, 0, '2026-02-20 10:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (31, '下架商品2', 1, 129.99, 0, 0, 0, '2026-02-20 11:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (32, '下架商品3', 2, 159.99, 0, 0, 0, '2026-02-20 12:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (33, '下架商品4', 2, 189.99, 0, 0, 0, '2026-02-20 13:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (34, '下架商品5', 3, 219.99, 0, 0, 0, '2026-02-20 14:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (35, '下架商品6', 3, 249.99, 0, 0, 0, '2026-02-20 15:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (36, '下架商品7', 1, 279.99, 0, 0, 0, '2026-02-20 16:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (37, '下架商品8', 2, 309.99, 0, 0, 0, '2026-02-20 17:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (38, '下架商品9', 3, 339.99, 0, 0, 0, '2026-02-20 18:00:00', '2026-03-30 09:57:11');
INSERT INTO `sys_goods` VALUES (39, '下架商品10', 1, 369.99, 0, 0, 0, '2026-02-20 19:00:00', '2026-03-30 09:57:11');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `rule_id` int NOT NULL DEFAULT 0 COMMENT '父级菜单ID, 0表示顶级菜单',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜单名称',
  `desc` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单描述/标识',
  `frontpath` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '前端路由路径',
  `condition` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '条件',
  `menu` tinyint(1) NOT NULL DEFAULT 1 COMMENT '是否菜单: 0=否, 1=是',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图标',
  `method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'GET' COMMENT '请求方法',
  `order` int NOT NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_rule_id`(`rule_id` ASC) USING BTREE,
  INDEX `idx_order`(`order` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 180 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (5, 0, '后台面板', 'index', NULL, NULL, 1, 'help', 'GET', 1, 1, '2019-08-11 13:36:09', '2021-12-21 19:31:11');
INSERT INTO `sys_menu` VALUES (6, 0, '商品管理', 'shop_goods_list', NULL, NULL, 1, 'shopping-bag', 'GET', 2, 1, '2019-08-11 13:36:36', '2021-12-21 19:37:11');
INSERT INTO `sys_menu` VALUES (7, 0, '订单管理', 'order_order_list', NULL, NULL, 1, 'message-box', 'GET', 4, 1, '2019-08-11 13:36:40', '2021-12-21 19:37:18');
INSERT INTO `sys_menu` VALUES (8, 0, '管理员管理', 'user_user-list_list', NULL, NULL, 1, 'management', 'GET', 5, 1, '2019-08-11 13:36:43', '2021-12-21 19:37:25');
INSERT INTO `sys_menu` VALUES (9, 0, '系统设置', 'set_base', NULL, NULL, 1, 'setting', 'GET', 6, 1, '2019-08-11 13:36:50', '2021-12-21 19:10:15');
INSERT INTO `sys_menu` VALUES (10, 5, '主控台', 'index', '/', NULL, 1, 'home-filled', 'GET', 20, 1, '2019-08-11 13:37:02', '2021-12-21 20:21:23');
INSERT INTO `sys_menu` VALUES (11, 172, '图库管理', 'image', '/image/list', NULL, 1, 'picture-filled', 'GET', 20, 1, '2019-12-28 13:38:32', '2021-12-21 20:23:43');
INSERT INTO `sys_menu` VALUES (13, 6, '商品管理', 'shop_goods_list', '/goods/list', '', 1, 'shopping-cart-full', 'GET', 20, 1, '2019-12-28 13:42:13', '2021-12-21 20:21:42');
INSERT INTO `sys_menu` VALUES (14, 6, '分类管理', 'shop_category_list', '/category/list', '', 1, 'menu', 'GET', 20, 1, '2019-12-28 13:44:00', '2021-12-21 20:22:00');
INSERT INTO `sys_menu` VALUES (15, 6, '规格管理', 'shop_sku_list', '/skus/list', '', 1, 'aim', 'GET', 20, 1, '2019-12-28 13:44:32', '2021-12-21 20:22:11');
INSERT INTO `sys_menu` VALUES (17, 7, '评论管理', 'shop_comment_list', '/comment/list', '', 1, 'comment', 'GET', 20, 1, '2019-12-28 13:44:56', '2021-12-21 20:22:26');
INSERT INTO `sys_menu` VALUES (18, 7, '订单管理', 'order_order_list', '/order/list', '', 1, 'reading', 'GET', 1, 1, '2019-12-28 13:45:42', '2021-12-21 20:23:02');
INSERT INTO `sys_menu` VALUES (21, 173, '用户管理', 'user_user-list_list', '/user/list', '', 1, 'user-filled', 'GET', 20, 1, '2019-12-28 13:46:45', '2021-12-21 20:22:35');
INSERT INTO `sys_menu` VALUES (22, 173, '会员等级', 'user_user-level_list', '/level/list', '', 1, 'data-analysis', 'GET', 20, 1, '2019-12-28 13:46:59', '2021-12-21 20:22:44');
INSERT INTO `sys_menu` VALUES (23, 9, '基础设置', 'set_base', '/setting/base', '', 1, 'baseball', 'GET', 19, 1, '2019-12-28 13:47:15', '2021-12-21 20:23:12');
INSERT INTO `sys_menu` VALUES (24, 9, '物流设置', 'set_express', '/setting/ship', '', 1, 'bicycle', 'GET', 21, 1, '2019-12-28 13:47:27', '2021-12-21 20:20:53');
INSERT INTO `sys_menu` VALUES (25, 8, '管理员管理', 'set_manager', '/manager/list', '', 1, 'coordinate', 'GET', 20, 1, '2019-12-28 13:47:39', '2021-12-21 20:23:53');
INSERT INTO `sys_menu` VALUES (26, 9, '交易设置', 'set_payment', '/setting/buy', '', 1, 'credit-card', 'GET', 20, 1, '2019-12-28 13:47:57', '2021-12-21 20:23:22');
INSERT INTO `sys_menu` VALUES (27, 8, '权限管理', '', '/access/list', '', 1, 'connection', 'GET', 20, 1, '2020-01-03 21:05:50', '2021-12-21 20:24:04');
INSERT INTO `sys_menu` VALUES (33, 8, '角色管理', '', '/role/list', '', 1, 'histogram', 'GET', 20, 1, '2020-01-04 18:15:47', '2021-12-21 20:18:11');
INSERT INTO `sys_menu` VALUES (149, 172, '公告管理', 'set_notice', '/notice/list', '', 1, 'notification', 'GET', 50, 1, '2021-06-11 23:21:24', '2021-12-21 20:23:33');
INSERT INTO `sys_menu` VALUES (157, 6, '优惠券管理', 'shop_coupon_list', '/coupon/list', '', 1, 'postcard', 'GET', 50, 1, '2021-06-12 21:57:02', '2021-12-21 20:22:52');
INSERT INTO `sys_menu` VALUES (172, 0, '其他模块', '', '', '', 1, 'mostly-cloudy', 'GET', 8, 1, '2021-12-21 19:10:34', '2021-12-21 19:10:47');
INSERT INTO `sys_menu` VALUES (173, 0, '用户管理', '', '', '', 1, 'user', 'GET', 3, 1, '2021-12-21 19:38:21', '2021-12-21 19:38:21');
INSERT INTO `sys_menu` VALUES (177, 0, '分销模块', NULL, '', '', 1, 'shopping-cart', 'GET', 7, 1, '2022-06-18 00:12:10', '2022-06-18 00:12:10');
INSERT INTO `sys_menu` VALUES (178, 177, '分销员管理', NULL, '/distribution/index', '', 1, 'user-filled', 'GET', 50, 1, '2022-06-18 00:14:58', '2022-06-18 00:14:58');
INSERT INTO `sys_menu` VALUES (179, 177, '分销设置', NULL, '/distribution/setting', '', 1, 'set-up', 'GET', 50, 1, '2022-06-18 00:15:25', '2022-06-18 00:15:25');

-- ----------------------------
-- Table structure for sys_order
-- ----------------------------
DROP TABLE IF EXISTS `sys_order`;
CREATE TABLE `sys_order`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单号',
  `user_id` int NOT NULL COMMENT '用户ID',
  `total_amount` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '订单总金额',
  `pay_amount` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '支付金额',
  `status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '订单状态: 0=待支付, 1=已支付, 2=已发货, 3=已完成, 4=已取消',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_no`(`order_no` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_pay_time`(`pay_time` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  CONSTRAINT `fk_sys_order_user_id` FOREIGN KEY (`user_id`) REFERENCES `sys_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 235 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_order
-- ----------------------------
INSERT INTO `sys_order` VALUES (1, 'NO202301010001', 4, 199.99, 199.99, 1, '2023-01-01 10:00:00', '2023-01-01 10:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (2, 'NO202301020001', 5, 299.99, 299.99, 1, '2023-01-02 11:00:00', '2023-01-02 11:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (3, 'NO202301030001', 6, 99.99, 99.99, 1, '2023-01-03 12:00:00', '2023-01-03 12:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (4, 'NO202301040001', 7, 399.99, 399.99, 1, '2023-01-04 13:00:00', '2023-01-04 13:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (5, 'NO202301050001', 8, 149.99, 149.99, 1, '2023-01-05 14:00:00', '2023-01-05 14:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (6, 'NO202402010001', 9, 249.99, 249.99, 1, '2024-02-01 10:00:00', '2024-02-01 10:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (7, 'NO202402020001', 10, 199.99, 199.99, 1, '2024-02-02 11:00:00', '2024-02-02 11:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (8, 'NO202402030001', 11, 299.99, 299.99, 1, '2024-02-03 12:00:00', '2024-02-03 12:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (9, 'NO202503010001', 12, 99.99, 99.99, 1, '2025-03-01 10:00:00', '2025-03-01 10:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (10, 'NO202503020001', 13, 149.99, 149.99, 1, '2025-03-02 11:00:00', '2025-03-02 11:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (11, 'NO202503030001', 14, 199.99, 199.99, 1, '2025-03-03 12:00:00', '2025-03-03 12:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (12, 'NO202601010001', 15, 299.99, 299.99, 1, '2026-01-01 10:00:00', '2026-01-01 10:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (13, 'NO202601020001', 16, 399.99, 399.99, 1, '2026-01-02 11:00:00', '2026-01-02 11:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (14, 'NO202601030001', 17, 249.99, 249.99, 1, '2026-01-03 12:00:00', '2026-01-03 12:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (15, 'NO202601040001', 18, 199.99, 199.99, 1, '2026-01-04 13:00:00', '2026-01-04 13:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (16, 'NO202601050001', 19, 149.99, 149.99, 1, '2026-01-05 14:00:00', '2026-01-05 14:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (17, 'NO202601060001', 20, 99.99, 99.99, 1, '2026-01-06 15:00:00', '2026-01-06 15:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (18, 'NO202601070001', 21, 199.99, 199.99, 1, '2026-01-07 16:00:00', '2026-01-07 16:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (19, 'NO202603140001', 4, 299.99, 299.99, 1, '2026-03-14 10:00:00', '2026-03-14 10:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (20, 'NO202603150001', 5, 399.99, 399.99, 1, '2026-03-15 11:00:00', '2026-03-15 11:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (21, 'NO202603160001', 6, 249.99, 249.99, 1, '2026-03-16 12:00:00', '2026-03-16 12:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (22, 'NO202603170001', 7, 199.99, 199.99, 2, '2026-03-17 13:00:00', '2026-03-17 13:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (23, 'NO202603180001', 8, 149.99, 149.99, 2, '2026-03-18 14:00:00', '2026-03-18 14:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (24, 'NO202603190001', 9, 99.99, 99.99, 1, '2026-03-19 15:00:00', '2026-03-19 15:00:00', '2026-03-19 09:10:00');
INSERT INTO `sys_order` VALUES (25, 'NO202602200001', 4, 199.99, 199.99, 1, '2026-02-20 10:00:00', '2026-02-20 10:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (26, 'NO202602200002', 5, 299.99, 299.99, 1, '2026-02-20 11:00:00', '2026-02-20 11:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (27, 'NO202602200003', 6, 99.99, 99.99, 1, '2026-02-20 12:00:00', '2026-02-20 12:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (28, 'NO202602200004', 7, 399.99, 399.99, 1, '2026-02-20 13:00:00', '2026-02-20 13:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (29, 'NO202602200005', 8, 149.99, 149.99, 1, '2026-02-20 14:00:00', '2026-02-20 14:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (30, 'NO202602200006', 9, 249.99, 249.99, 1, '2026-02-20 15:00:00', '2026-02-20 15:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (31, 'NO202602210001', 10, 199.99, 199.99, 1, '2026-02-21 10:00:00', '2026-02-21 10:00:00', '2026-03-20 09:06:02');
INSERT INTO `sys_order` VALUES (32, 'NO202602220001', 11, 299.99, 299.99, 1, '2026-02-22 10:00:00', '2026-02-22 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (33, 'NO202602230001', 12, 99.99, 99.99, 1, '2026-02-23 10:00:00', '2026-02-23 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (34, 'NO202602240001', 13, 199.99, 199.99, 1, '2026-02-24 10:00:00', '2026-02-24 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (35, 'NO202602240002', 14, 299.99, 299.99, 1, '2026-02-24 11:00:00', '2026-02-24 11:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (36, 'NO202602250001', 15, 399.99, 399.99, 1, '2026-02-25 10:00:00', '2026-02-25 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (37, 'NO202602260001', 16, 249.99, 249.99, 1, '2026-02-26 10:00:00', '2026-02-26 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (38, 'NO202602260002', 17, 199.99, 199.99, 1, '2026-02-26 11:00:00', '2026-02-26 11:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (39, 'NO202602260003', 18, 149.99, 149.99, 1, '2026-02-26 12:00:00', '2026-02-26 12:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (40, 'NO202602270001', 19, 99.99, 99.99, 1, '2026-02-27 10:00:00', '2026-02-27 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (41, 'NO202602280001', 20, 199.99, 199.99, 1, '2026-02-28 10:00:00', '2026-02-28 10:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (42, 'NO202602280002', 21, 299.99, 299.99, 1, '2026-02-28 11:00:00', '2026-02-28 11:00:00', '2026-03-20 09:06:03');
INSERT INTO `sys_order` VALUES (43, 'NO202603010001', 5, 249.99, 249.99, 1, '2026-03-01 10:00:00', '2026-03-01 10:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (44, 'NO202603010002', 6, 199.99, 199.99, 1, '2026-03-01 11:00:00', '2026-03-01 11:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (45, 'NO202603010003', 7, 149.99, 149.99, 1, '2026-03-01 12:00:00', '2026-03-01 12:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (46, 'NO202603010004', 8, 99.99, 99.99, 1, '2026-03-01 13:00:00', '2026-03-01 13:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (47, 'NO202603010005', 9, 199.99, 199.99, 1, '2026-03-01 14:00:00', '2026-03-01 14:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (48, 'NO202603010006', 10, 299.99, 299.99, 1, '2026-03-01 15:00:00', '2026-03-01 15:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (49, 'NO202603020001', 11, 399.99, 399.99, 1, '2026-03-02 10:00:00', '2026-03-02 10:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (50, 'NO202603020002', 12, 249.99, 249.99, 1, '2026-03-02 11:00:00', '2026-03-02 11:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (51, 'NO202603030001', 13, 199.99, 199.99, 1, '2026-03-03 10:00:00', '2026-03-03 10:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (52, 'NO202603040001', 14, 149.99, 149.99, 1, '2026-03-04 10:00:00', '2026-03-04 10:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (53, 'NO202603040002', 15, 99.99, 99.99, 1, '2026-03-04 11:00:00', '2026-03-04 11:00:00', '2026-03-20 09:06:55');
INSERT INTO `sys_order` VALUES (54, 'NO202603050001', 16, 199.99, 199.99, 1, '2026-03-05 10:00:00', '2026-03-05 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (55, 'NO202603050002', 17, 299.99, 299.99, 1, '2026-03-05 11:00:00', '2026-03-05 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (56, 'NO202603060001', 18, 399.99, 399.99, 1, '2026-03-06 10:00:00', '2026-03-06 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (57, 'NO202603070001', 19, 249.99, 249.99, 1, '2026-03-07 10:00:00', '2026-03-07 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (58, 'NO202603080001', 20, 199.99, 199.99, 1, '2026-03-08 10:00:00', '2026-03-08 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (59, 'NO202603080002', 21, 149.99, 149.99, 1, '2026-03-08 11:00:00', '2026-03-08 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (60, 'NO202603090001', 4, 99.99, 99.99, 1, '2026-03-09 10:00:00', '2026-03-09 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (61, 'NO202603090002', 5, 199.99, 199.99, 1, '2026-03-09 11:00:00', '2026-03-09 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (62, 'NO202603100001', 6, 299.99, 299.99, 1, '2026-03-10 10:00:00', '2026-03-10 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (63, 'NO202603100002', 7, 399.99, 399.99, 1, '2026-03-10 11:00:00', '2026-03-10 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (64, 'NO202603100003', 8, 249.99, 249.99, 1, '2026-03-10 12:00:00', '2026-03-10 12:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (65, 'NO202603100004', 9, 199.99, 199.99, 1, '2026-03-10 13:00:00', '2026-03-10 13:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (66, 'NO202603100005', 10, 149.99, 149.99, 1, '2026-03-10 14:00:00', '2026-03-10 14:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (67, 'NO202603110001', 11, 99.99, 99.99, 1, '2026-03-11 10:00:00', '2026-03-11 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (68, 'NO202603110002', 12, 199.99, 199.99, 1, '2026-03-11 11:00:00', '2026-03-11 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (69, 'NO202603110003', 13, 299.99, 299.99, 1, '2026-03-11 12:00:00', '2026-03-11 12:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (70, 'NO202603120001', 14, 399.99, 399.99, 1, '2026-03-12 10:00:00', '2026-03-12 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (71, 'NO202603120002', 15, 249.99, 249.99, 1, '2026-03-12 11:00:00', '2026-03-12 11:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (72, 'NO202603130001', 16, 199.99, 199.99, 1, '2026-03-13 10:00:00', '2026-03-13 10:00:00', '2026-03-20 09:06:56');
INSERT INTO `sys_order` VALUES (79, 'NO202603190000', 10, 99.99, 99.99, 1, '2026-03-19 00:30:00', '2026-03-19 00:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (80, 'NO202603190100', 11, 199.99, 199.99, 1, '2026-03-19 01:15:00', '2026-03-19 01:15:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (81, 'NO202603190800', 12, 149.99, 149.99, 1, '2026-03-19 08:30:00', '2026-03-19 08:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (82, 'NO202603190900', 13, 299.99, 299.99, 1, '2026-03-19 09:45:00', '2026-03-19 09:45:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (83, 'NO202603190901', 14, 399.99, 399.99, 1, '2026-03-19 09:15:00', '2026-03-19 09:15:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (84, 'NO202603191000', 15, 249.99, 249.99, 1, '2026-03-19 10:20:00', '2026-03-19 10:20:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (85, 'NO202603191001', 16, 199.99, 199.99, 1, '2026-03-19 10:40:00', '2026-03-19 10:40:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (86, 'NO202603191002', 17, 149.99, 149.99, 1, '2026-03-19 10:50:00', '2026-03-19 10:50:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (87, 'NO202603191100', 18, 99.99, 99.99, 1, '2026-03-19 11:10:00', '2026-03-19 11:10:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (88, 'NO202603191101', 19, 199.99, 199.99, 1, '2026-03-19 11:25:00', '2026-03-19 11:25:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (89, 'NO202603191200', 20, 299.99, 299.99, 1, '2026-03-19 12:30:00', '2026-03-19 12:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (90, 'NO202603191300', 21, 399.99, 399.99, 1, '2026-03-19 13:15:00', '2026-03-19 13:15:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (91, 'NO202603191400', 4, 249.99, 249.99, 1, '2026-03-19 14:45:00', '2026-03-19 14:45:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (92, 'NO202603191401', 5, 199.99, 199.99, 1, '2026-03-19 14:20:00', '2026-03-19 14:20:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (93, 'NO202603191500', 6, 149.99, 149.99, 1, '2026-03-19 15:10:00', '2026-03-19 15:10:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (94, 'NO202603191501', 7, 99.99, 99.99, 1, '2026-03-19 15:30:00', '2026-03-19 15:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (95, 'NO202603191600', 8, 199.99, 199.99, 1, '2026-03-19 16:15:00', '2026-03-19 16:15:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (96, 'NO202603191700', 9, 299.99, 299.99, 1, '2026-03-19 17:40:00', '2026-03-19 17:40:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (97, 'NO202603191701', 10, 399.99, 399.99, 1, '2026-03-19 17:20:00', '2026-03-19 17:20:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (98, 'NO202603191800', 11, 249.99, 249.99, 1, '2026-03-19 18:10:00', '2026-03-19 18:10:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (99, 'NO202603191801', 12, 199.99, 199.99, 1, '2026-03-19 18:30:00', '2026-03-19 18:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (100, 'NO202603191900', 13, 149.99, 149.99, 1, '2026-03-19 19:15:00', '2026-03-19 19:15:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (101, 'NO202603191901', 14, 99.99, 99.99, 1, '2026-03-19 19:35:00', '2026-03-19 19:35:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (102, 'NO202603192000', 15, 199.99, 199.99, 1, '2026-03-19 20:20:00', '2026-03-19 20:20:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (103, 'NO202603192100', 16, 299.99, 299.99, 1, '2026-03-19 21:10:00', '2026-03-19 21:10:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (104, 'NO202603192200', 17, 399.99, 399.99, 1, '2026-03-19 22:30:00', '2026-03-19 22:30:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (105, 'NO202603192300', 18, 249.99, 249.99, 1, '2026-03-19 23:45:00', '2026-03-19 23:45:00', '2026-03-20 09:09:19');
INSERT INTO `sys_order` VALUES (162, 'NO202603300001', 4, 199.99, 199.99, 0, NULL, '2026-03-30 10:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (163, 'NO202603300002', 5, 299.99, 299.99, 0, NULL, '2026-03-30 11:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (164, 'NO202603300003', 6, 99.99, 99.99, 0, NULL, '2026-03-30 12:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (165, 'NO202603300004', 7, 399.99, 399.99, 0, NULL, '2026-03-30 13:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (166, 'NO202603300005', 8, 149.99, 149.99, 0, NULL, '2026-03-30 14:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (167, 'NO202603300006', 9, 249.99, 249.99, 0, NULL, '2026-03-30 15:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (168, 'NO202603300007', 10, 199.99, 199.99, 0, NULL, '2026-03-30 16:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (169, 'NO202603300008', 11, 299.99, 299.99, 0, NULL, '2026-03-30 17:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (170, 'NO202603300009', 12, 399.99, 399.99, 0, NULL, '2026-03-30 18:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (171, 'NO202603300010', 13, 249.99, 249.99, 0, NULL, '2026-03-30 19:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (172, 'NO202603290001', 14, 199.99, 199.99, 1, '2026-03-29 10:00:00', '2026-03-29 10:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (173, 'NO202603290002', 15, 299.99, 299.99, 1, '2026-03-29 11:00:00', '2026-03-29 11:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (174, 'NO202603290003', 16, 99.99, 99.99, 1, '2026-03-29 12:00:00', '2026-03-29 12:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (175, 'NO202603290004', 17, 399.99, 399.99, 1, '2026-03-29 13:00:00', '2026-03-29 13:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (176, 'NO202603290005', 18, 149.99, 149.99, 1, '2026-03-29 14:00:00', '2026-03-29 14:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (177, 'NO202603290006', 19, 249.99, 249.99, 1, '2026-03-29 15:00:00', '2026-03-29 15:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (178, 'NO202603290007', 20, 199.99, 199.99, 1, '2026-03-29 16:00:00', '2026-03-29 16:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (179, 'NO202603290008', 4, 299.99, 299.99, 1, '2026-03-29 17:00:00', '2026-03-29 17:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (180, 'NO202603290009', 5, 399.99, 399.99, 1, '2026-03-29 18:00:00', '2026-03-29 18:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (181, 'NO202603290010', 6, 249.99, 249.99, 1, '2026-03-29 19:00:00', '2026-03-29 19:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (182, 'NO202603280001', 7, 199.99, 199.99, 1, '2026-03-28 10:00:00', '2026-03-28 10:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (183, 'NO202603280002', 8, 299.99, 299.99, 1, '2026-03-28 11:00:00', '2026-03-28 11:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (184, 'NO202603280003', 9, 99.99, 99.99, 1, '2026-03-28 12:00:00', '2026-03-28 12:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (185, 'NO202603280004', 10, 399.99, 399.99, 1, '2026-03-28 13:00:00', '2026-03-28 13:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (186, 'NO202603280005', 11, 149.99, 149.99, 1, '2026-03-28 14:00:00', '2026-03-28 14:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (187, 'NO202603280006', 12, 249.99, 249.99, 1, '2026-03-28 15:00:00', '2026-03-28 15:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (188, 'NO202603270001', 13, 199.99, 199.99, 2, '2026-03-27 10:00:00', '2026-03-27 10:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (189, 'NO202603270002', 14, 299.99, 299.99, 2, '2026-03-27 11:00:00', '2026-03-27 11:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (190, 'NO202603270003', 15, 99.99, 99.99, 2, '2026-03-27 12:00:00', '2026-03-27 12:00:00', '2026-03-30 09:54:09');
INSERT INTO `sys_order` VALUES (191, 'NO202603260001', 16, 199.99, 199.99, 5, '2026-03-26 10:00:00', '2026-03-26 10:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (192, 'NO202603260002', 17, 299.99, 299.99, 5, '2026-03-26 11:00:00', '2026-03-26 11:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (193, 'NO202603260003', 18, 99.99, 99.99, 5, '2026-03-26 12:00:00', '2026-03-26 12:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (194, 'NO202603260004', 19, 399.99, 399.99, 5, '2026-03-26 13:00:00', '2026-03-26 13:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (195, 'NO202603260005', 20, 149.99, 149.99, 5, '2026-03-26 14:00:00', '2026-03-26 14:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (196, 'NO202603260006', 4, 249.99, 249.99, 5, '2026-03-26 15:00:00', '2026-03-26 15:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (197, 'NO202603260007', 5, 199.99, 199.99, 5, '2026-03-26 16:00:00', '2026-03-26 16:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (198, 'NO202603260008', 6, 299.99, 299.99, 5, '2026-03-26 17:00:00', '2026-03-26 17:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (199, 'NO202603260009', 7, 399.99, 399.99, 5, '2026-03-26 18:00:00', '2026-03-26 18:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (200, 'NO202603260010', 8, 249.99, 249.99, 5, '2026-03-26 19:00:00', '2026-03-26 19:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (201, 'NO202603250001', 9, 199.99, 199.99, 5, '2026-03-25 10:00:00', '2026-03-25 10:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (202, 'NO202603250002', 10, 299.99, 299.99, 5, '2026-03-25 11:00:00', '2026-03-25 11:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (203, 'NO202603250003', 11, 99.99, 99.99, 5, '2026-03-25 12:00:00', '2026-03-25 12:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (204, 'NO202603250004', 12, 399.99, 399.99, 5, '2026-03-25 13:00:00', '2026-03-25 13:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (205, 'NO202603250005', 13, 149.99, 149.99, 5, '2026-03-25 14:00:00', '2026-03-25 14:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (206, 'NO202603250006', 14, 249.99, 249.99, 5, '2026-03-25 15:00:00', '2026-03-25 15:00:00', '2026-03-30 09:54:10');
INSERT INTO `sys_order` VALUES (207, 'NO202603250007', 15, 199.99, 199.99, 5, '2026-03-25 16:00:00', '2026-03-25 16:00:00', '2026-03-30 09:54:10');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色名称',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (2, '超级管理员', '2019-08-11 13:35:00', '2019-08-11 13:35:00');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `role_id` int NOT NULL COMMENT '角色ID',
  `menu_id` int NOT NULL COMMENT '菜单ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_role_menu`(`role_id` ASC, `menu_id` ASC) USING BTREE,
  INDEX `idx_role_id`(`role_id` ASC) USING BTREE,
  INDEX `idx_menu_id`(`menu_id` ASC) USING BTREE,
  CONSTRAINT `fk_sys_role_menu_menu_id` FOREIGN KEY (`menu_id`) REFERENCES `sys_menu` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_sys_role_menu_role_id` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色菜单关联表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1, 2, 5, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (2, 2, 10, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (3, 2, 6, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (4, 2, 13, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (5, 2, 14, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (6, 2, 15, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (7, 2, 157, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (8, 2, 173, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (9, 2, 21, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (10, 2, 22, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (11, 2, 7, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (12, 2, 18, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (13, 2, 17, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (14, 2, 8, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (15, 2, 25, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (16, 2, 27, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (17, 2, 33, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (18, 2, 9, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (19, 2, 23, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (20, 2, 26, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (21, 2, 24, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (22, 2, 177, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (23, 2, 178, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (24, 2, 179, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (25, 2, 172, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (26, 2, 11, '2026-03-17 09:47:37');
INSERT INTO `sys_role_menu` VALUES (27, 2, 149, '2026-03-17 09:47:37');

-- ----------------------------
-- Table structure for sys_statistics
-- ----------------------------
DROP TABLE IF EXISTS `sys_statistics`;
CREATE TABLE `sys_statistics`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '统计ID',
  `stat_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '统计类型',
  `stat_date` date NOT NULL COMMENT '统计日期',
  `stat_value` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '统计值',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_type_date`(`stat_type` ASC, `stat_date` ASC) USING BTREE,
  INDEX `idx_stat_date`(`stat_date` ASC) USING BTREE,
  INDEX `idx_stat_type`(`stat_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '统计表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_statistics
-- ----------------------------
INSERT INTO `sys_statistics` VALUES (1, 'year_orders', '2026-12-31', 51.00, '2026-03-19 09:10:00', '2026-03-19 09:10:00');
INSERT INTO `sys_statistics` VALUES (2, 'year_sales', '2026-12-31', 3.74, '2026-03-19 09:10:00', '2026-03-19 09:10:00');
INSERT INTO `sys_statistics` VALUES (3, 'year_new_users', '2026-12-31', 19.00, '2026-03-19 09:10:00', '2026-03-19 09:10:00');
INSERT INTO `sys_statistics` VALUES (4, 'week_orders', '2026-03-19', 555.00, '2026-03-19 09:10:00', '2026-03-19 09:10:00');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '密码(加密后)',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像URL',
  `level_id` bigint NULL DEFAULT NULL COMMENT '用户等级ID',
  `super` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否超级管理员: 0=否, 1=是',
  `role_id` int NULL DEFAULT NULL COMMENT '角色ID',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` int NULL DEFAULT 0 COMMENT '逻辑删除：0-正常，1-已删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE,
  INDEX `idx_role_id`(`role_id` ASC) USING BTREE,
  CONSTRAINT `fk_sys_user_role_id` FOREIGN KEY (`role_id`) REFERENCES `sys_role` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户表' ROW_FORMAT = COMPACT;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (3, 'admin', '$2a$10$VGQSAejgo3EZXnWIgzZ4GODUNMa28Kqe1GIFHY5f41TKsKMq8fKOK', NULL, NULL, NULL, 'http://tangzhe123-com.oss-cn-shenzhen.aliyuncs.com/public/62af03d1b2aeb.jpg', NULL, 1, 2, 1, '2019-08-11 13:35:00', '2026-03-17 12:17:30', 0);
INSERT INTO `sys_user` VALUES (4, 'user1', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar1.jpg', NULL, 0, NULL, 1, '2023-01-15 10:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (5, 'user2', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar2.jpg', NULL, 0, NULL, 1, '2023-02-20 11:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (6, 'user3', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar3.jpg', NULL, 0, NULL, 1, '2023-03-10 12:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (7, 'user4', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar4.jpg', NULL, 0, NULL, 1, '2023-04-05 13:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (8, 'user5', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar5.jpg', NULL, 0, NULL, 1, '2023-05-12 14:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (9, 'user6', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar6.jpg', NULL, 0, NULL, 1, '2023-06-18 15:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (10, 'user7', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar7.jpg', NULL, 0, NULL, 1, '2023-07-22 16:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (11, 'user8', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar8.jpg', NULL, 0, NULL, 1, '2023-08-30 17:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (12, 'user9', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar9.jpg', NULL, 0, NULL, 1, '2023-09-05 18:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (13, 'user10', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar10.jpg', NULL, 0, NULL, 1, '2023-10-15 19:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (14, 'user11', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar11.jpg', NULL, 0, NULL, 1, '2023-11-20 20:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (15, 'user12', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar12.jpg', NULL, 0, NULL, 1, '2023-12-01 21:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (16, 'user13', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar13.jpg', NULL, 0, NULL, 1, '2023-12-10 22:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (17, 'user14', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar14.jpg', NULL, 0, NULL, 1, '2023-12-15 23:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (18, 'user15', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar15.jpg', NULL, 0, NULL, 1, '2023-12-20 00:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (19, 'user16', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar16.jpg', NULL, 0, NULL, 1, '2023-12-25 01:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (20, 'user17', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar17.jpg', NULL, 0, NULL, 1, '2023-12-28 02:00:00', '2026-03-19 09:09:59', 0);
INSERT INTO `sys_user` VALUES (21, 'user18', '$2a$10$xxx', NULL, NULL, NULL, 'http://example.com/avatar18.jpg', NULL, 0, NULL, 1, '2026-01-29 03:00:00', '2026-05-09 17:13:29', 0);
INSERT INTO `sys_user` VALUES (22, '虚心', 'sf', 'sfq', '', '', '', NULL, 0, NULL, 1, NULL, NULL, 0);
INSERT INTO `sys_user` VALUES (23, 'user19', '1234', '', '', '', '', NULL, 0, NULL, 1, NULL, NULL, 0);
INSERT INTO `sys_user` VALUES (24, 'test_user', '$2a$10$abc', '张三', '13800138001', NULL, NULL, NULL, 0, NULL, 1, '2026-05-09 17:42:19', NULL, 0);
INSERT INTO `sys_user` VALUES (25, 'test_user2', '$2a$10$def', '李四', '13800138002', NULL, NULL, NULL, 0, NULL, 1, '2026-05-09 17:42:19', '2026-05-09 17:42:19', 0);

-- ----------------------------
-- Table structure for tb_order
-- ----------------------------
DROP TABLE IF EXISTS `tb_order`;
CREATE TABLE `tb_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '订单编号',
  `user_id` bigint NOT NULL COMMENT '下单用户ID',
  `total_amount` decimal(10, 2) NOT NULL COMMENT '订单总金额',
  `pay_status` tinyint(1) NULL DEFAULT 0 COMMENT '支付状态 0-未支付 1-已支付',
  `ship_status` tinyint(1) NULL DEFAULT 0 COMMENT '发货状态 0-未发货 1-已发货 2-已签收',
  `refund_status` tinyint(1) NULL DEFAULT 0 COMMENT '退款状态 0-未退款 1-退款中 2-已退款 3-退款失败',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `is_deleted` tinyint(1) NULL DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_no`(`order_no` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_order
-- ----------------------------
INSERT INTO `tb_order` VALUES (1, 'ORD20260509001', 1, 99.00, 0, 0, 0, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);
INSERT INTO `tb_order` VALUES (2, 'ORD20260509002', 2, 199.50, 0, 0, 0, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);
INSERT INTO `tb_order` VALUES (3, 'ORD20260509003', 1, 299.00, 1, 0, 0, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);
INSERT INTO `tb_order` VALUES (4, 'ORD20260509004', 3, 59.90, 1, 0, 0, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);
INSERT INTO `tb_order` VALUES (5, 'ORD20260509005', 2, 150.00, 1, 1, 0, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);
INSERT INTO `tb_order` VALUES (6, 'ORD20260509006', 1, 89.00, 1, 1, 1, '2026-05-09 17:23:11', '2026-05-09 17:23:11', 0);

-- ----------------------------
-- Table structure for tb_order_item
-- ----------------------------
DROP TABLE IF EXISTS `tb_order_item`;
CREATE TABLE `tb_order_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `skus_id` bigint NULL DEFAULT NULL COMMENT 'SKU ID',
  `quantity` int NOT NULL COMMENT '数量',
  `price` decimal(10, 2) NOT NULL COMMENT '单价',
  `total_price` decimal(10, 2) NOT NULL COMMENT '总价',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '逻辑删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_order_item
-- ----------------------------

-- ----------------------------
-- Table structure for tb_order_ship
-- ----------------------------
DROP TABLE IF EXISTS `tb_order_ship`;
CREATE TABLE `tb_order_ship`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '物流ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `ship_company` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '快递公司',
  `ship_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '物流单号',
  `ship_time` datetime NULL DEFAULT NULL COMMENT '发货时间',
  `receive_time` datetime NULL DEFAULT NULL COMMENT '签收时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_id`(`order_id` ASC) USING BTREE,
  INDEX `idx_ship_no`(`ship_no` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单物流表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_order_ship
-- ----------------------------

-- ----------------------------
-- Table structure for user_bill
-- ----------------------------
DROP TABLE IF EXISTS `user_bill`;
CREATE TABLE `user_bill`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `agent_id` bigint NOT NULL COMMENT '代理商ID',
  `order_id` bigint NOT NULL COMMENT '关联订单ID',
  `commission` decimal(10, 2) NOT NULL COMMENT '分销佣金金额',
  `bill_type` tinyint NULL DEFAULT 1 COMMENT '账单类型(1:佣金收入 2:提现支出)',
  `level` tinyint(1) NULL DEFAULT 1 COMMENT '分销等级(1:一级 2:二级)',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态(1:未结算 2:已结算 3:已取消)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_agent_id`(`agent_id` ASC) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '分销订单账单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_bill
-- ----------------------------

-- ----------------------------
-- Table structure for user_level
-- ----------------------------
DROP TABLE IF EXISTS `user_level`;
CREATE TABLE `user_level`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户等级ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '等级名称',
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态：1-启用，0-禁用',
  `rules` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '关联规则ID集合（逗号分隔）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户等级表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_level
-- ----------------------------
INSERT INTO `user_level` VALUES (1, '12', 1, NULL, '2026-05-13 14:01:19', '2026-05-13 14:01:19');
INSERT INTO `user_level` VALUES (2, '23', 1, NULL, '2026-05-18 17:39:00', '2026-05-18 17:39:00');
INSERT INTO `user_level` VALUES (3, '212', 1, NULL, '2026-05-26 17:17:21', '2026-05-26 17:17:21');

SET FOREIGN_KEY_CHECKS = 1;
