SET FOREIGN_KEY_CHECKS = 0;
SET NAMES utf8mb4;
-- strategy_award DDL
CREATE TABLE `strategy_award` (`id` INT NOT NULL AUTO_INCREMENT Comment "自增ID",
`strategy_id` INT NOT NULL Comment "抽奖策略ID",
`award_id` INT NOT NULL Comment "抽奖奖品ID",
`award_title` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL Comment "抽奖奖品标题",
`award_subtitle` VARCHAR(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL Comment "抽奖奖品副标题",
`award_count` INT NOT NULL Comment "奖品库存总量",
`award_count_surplus` INT NOT NULL Comment "奖品库存剩余",
`award_rate` DECIMAL(6,4) NOT NULL Comment "奖品中奖概率",
`rule_models` VARCHAR(256) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL Comment "规则模型，rule配置规则记录",
`sort` INT NOT NULL Comment "排序",
`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP Comment "创建时间",
`update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) Comment "更新时间",
PRIMARY KEY (`id`)) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = Dynamic;
-- strategy_award DML
INSERT INTO `strategy_award` (`id`,`strategy_id`,`award_id`,`award_title`,`award_subtitle`,`award_count`,`award_count_surplus`,`award_rate`,`rule_models`,`sort`,`create_time`,`update_time`) VALUES (1,10001,101,'随机积分',NULL,80000,80000,80.0000,'rule_random',1,'2026-06-24 13:14:59','2026-06-24 13:31:17'),(2,10001,102,'5次使用',NULL,10000,10000,10.0000,NULL,2,'2026-06-24 13:15:56','2026-06-24 13:15:56'),(3,10001,103,'10次使用',NULL,5000,5000,5.0000,NULL,3,'2026-06-24 13:16:26','2026-06-24 13:16:26'),(4,10001,104,'20次使用',NULL,4000,4000,4.0000,NULL,4,'2026-06-24 13:16:51','2026-06-24 13:16:51'),(5,10001,105,'增加gpt-4对话模型',NULL,600,600,0.6000,NULL,5,'2026-06-24 13:18:43','2026-06-24 13:18:43'),(6,10001,106,'增加dall-e-2画图模型',NULL,200,200,0.2000,NULL,6,'2026-06-24 13:18:43','2026-06-24 13:18:43'),(7,10001,107,'增加dall-e-3画图模型','抽奖2次后解锁',199,199,0.1900,'rule_lock,rule_luck_award',7,'2026-06-24 13:18:43','2026-06-24 13:53:59'),(8,10001,108,'解锁全部模型',NULL,1,1,0.0001,NULL,8,'2026-06-24 13:19:19','2026-06-24 13:19:19');
SET FOREIGN_KEY_CHECKS = 1;
