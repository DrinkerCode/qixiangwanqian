/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80030
 Source Host           : localhost:3306
 Source Schema         : qixiangwanqian_db

 Target Server Type    : MySQL
 Target Server Version : 80030
 File Encoding         : 65001

 Date: 25/02/2024 18:22:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dewpoint_temperature
-- ----------------------------
DROP TABLE IF EXISTS `dewpoint_temperature`;
CREATE TABLE `dewpoint_temperature`  (
  `ldwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `dewpoint_temperature` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ldwdid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `dewpoint_temperature_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

create table Post(
  postid varchar(36) primary key ,
  title varchar(255) not null ,
  content varchar(255) not null ,
  uid varchar(36) not null ,
  adddate datetime ,
  updatedate datetime ,
  foreign key (uid) references User(uid)
);
CREATE TABLE Like (
  likeid VARCHAR(36) PRIMARY KEY,
  postid VARCHAR(36) NOT NULL,
  uid VARCHAR(36) NOT NULL,
  adddata DATETIME,
  updatedate DATETIME,
  FOREIGN KEY (postid) REFERENCES post(postid),
  FOREIGN KEY (uid) REFERENCES user(uid)
);
create table Comment(
    cid varchar(36) primary key ,
    content varchar(255) not null ,
    postid varchar(36) not null ,
    uid varchar(36) not null ,
    parentcommentid varchar(36),
    adddate datetime ,
    updatedate datetime ,
    foreign key (postid) references post(postid),
    foreign key (uid) references user(uid),
    foreign key (parentcommentid) references comment(cid)
);
create table CommentLike(
    clid varchar(36) primary key ,
    commentid varchar(36) not null ,
    uid varchar(36) not null ,
    adddate datetime,
    updatedate datetime,
    foreign key (commentid) references comment(cid),
    foreign key (uid) references user(uid)
);
-- ----------------------------
-- Table structure for liquid_precipitation_one_hour
-- ----------------------------
DROP TABLE IF EXISTS `liquid_precipitation_one_hour`;
CREATE TABLE `liquid_precipitation_one_hour`  (
  `ytcdxdcconehourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `liquid_precipitation_one_hour` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ytcdxdcconehourid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `liquid_precipitation_one_hour_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for liquid_precipitation_six_hour
-- ----------------------------
DROP TABLE IF EXISTS `liquid_precipitation_six_hour`;
CREATE TABLE `liquid_precipitation_six_hour`  (
  `ytcdxdccsixhourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `liquid_precipitation_six_hour` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ytcdxdccsixhourid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `liquid_precipitation_six_hour_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for observation_station
-- ----------------------------
DROP TABLE IF EXISTS `observation_station`;
CREATE TABLE `observation_station`  (
  `province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `station_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `lat` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `lon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `pressure_sensor_sea_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `observation_site_elevation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`district_station`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sea_level_pressure
-- ----------------------------
DROP TABLE IF EXISTS `sea_level_pressure`;
CREATE TABLE `sea_level_pressure`  (
  `hpmylid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `sea_level_pressure` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`hpmylid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `sea_level_pressure_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sky_condition_code
-- ----------------------------
DROP TABLE IF EXISTS `sky_condition_code`;
CREATE TABLE `sky_condition_code`  (
  `tktjzfgfwdmid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `sky_condition_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`tktjzfgfwdmid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  INDEX `sky_condition_code`(`sky_condition_code` ASC) USING BTREE,
  CONSTRAINT `sky_condition_code_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `sky_condition_code_ibfk_2` FOREIGN KEY (`sky_condition_code`) REFERENCES `sky_condition_code_detail` (`sky_condition_code`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sky_condition_code_detail
-- ----------------------------
DROP TABLE IF EXISTS `sky_condition_code_detail`;
CREATE TABLE `sky_condition_code_detail`  (
  `sky_condition_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `sky_condition_code_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`sky_condition_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for spatial_temperature
-- ----------------------------
DROP TABLE IF EXISTS `spatial_temperature`;
CREATE TABLE `spatial_temperature`  (
  `kjwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `spatial_temperature` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`kjwdid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `spatial_temperature_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for station_id_mapping
-- ----------------------------
DROP TABLE IF EXISTS `station_id_mapping`;
CREATE TABLE `station_id_mapping`  (
  `stationid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `WBAN` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `station_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `CTRY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ICAO` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `lat` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `lon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `elev` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `starttime` datetime NULL DEFAULT NULL,
  `endtime` datetime NULL DEFAULT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`stationid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `station_id_mapping_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for superuser
-- ----------------------------
DROP TABLE IF EXISTS `superuser`;
CREATE TABLE `superuser`  (
  `adminnstratorid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `uid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `weatherdataid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `kjwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ldwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `hpmylid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `fxid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `fsid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `tktjzfgfwdmid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `sky_condition_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ytcdxdcconehourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ytcdxdccsixhourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `stationid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`adminnstratorid`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE,
  INDEX `uid`(`uid` ASC) USING BTREE,
  INDEX `weatherdataid`(`weatherdataid` ASC) USING BTREE,
  INDEX `kjwdid`(`kjwdid` ASC) USING BTREE,
  INDEX `ldwdid`(`ldwdid` ASC) USING BTREE,
  INDEX `hpmylid`(`hpmylid` ASC) USING BTREE,
  INDEX `fxid`(`fxid` ASC) USING BTREE,
  INDEX `fsid`(`fsid` ASC) USING BTREE,
  INDEX `tktjzfgfwdmid`(`tktjzfgfwdmid` ASC) USING BTREE,
  INDEX `sky_condition_code`(`sky_condition_code` ASC) USING BTREE,
  INDEX `ytcdxdcconehourid`(`ytcdxdcconehourid` ASC) USING BTREE,
  INDEX `ytcdxdccsixhourid`(`ytcdxdccsixhourid` ASC) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  INDEX `stationid`(`stationid` ASC) USING BTREE,
  CONSTRAINT `superuser_ibfk_1` FOREIGN KEY (`uid`) REFERENCES `user` (`uid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_10` FOREIGN KEY (`ytcdxdcconehourid`) REFERENCES `liquid_precipitation_one_hour` (`ytcdxdcconehourid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_11` FOREIGN KEY (`ytcdxdccsixhourid`) REFERENCES `liquid_precipitation_six_hour` (`ytcdxdccsixhourid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_12` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_13` FOREIGN KEY (`stationid`) REFERENCES `station_id_mapping` (`stationid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_2` FOREIGN KEY (`weatherdataid`) REFERENCES `weatherdata` (`weatherdataid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_3` FOREIGN KEY (`kjwdid`) REFERENCES `spatial_temperature` (`kjwdid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_4` FOREIGN KEY (`ldwdid`) REFERENCES `dewpoint_temperature` (`ldwdid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_5` FOREIGN KEY (`hpmylid`) REFERENCES `sea_level_pressure` (`hpmylid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_6` FOREIGN KEY (`fxid`) REFERENCES `wind_direction` (`fxid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_7` FOREIGN KEY (`fsid`) REFERENCES `wind_speed` (`fsid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_8` FOREIGN KEY (`tktjzfgfwdmid`) REFERENCES `sky_condition_code` (`tktjzfgfwdmid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `superuser_ibfk_9` FOREIGN KEY (`sky_condition_code`) REFERENCES `sky_condition_code_detail` (`sky_condition_code`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `uid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `power` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `loginDate` datetime NULL DEFAULT NULL,
  `loginIp` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `loginGuid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `loginCount` int NULL DEFAULT NULL,
  PRIMARY KEY (`uid`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for weatherdata
-- ----------------------------
DROP TABLE IF EXISTS `weatherdata`;
CREATE TABLE `weatherdata`  (
  `weatherdataid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `kjwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ldwdid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `hpmylid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `fxid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `fsid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `tktjzfgfwdmid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `sky_condition_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ytcdxdcconehourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `ytcdxdccsixhourid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `stationid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`weatherdataid`) USING BTREE,
  INDEX `kjwdid`(`kjwdid` ASC) USING BTREE,
  INDEX `ldwdid`(`ldwdid` ASC) USING BTREE,
  INDEX `hpmylid`(`hpmylid` ASC) USING BTREE,
  INDEX `fxid`(`fxid` ASC) USING BTREE,
  INDEX `fsid`(`fsid` ASC) USING BTREE,
  INDEX `tktjzfgfwdmid`(`tktjzfgfwdmid` ASC) USING BTREE,
  INDEX `sky_condition_code`(`sky_condition_code` ASC) USING BTREE,
  INDEX `ytcdxdcconehourid`(`ytcdxdcconehourid` ASC) USING BTREE,
  INDEX `ytcdxdccsixhourid`(`ytcdxdccsixhourid` ASC) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  INDEX `stationid`(`stationid` ASC) USING BTREE,
  CONSTRAINT `weatherdata_ibfk_1` FOREIGN KEY (`kjwdid`) REFERENCES `spatial_temperature` (`kjwdid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_10` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_11` FOREIGN KEY (`stationid`) REFERENCES `station_id_mapping` (`stationid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_2` FOREIGN KEY (`ldwdid`) REFERENCES `dewpoint_temperature` (`ldwdid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_3` FOREIGN KEY (`hpmylid`) REFERENCES `sea_level_pressure` (`hpmylid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_4` FOREIGN KEY (`fxid`) REFERENCES `wind_direction` (`fxid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_5` FOREIGN KEY (`fsid`) REFERENCES `wind_speed` (`fsid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_6` FOREIGN KEY (`tktjzfgfwdmid`) REFERENCES `sky_condition_code` (`tktjzfgfwdmid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_7` FOREIGN KEY (`sky_condition_code`) REFERENCES `sky_condition_code_detail` (`sky_condition_code`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_8` FOREIGN KEY (`ytcdxdcconehourid`) REFERENCES `liquid_precipitation_one_hour` (`ytcdxdcconehourid`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `weatherdata_ibfk_9` FOREIGN KEY (`ytcdxdccsixhourid`) REFERENCES `liquid_precipitation_six_hour` (`ytcdxdccsixhourid`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wind_direction
-- ----------------------------
DROP TABLE IF EXISTS `wind_direction`;
CREATE TABLE `wind_direction`  (
  `fxid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `wind_direction` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`fxid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `wind_direction_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wind_speed
-- ----------------------------
DROP TABLE IF EXISTS `wind_speed`;
CREATE TABLE `wind_speed`  (
  `fsid` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `adddate` datetime NULL DEFAULT NULL,
  `updatedate` datetime NULL DEFAULT NULL,
  `observation_date` datetime NULL DEFAULT NULL,
  `observation_year` int NULL DEFAULT NULL,
  `observation_month` int NULL DEFAULT NULL,
  `observation_day` int NULL DEFAULT NULL,
  `observation_hour` int NULL DEFAULT NULL,
  `wind_speed` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `district_station` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`fsid`) USING BTREE,
  INDEX `district_station`(`district_station` ASC) USING BTREE,
  CONSTRAINT `wind_speed_ibfk_1` FOREIGN KEY (`district_station`) REFERENCES `observation_station` (`district_station`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
