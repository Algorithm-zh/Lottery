SET FOREIGN_KEY_CHECKS = 0;
SET NAMES utf8mb4;
-- strategy_rule DDL
CREATE TABLE `strategy_rule` (`id` BIGINT NOT NULL AUTO_INCREMENT Comment "id",
`strategy_id` INT NOT NULL Comment "抽奖策略ID",
`award_id` INT NULL Comment "抽奖奖品ID",
`rule_type` INT NOT NULL DEFAULT 0 Comment "抽奖规则类型[1-策略规则、2-奖品规则]",
`rule_model` VARCHAR(16) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL Comment "抽奖规则类型[rule_lock]",
`rule_value` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL Comment "抽奖规则比值",
`rule_desc` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL Comment "抽奖规则描述",
`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP Comment "创建时间",
`update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) Comment "修改时间",
PRIMARY KEY (`id`)) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;
-- strategy_rule DML
INSERT INTO `strategy_rule` (`id`,`strategy_id`,`award_id`,`rule_type`,`rule_model`,`rule_value`,`rule_desc`,`create_time`,`update_time`) VALUES (1,10001,101,2,'rule_random','1,1000','随机积分策略','2026-06-24 13:29:29','2026-06-24 13:29:29'),(2,10001,107,2,'rule_lock','1','抽奖1次后解锁','2026-06-24 13:34:41','2026-06-24 13:37:13'),(3,10001,108,2,'rule_lock','2','抽奖2次后解锁','2026-06-24 13:37:13','2026-06-24 13:38:35'),(4,10001,109,2,'rule_lock','6','抽奖6次后解锁','2026-06-24 13:35:28','2026-06-24 13:38:37'),(6,10001,107,2,'rule_luck_award','1,1000','随机积分兜底','2026-06-24 13:53:17','2026-06-24 13:53:17'),(7,10001,NULL,1,'rule_weight','6000:102,103,104,105,106,107,108,109','随机积分兜底','2026-06-24 13:56:17','2026-06-24 13:56:17'),(8,10001,NULL,1,'rule_backlist','1','黑名单用户，1积分兜底','2026-06-24 13:57:59','2026-06-24 13:57:59');
SET FOREIGN_KEY_CHECKS = 1;
