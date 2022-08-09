-- MySQL dump 10.13  Distrib 8.0.28, for macos11 (x86_64)
--
-- Host: 127.0.0.1    Database: portfolio
-- ------------------------------------------------------
-- Server version	8.0.26

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `post`
--

DROP TABLE IF EXISTS `post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `post` (
  `id` int NOT NULL AUTO_INCREMENT,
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
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `post`
--

LOCK TABLES `post` WRITE;
/*!40000 ALTER TABLE `post` DISABLE KEYS */;
INSERT INTO `post` VALUES (1,'Welcome!','\nHello everyone!\n\nThank you for taking a moment to check out the new website.  It has been a work in progress over the last two years. In the coming months, I hope to share new content with all of you. \n\nPlanned Updates:\n- New music\n- Videos\n- Demo tracks\n- Practice logs. \n\nI am only one person trying to find new ways to express creativity. I expect it will be a learning experience, but I am excited to share it.\n\nIf you have any critiques, suggestions or general feedback, I would love to hear more about it. Check out my social networks below to learn how to contact me.','itsMicah.io has been revamped!','',NULL,'https://storage.googleapis.com/micerbeats-website/1624294685625-website-vibe-micah-1',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-06-21 17:06:13','2021-07-06 14:56:48'),(2,'New Music!','\nHello friends!\n\nThe video above is a live loop song I wrote and recorded last year during the 2020 quarantine period. Fun fact, it was actually my first ever live loop video I tried recording. Let me know what you think. As always, feedback is welcome.\n\nMicah','Finally sharing unreleased music!','7Pro71hJg_0',NULL,'https://storage.googleapis.com/micerbeats-website/1624635393644-Vibraphone%20Live%20Loop%20-%207.17.20',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-06-25 15:42:02','2021-07-06 14:57:06'),(3,'Vibe Rock Demo','\nYo, friends. \n\nI want to share a video of me recording/writing a bass part for a vibraphone rock song. The track is a demo I can use for my composition process. The untitled song is written for a vibraphone, bass guitar and drum set. In the video, I wanted to share my excitement for new music and the process along the way. In the coming months, I hope to share a complete vision for this piece. \n\nAlso, if anyone wants to play the bass guitar, hit me up cause I only pretend to play the bass. :D ','','Nr3gaXPX_8A',NULL,'https://storage.googleapis.com/micerbeats-website/1625582483865-vibe-rock-demo',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-07-06 14:46:05','2021-09-01 15:56:48'),(4,'Live Loop Practice!','\nHere is a new video of me practicing live looping. I tried out a few new sounds and techniques for myself. I typically spend my time notating music and analyzing the theory behind it. However, this time around, I decided to go with the flow. I wanted to flip my composition process on its head to see what happens. I am not disappointed. I had a blast!','Feat. the Bowed Vibes','FdEyZgXu96o',NULL,'https://storage.googleapis.com/micerbeats-website/1626713122766-test',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-07-19 16:37:14','2021-07-19 16:45:35'),(5,'Vibe Rock Preview','','Time to break the ice','eT1V-YvXP4w',NULL,'https://storage.googleapis.com/micerbeats-website/1629728755391-Screen%20Shot%202021-08-23%20at%2010.25.34',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-08-23 14:23:07','2021-12-20 13:25:39'),(6,'Arabesque','\nPractice take of the piece Arabesque by Claude Debussy.\n\nI might share a lot of custom content, but I actually practice more technical pieces to keep my chops up. I always wanted to play this song back in college, but I was always too busy to learn it. It isn\'t a perfect take, but I am thankful for the time to learn it.','Debussy Vibes','FHhy8HgeZAw',NULL,'https://storage.googleapis.com/micerbeats-website/1630509039822-Screen%20Shot%202021-09-01%20at%2011.10.28',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-09-01 15:11:03','2021-09-01 15:54:54'),(7,'30th Birthday Bash with Live Music!','Hello everyone!\n\nI am pumped to share plans to perform live for my 30th birthday. The show is called \"Live Vibes.\" It will take place both Saturday night and Sunday this coming weekend. I hope to record and potentially live stream pieces of the set. I look forward to sharing it with you.\n\nThe planned music for the evening is vibraphone, hip-hop, lo-fi live looping with jazz influences. Excited is an understatement. I have been preparing for this event for the last two months. Though, I have been wanting to do something like this for the last few years. It is relieving to see all the hard work through to the end.','Event: Live Vibes','',NULL,'https://storage.googleapis.com/micerbeats-website/1632402732885-live-vibes-poster',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-09-23 13:19:56','2021-09-23 13:19:56'),(8,'Intervals','\nHappy Holidays everyone!\n\nIt is an understatement to say I am pumped to share my vibraphone rock song, Intervals, with you all! It has been a long road. I wrote this song three years ago. However, it took me even longer to smooth out the edges, practice the parts and acquire the gear to record everything. I\'ve been dying to share it with you. The process to get to this point has pushed me and stretched me in ways I haven\'t experienced in a long time. I\'m actually pretty tired from my efforts, but I hope this pushes myself past my mental barriers. \n\nI have more content like this, but I still need to record the songs and finish writing a few parts. I hope I can share those compositions with you next year. \n\nPlease feel free to let me know what you think about the song. Feedback is welcome.\n\nPerformers:\nDrums: Reid Clark \nVibraphone and Bass: Micah Prescott\n\nCameras:\nFuji XT-4\nGoPro Max','Vibraphone Rock Song','xRNNn5iroL0',NULL,'https://storage.googleapis.com/micerbeats-website/1640006431831-Screen%20Shot%202021-12-20%20at%208.08.58%20AM',_binary '\0','prescottmicah@gmail.com','prescottmicah@gmail.com','2021-12-20 13:25:23','2022-02-27 21:29:51'),(9,'Breakbeat Vibes','Check out the new music video Breakbeat Vibes. New experimentation combining the vibraphone with hip-hop inspired electronics. I performed this piece on my thirtieth birthday last September in front of a live audience. I am pumped to share it with you.\n\nExtra special shoutout to my sister, Laura, for recording the music video! I couldn\'t have done it without her. Love you Laura!\n\nLet me know what you think and as always, feedback is welcome.\n\n~ Micah','Hip-hop Inspired Music Video','47pFEPNjNnY',NULL,'https://storage.googleapis.com/micerbeats-website/1645979309906-breakbeat-vibes-image-4',_binary '','prescottmicah@gmail.com','prescottmicah@gmail.com','2022-02-27 21:29:33','2022-03-01 02:59:57');
/*!40000 ALTER TABLE `post` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2022-03-06 10:42:13
