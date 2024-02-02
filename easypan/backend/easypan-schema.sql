CREATE TABLE IF NOT EXISTS `email_code` (
  `email` varchar(150) NOT NULL,
  `code` varchar(5) NOT NULL,
  `create_time` datetime DEFAULT NULL,
  `status` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`email`,`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `file_info` (
  `file_id` varchar(10) NOT NULL,
  `user_id` varchar(10) NOT NULL,
  `file_md5` varchar(32) DEFAULT NULL,
  `file_pid` varchar(10) DEFAULT NULL,
  `file_size` bigint(20) DEFAULT NULL,
  `file_name` varchar(200) DEFAULT NULL,
  `file_cover` varchar(100) DEFAULT NULL,
  `file_path` varchar(100) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `last_update_time` datetime DEFAULT NULL,
  `folder_type` tinyint(1) DEFAULT NULL,
  `file_category` tinyint(1) DEFAULT NULL,
  `file_type` tinyint(1) DEFAULT NULL,
  `status` tinyint(1) DEFAULT NULL,
  `recovery_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '2',
  PRIMARY KEY (`file_id`,`user_id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_md5` (`file_md5`) USING BTREE,
  KEY `idx_file_pid` (`file_pid`),
  KEY `idx_del_flag` (`del_flag`),
  KEY `idx_recovery_time` (`recovery_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `file_share` (
  `share_id` varchar(20) NOT NULL,
  `file_id` varchar(10) NOT NULL,
  `user_id` varchar(10) NOT NULL,
  `valid_type` tinyint(1) DEFAULT NULL,
  `expire_time` datetime DEFAULT NULL,
  `share_time` datetime DEFAULT NULL,
  `code` varchar(5) DEFAULT NULL,
  `show_count` int(11) DEFAULT '0',
  PRIMARY KEY (`share_id`),
  KEY `idx_file_id` (`file_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_share_time` (`share_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `user_info` (
  `user_id` varchar(10) NOT NULL,
  `nick_name` varchar(20) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `qq_open_id` varchar(35) DEFAULT NULL,
  `qq_avatar` varchar(150) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL,
  `join_time` datetime DEFAULT NULL,
  `last_login_time` datetime DEFAULT NULL,
  `status` tinyint(4) DEFAULT NULL,
  `use_space` bigint(20) DEFAULT '0',
  `total_space` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `key_email` (`email`),
  UNIQUE KEY `key_nick_name` (`nick_name`),
  UNIQUE KEY `key_qq_open_id` (`qq_open_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
