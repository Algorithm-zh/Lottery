SET FOREIGN_KEY_CHECKS = 0;
SET NAMES utf8mb4;
-- strategy DDL
CREATE TABLE `strategy` (`id` INT NOT NULL AUTO_INCREMENT Comment "自增ID",
`strategy_id` INT NOT NULL Comment "抽奖策略ID",
`strategy_desc` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL Comment "抽奖策略描述",
`rule_models` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL Comment "策略模型",
`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP Comment "创建时间",
`update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) Comment "更新时间",
PRIMARY KEY (`id`)) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;
-- strategy DML
INSERT INTO `strategy` (`id`,`strategy_id`,`strategy_desc`,`rule_models`,`create_time`,`update_time`) VALUES (1,10001,'抽奖策略A',NULL,'2026-06-24 13:13:59','2026-06-24 13:13:59');
SET FOREIGN_KEY_CHECKS = 1;
