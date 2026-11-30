CREATE DATABASE  IF NOT EXISTS `gateau` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `gateau`;
-- MySQL dump 10.13  Distrib 8.0.36, for Linux (x86_64)
--
-- Host: 127.0.0.1    Database: gateau
-- ------------------------------------------------------
-- Server version	8.0.46-0ubuntu0.24.04.5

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
-- Table structure for table `coupons`
--

DROP TABLE IF EXISTS `coupons`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `coupons` (
  `numero` bigint(20) unsigned zerofill NOT NULL AUTO_INCREMENT,
  `don` bigint DEFAULT NULL,
  `lot` int DEFAULT NULL,
  `nom` varchar(75) DEFAULT NULL,
  `tel` varchar(45) DEFAULT NULL,
  `date` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`numero`),
  UNIQUE KEY `numero_UNIQUE` (`numero`)
) ENGINE=InnoDB AUTO_INCREMENT=6591 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `dons`
--

DROP TABLE IF EXISTS `dons`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dons` (
  `numero` bigint NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) DEFAULT NULL,
  `prenom` varchar(100) DEFAULT NULL,
  `adresse` varchar(200) DEFAULT NULL,
  `tel` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `montant` decimal(10,2) DEFAULT NULL,
  `tirage1` int DEFAULT '0',
  `nfictif1` varchar(100) DEFAULT NULL,
  `pfictif1` varchar(100) DEFAULT NULL,
  `tfictif1` varchar(20) DEFAULT NULL,
  `tirage2` int DEFAULT '0',
  `nfictif2` varchar(100) DEFAULT NULL,
  `pfictif2` varchar(100) DEFAULT NULL,
  `tfictif2` varchar(20) DEFAULT NULL,
  `tirage3` int DEFAULT '0',
  `nfictif3` varchar(100) DEFAULT NULL,
  `pfictif3` varchar(100) DEFAULT NULL,
  `tfictif3` varchar(20) DEFAULT NULL,
  `tirage4` int DEFAULT '0',
  `nfictif4` varchar(100) DEFAULT NULL,
  `pfictif4` varchar(100) DEFAULT NULL,
  `tfictif4` varchar(20) DEFAULT NULL,
  `tirage5` int DEFAULT '0',
  `nfictif5` varchar(100) DEFAULT NULL,
  `pfictif5` varchar(100) DEFAULT NULL,
  `tfictif5` varchar(20) DEFAULT NULL,
  `tirage6` int DEFAULT '0',
  `nfictif6` varchar(100) DEFAULT NULL,
  `pfictif6` varchar(100) DEFAULT NULL,
  `tfictif6` varchar(20) DEFAULT NULL,
  `don` tinyint(1) DEFAULT '0',
  `anonyme` tinyint(1) DEFAULT '0',
  `recu` tinyint(1) DEFAULT '0',
  `enterhour` datetime DEFAULT CURRENT_TIMESTAMP,
  `enteruser` int DEFAULT NULL,
  `verifiedhour` datetime DEFAULT NULL,
  `verifieduser` int DEFAULT '0',
  `coupon` tinyint DEFAULT '0',
  PRIMARY KEY (`numero`)
) ENGINE=InnoDB AUTO_INCREMENT=2043 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `numero` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `droit` int NOT NULL,
  `user` varchar(15) NOT NULL,
  `passwd` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`numero`)
) ENGINE=InnoDB AUTO_INCREMENT=702 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-30  8:52:24
