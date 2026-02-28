/*
Navicat MySQL Data Transfer

Source Server         : A002nbase
Source Server Version : 80024
Source Host           : localhost:33306
Source Database       : nbase-tjy-test

Target Server Type    : MYSQL
Target Server Version : 80024
File Encoding         : 65001

Date: 2026-02-28 11:20:49
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for gen_table_relate
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_relate`;
CREATE TABLE `gen_table_relate` (
  `column_id` bigint DEFAULT NULL COMMENT '编号',
  `table_id` bigint DEFAULT NULL COMMENT '归属表编号',
  `relate_table_id` bigint DEFAULT NULL COMMENT '关联表编号',
  `relate_column_id` bigint DEFAULT NULL COMMENT '关联表的列id',
  `relate_type` tinyint DEFAULT NULL COMMENT '关联关系 1-一对一 2一对多'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='表关联关系';
