-- MySQL dump 10.13  Distrib 8.0.18, for Linux (x86_64)
--
-- Host: localhost    Database: portfolio
-- ------------------------------------------------------
-- Server version	8.0.18-google

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `portfolio`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `portfolio` /*!40100 DEFAULT CHARACTER SET utf8 */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `portfolio`;

--
-- Table structure for table `email`
--

DROP TABLE IF EXISTS `email`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `email` (
                         `id` int(11) NOT NULL AUTO_INCREMENT,
                         `subject` varchar(100) DEFAULT NULL,
                         `header` varchar(100) DEFAULT NULL,
                         `preheader` varchar(100) DEFAULT NULL,
                         `button_text` varchar(100) DEFAULT NULL,
                         `button_link` varchar(100) DEFAULT NULL,
                         `title` varchar(200) DEFAULT NULL,
                         `subtitle` varchar(100) DEFAULT NULL,
                         `image_url` varchar(200) DEFAULT NULL,
                         `created_by` varchar(50) DEFAULT NULL,
                         `modified_by` varchar(50) DEFAULT NULL,
                         `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                         `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                         PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `email`
--

LOCK TABLES `email` WRITE;
/*!40000 ALTER TABLE `email` DISABLE KEYS */;
INSERT INTO `email` VALUES (1,'itsMicah: New Update!','We are doing the things','Lets see if this even works','Check it out!','https://itsmicah.io/post/1/view','New Update has arrived!','Woohoo!',NULL,NULL,NULL,NULL,'2021-06-21 17:42:33'),(2,'New Music / New Website!','My First Ever Vibraphone Live Loop Video','Vibraphone Live Loop from the Pandemic Days','Take a Listen!','https://itsmicah.io/post/2/view','Vibraphone Live Loop - 7.17.20','Here is a live loop I wrote during the 2020 quarantine. I never released it to the public.','https://storage.googleapis.com/micerbeats-website/1624635393644-Vibraphone%20Live%20Loop%20-%207.17.20',NULL,NULL,NULL,'2021-06-25 15:49:56');
/*!40000 ALTER TABLE `email` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `file`
--

DROP TABLE IF EXISTS `file`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `file` (
                        `id` int(11) NOT NULL AUTO_INCREMENT,
                        `name` varchar(50) DEFAULT NULL,
                        `title` varchar(50) DEFAULT NULL,
                        `type` varchar(50) DEFAULT NULL,
                        `description` varchar(250) DEFAULT NULL,
                        `path` varchar(500) DEFAULT NULL,
                        `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                        `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `file`
--

LOCK TABLES `file` WRITE;
/*!40000 ALTER TABLE `file` DISABLE KEYS */;
INSERT INTO `file` VALUES (2,'1624289252948-vibraphone-blues-1','vibraphone-blues-1','JPG','vibraphone-blues-1','https://storage.googleapis.com/micerbeats-website/1624289252948-vibraphone-blues-1','2021-06-21 15:27:34','2021-06-21 15:27:34'),(3,'1624289275667-vibraphone-reds-1','vibraphone-reds-1','JPG','vibraphone-reds-1','https://storage.googleapis.com/micerbeats-website/1624289275667-vibraphone-reds-1','2021-06-21 15:27:56','2021-06-21 15:27:56'),(4,'1624289304438-vibe-angle-1','vibe-angle-1','JPG','vibe-angle-1','https://storage.googleapis.com/micerbeats-website/1624289304438-vibe-angle-1','2021-06-21 15:28:25','2021-06-21 15:28:25'),(5,'1624294685625-website-vibe-micah-1','micah-vibes-thumbnail-1','png','micah-vibes-thumbnail-1','https://storage.googleapis.com/micerbeats-website/1624294685625-website-vibe-micah-1','2021-06-21 16:58:09','2021-06-21 16:58:09'),(6,'1624635393644-Vibraphone Live Loop - 7.17.20','Vibraphone Live Loop - 7.17.20','png','Vibraphone Live Loop - 7.17.20','https://storage.googleapis.com/micerbeats-website/1624635393644-Vibraphone Live Loop - 7.17.20','2021-06-25 15:36:39','2021-06-25 15:36:39'),(7,'1625582483865-vibe-rock-demo','vibe-rock-demo-track-1','jpg','vibe rock demo track with bass recording and jam session','https://storage.googleapis.com/micerbeats-website/1625582483865-vibe-rock-demo','2021-07-06 14:41:24','2021-07-06 14:41:24'),(8,'1625920778743-decent','Tama Starphonic Snare Drum','JPG','new starphonic snare drum','https://storage.googleapis.com/micerbeats-website/1625920778743-decent','2021-07-10 12:39:39','2021-07-10 12:39:39'),(9,'1626561535137-me','Snare Drum Reflection','JPG','','https://storage.googleapis.com/micerbeats-website/1626561535137-me','2021-07-17 22:38:55','2021-07-17 22:38:55'),(10,'1626561559419-drum','Tama Starphonic Snare Drum','JPG','','https://storage.googleapis.com/micerbeats-website/1626561559419-drum','2021-07-17 22:39:19','2021-07-17 22:39:19'),(11,'1626561585898-inspector','Tama Drum Inspector','JPG','','https://storage.googleapis.com/micerbeats-website/1626561585898-inspector','2021-07-17 22:39:46','2021-07-17 22:39:46'),(13,'1626713122766-test','Live Loop Practice 7-19-21','jpg','Live Loop Practice 7-19-21','https://storage.googleapis.com/micerbeats-website/1626713122766-test','2021-07-19 16:45:23','2021-07-19 16:45:23'),(14,'1629728563659-Screen Shot 2021-08-23 at 10.22.11','vibe rock preview','png','','https://storage.googleapis.com/micerbeats-website/1629728563659-Screen Shot 2021-08-23 at 10.22.11','2021-08-23 14:22:50','2021-08-23 14:22:50'),(15,'1629728755391-Screen Shot 2021-08-23 at 10.25.34','vibe rock preview - 2','png','','https://storage.googleapis.com/micerbeats-website/1629728755391-Screen Shot 2021-08-23 at 10.25.34','2021-08-23 14:25:56','2021-08-23 14:25:56'),(16,'1630509039822-Screen Shot 2021-09-01 at 11.10.28','arabesque','png','','https://storage.googleapis.com/micerbeats-website/1630509039822-Screen Shot 2021-09-01 at 11.10.28','2021-09-01 15:10:45','2021-09-01 15:10:45');
/*!40000 ALTER TABLE `file` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `flyway_schema_history`
--

DROP TABLE IF EXISTS `flyway_schema_history`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `flyway_schema_history` (
                                         `installed_rank` int(11) NOT NULL,
                                         `version` varchar(50) DEFAULT NULL,
                                         `description` varchar(200) NOT NULL,
                                         `type` varchar(20) NOT NULL,
                                         `script` varchar(1000) NOT NULL,
                                         `checksum` int(11) DEFAULT NULL,
                                         `installed_by` varchar(100) NOT NULL,
                                         `installed_on` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         `execution_time` int(11) NOT NULL,
                                         `success` tinyint(1) NOT NULL,
                                         PRIMARY KEY (`installed_rank`),
                                         KEY `flyway_schema_history_s_idx` (`success`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `flyway_schema_history`
--

LOCK TABLES `flyway_schema_history` WRITE;
/*!40000 ALTER TABLE `flyway_schema_history` DISABLE KEYS */;
INSERT INTO `flyway_schema_history` VALUES (1,'1','init','SQL','V1__init.sql',-1463193849,'website-sql','2021-06-20 15:39:19',681,1),(2,'2','data','SQL','V2__data.sql',-191746029,'website-sql','2021-06-20 15:39:19',7,1);
/*!40000 ALTER TABLE `flyway_schema_history` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `post`
--

DROP TABLE IF EXISTS `post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `post` (
                        `id` int(11) NOT NULL AUTO_INCREMENT,
                        `title` varchar(50) NOT NULL,
                        `body` varchar(1000) NOT NULL,
                        `subtitle` varchar(250) DEFAULT NULL,
                        `youtube_video_id` varchar(100) DEFAULT NULL,
                        `sound_cloud_url` varchar(500) DEFAULT NULL,
                        `preview` varchar(255) DEFAULT NULL,
                        `featured` bit(1) DEFAULT NULL,
                        `created_by` varchar(50) DEFAULT NULL,
                        `modified_by` varchar(50) DEFAULT NULL,
                        `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                        `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `post`
--

LOCK TABLES `post` WRITE;
/*!40000 ALTER TABLE `post` DISABLE KEYS */;
INSERT INTO `post` VALUES (1,'Welcome!','\nHello everyone!\n\nThank you for taking a moment to check out the new website.  It has been a work in progress over the last two years. In the coming months, I hope to share new content with all of you. \n\nPlanned Updates:\n- New music\n- Videos\n- Demo tracks\n- Practice logs. \n\nI am only one person trying to find new ways to express creativity. I expect it will be a learning experience, but I am excited to share it.\n\nIf you have any critiques, suggestions or general feedback, I would love to hear more about it. Check out my social networks below to learn how to contact me.','itsMicah.io has been revamped!','',NULL,'https://storage.googleapis.com/micerbeats-website/1624294685625-website-vibe-micah-1',0x00,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-06-21 17:06:13','2021-07-06 14:56:48'),(2,'New Music!','\nHello friends!\n\nThe video above is a live loop song I wrote and recorded last year during the 2020 quarantine period. Fun fact, it was actually my first ever live loop video I tried recording. Let me know what you think. As always, feedback is welcome.\n\nMicah','Finally sharing unreleased music!','7Pro71hJg_0',NULL,'https://storage.googleapis.com/micerbeats-website/1624635393644-Vibraphone%20Live%20Loop%20-%207.17.20',0x00,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-06-25 15:42:02','2021-07-06 14:57:06'),(3,'Vibe Rock Demo','\nYo, friends. \n\nI want to share a video of me recording/writing a bass part for a vibraphone rock song. The track is a demo I can use for my composition process. The untitled song is written for a vibraphone, bass guitar and drum set. In the video, I wanted to share my excitement for new music and the process along the way. In the coming months, I hope to share a complete vision for this piece. \n\nAlso, if anyone wants to play the bass guitar, hit me up cause I only pretend to play the bass. :D ','','Nr3gaXPX_8A',NULL,'https://storage.googleapis.com/micerbeats-website/1625582483865-vibe-rock-demo',0x00,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-07-06 14:46:05','2021-09-01 15:56:48'),(4,'Live Loop Practice!','\nHere is a new video of me practicing live looping. I tried out a few new sounds and techniques for myself. I typically spend my time notating music and analyzing the theory behind it. However, this time around, I decided to go with the flow. I wanted to flip my composition process on its head to see what happens. I am not disappointed. I had a blast!','Feat. the Bowed Vibes','FdEyZgXu96o',NULL,'https://storage.googleapis.com/micerbeats-website/1626713122766-test',0x00,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-07-19 16:37:14','2021-07-19 16:45:35'),(5,'Vibe Rock Preview','','Time to break the ice','eT1V-YvXP4w',NULL,'https://storage.googleapis.com/micerbeats-website/1629728755391-Screen%20Shot%202021-08-23%20at%2010.25.34',0x01,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-08-23 14:23:07','2021-09-01 15:57:05'),(6,'Arabesque','\nPractice take of the piece Arabesque by Claude Debussy.\n\nI might share a lot of custom content, but I actually practice more technical pieces to keep my chops up. I always wanted to play this song back in college, but I was always too busy to learn it. It isn\'t a perfect take, but I am thankful for the time to learn it.','Debussy Vibes','FHhy8HgeZAw',NULL,'https://storage.googleapis.com/micerbeats-website/1630509039822-Screen%20Shot%202021-09-01%20at%2011.10.28',0x00,'prescottmicah@gmail.com','prescottmicah@gmail.com','2021-09-01 15:11:03','2021-09-01 15:54:54');
/*!40000 ALTER TABLE `post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `post_tags`
--

DROP TABLE IF EXISTS `post_tags`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `post_tags` (
                             `id` int(11) NOT NULL AUTO_INCREMENT,
                             `post_id` int(11) NOT NULL,
                             `tag_id` int(11) NOT NULL,
                             `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                             `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `post_id` (`post_id`,`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `post_tags`
--

LOCK TABLES `post_tags` WRITE;
/*!40000 ALTER TABLE `post_tags` DISABLE KEYS */;
/*!40000 ALTER TABLE `post_tags` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `slide`
--

DROP TABLE IF EXISTS `slide`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `slide` (
                         `id` int(11) NOT NULL AUTO_INCREMENT,
                         `location` varchar(250) DEFAULT NULL,
                         `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                         `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                         PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `slide`
--

LOCK TABLES `slide` WRITE;
/*!40000 ALTER TABLE `slide` DISABLE KEYS */;
INSERT INTO `slide` VALUES (1,'https://storage.googleapis.com/micerbeats-website/1624289252948-vibraphone-blues-1',NULL,'2021-06-21 15:29:01'),(2,'https://storage.googleapis.com/micerbeats-website/1624289275667-vibraphone-reds-1',NULL,'2021-06-21 15:29:04'),(3,'https://storage.googleapis.com/micerbeats-website/1624289304438-vibe-angle-1',NULL,'2021-06-21 15:29:06');
/*!40000 ALTER TABLE `slide` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `slideshow`
--

DROP TABLE IF EXISTS `slideshow`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `slideshow` (
                             `id` int(11) NOT NULL AUTO_INCREMENT,
                             `name` varchar(50) DEFAULT NULL,
                             `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                             `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `slideshow`
--

LOCK TABLES `slideshow` WRITE;
/*!40000 ALTER TABLE `slideshow` DISABLE KEYS */;
INSERT INTO `slideshow` VALUES (1,'HOME_SLIDESHOW',NULL,'2021-06-21 15:29:16');
/*!40000 ALTER TABLE `slideshow` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `slideshow_slide`
--

DROP TABLE IF EXISTS `slideshow_slide`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `slideshow_slide` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `slide_id` int(11) NOT NULL,
                                   `slideshow_id` int(11) NOT NULL,
                                   `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                                   `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `slide_id` (`slide_id`,`slideshow_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `slideshow_slide`
--

LOCK TABLES `slideshow_slide` WRITE;
/*!40000 ALTER TABLE `slideshow_slide` DISABLE KEYS */;
INSERT INTO `slideshow_slide` VALUES (8,1,3,'2021-07-10 12:40:22','2021-07-10 12:40:22'),(9,1,2,'2021-07-10 12:40:22','2021-07-10 12:40:22'),(10,1,1,'2021-07-10 12:40:22','2021-07-10 12:40:22');
/*!40000 ALTER TABLE `slideshow_slide` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tag`
--

DROP TABLE IF EXISTS `tag`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tag` (
                       `id` int(11) NOT NULL AUTO_INCREMENT,
                       `name` varchar(50) NOT NULL,
                       `created_by` varchar(50) DEFAULT NULL,
                       `modified_by` varchar(50) DEFAULT NULL,
                       `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                       `modified_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                       PRIMARY KEY (`id`),
                       UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tag`
--

LOCK TABLES `tag` WRITE;
/*!40000 ALTER TABLE `tag` DISABLE KEYS */;
/*!40000 ALTER TABLE `tag` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
                        `id` int(11) NOT NULL AUTO_INCREMENT,
                        `email` varchar(50) NOT NULL,
                        `password` varchar(255) NOT NULL,
                        `name` varchar(50) NOT NULL,
                        `created` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                        `updated` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        PRIMARY KEY (`id`),
                        UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'prescottmicah@gmail.com','$2a$10$B17QvUrGre7tv0sxiHDyt.u.c9ivjORJHVVfozDDda7Hewrj5YDUK','Micah Prescott','2020-05-19 23:18:19','2020-05-19 23:18:19');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2021-09-03 23:59:29
