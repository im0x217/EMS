-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: employeemanamgementsystem
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employees` (
  `الاسم` varchar(20) NOT NULL,
  `تاريخ الميلاد` varchar(20) DEFAULT '',
  `الهاتف` varchar(10) DEFAULT '',
  `الراتب` float DEFAULT '0',
  `مكان العمل` varchar(20) DEFAULT NULL,
  `الوظيفة` varchar(20) DEFAULT NULL,
  `الشهادة الصحية` date DEFAULT NULL,
  PRIMARY KEY (`الاسم`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employees`
--

LOCK TABLES `employees` WRITE;
/*!40000 ALTER TABLE `employees` DISABLE KEYS */;
INSERT INTO `employees` VALUES ('77','22','22',22,'الفرع الرئيسي','مبيعات الصالة',NULL),('88','22','22',22,'الفرع الرئيسي','مبيعات الصالة',NULL),('99','22','22',22,'الفرع الرئيسي','مبيعات الصالة',NULL),('adel','200768','566',560,'الفرع الرئيسي','مبيعات الصالة','2025-02-14'),('baba','34243','4322',110,'الفرع الرئيسي','مبيعات الصالة','2025-01-07'),('ibrahim','2002-12-10','87432687',800,'الفرع الثاني','مبيعات الصالة','2025-02-28'),('kika','22','22',22,'الفرع الرئيسي','مبيعات الصالة','2025-02-25'),('koko','4444','432',44,'الفرع الرئيسي','مبيعات الصالة',NULL),('maha','432423','43324',440,'الفرع الرئيسي','مبيعات الصالة','2025-07-21'),('mm','3q34325','34234',22,'الفرع الرئيسي','مبيعات الصالة','2025-02-17'),('mohamed','2003-8-10','0910780032',1500,'الفرع الرئيسي','نظافة',NULL),('morad','21343','3242',2000,'الفرع الرئيسي','مبيعات الصالة','2025-02-13'),('muhand','2005','34543',11,'الفرع الرئيسي','مبيعات الصالة',NULL),('nana','121243','32312312',900,'الفرع الرئيسي','مبيعات الصالة',NULL),('احمد','2006-4-23','09122234',2000,'الفرع الثاني','مبيعات الجملة',NULL),('احمد محمد','2002-12-19','09143255',1000,'الفرع الرئيسي','مبيعات الصالة',NULL),('فرج','11','111',110,'الفرع الرئيسي','مبيعات الصالة','2025-02-03'),('محمد','2009-2-12','0916677700',750,'الفرع الثاني','نظافة',NULL),('مهند','2005-07-21','0916677700',500,'الفرع الرئيسي','مبيعات الصالة','2025-02-13');
/*!40000 ALTER TABLE `employees` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login_info`
--

DROP TABLE IF EXISTS `login_info`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login_info` (
  `username` varchar(20) DEFAULT NULL,
  `password` varchar(20) DEFAULT NULL,
  `access` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login_info`
--

LOCK TABLES `login_info` WRITE;
/*!40000 ALTER TABLE `login_info` DISABLE KEYS */;
INSERT INTO `login_info` VALUES ('zeko','12345',0),('admin','admin',0),('momo','12345',1);
/*!40000 ALTER TABLE `login_info` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `record`
--

DROP TABLE IF EXISTS `record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `record` (
  `الاسم` varchar(20) NOT NULL,
  `القيمة` int DEFAULT NULL,
  `النوع` enum('خصم','مكافئة') DEFAULT NULL,
  `التاريخ` varchar(20) DEFAULT NULL,
  `السبب` varchar(100) DEFAULT NULL,
  `المستخدم` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `record`
--

LOCK TABLES `record` WRITE;
/*!40000 ALTER TABLE `record` DISABLE KEYS */;
INSERT INTO `record` VALUES ('مهند',15,'خصم','2025-02-16','سحب',NULL),('مهند',20,'خصم','2025-02-16','سحب',NULL),('مهند',50,'خصم','2025-02-16','عمل اضافي',NULL),('مهند',10,'خصم','2025-02-16','سحب',NULL),('مهند',14,'خصم','2025-02-16','سحب',NULL),('مهند',20,'خصم','2025-02-16','سحب',NULL),('مهند',10,'خصم','2025-02-16','عمل اضافي',NULL),('مهند',10,'مكافئة','2025-02-16','عمل اضافي',NULL),('مهند',20,'مكافئة','2025-02-16','عمل اضافي',NULL),('مهند',15,'خصم','2025-02-17','سحب',NULL),('مهند',50,'خصم','2025-02-17','سحب',NULL),('',14,'خصم','2025-02-17','سحب',NULL),('مهند',1,'خصم','2025-02-17','سحب',NULL),('مهند',111,'خصم','2025-02-17','سحب','admin'),('مهند',500,'مكافئة','2025-02-17','عمل اضافي','admin'),('',1,'مكافئة','2025-02-17','عمل اضافي','admin'),('مهند',1,'مكافئة','2025-02-17','عمل اضافي','admin'),('مهند',30,'خصم','2025-02-17','سحب','admin'),('ibrahim',15,'خصم','2025-02-17','سحب','admin'),('ibrahim',10,'مكافئة','2025-02-17','عمل اضافي','admin'),('ibrahim',100,'خصم','2025-02-17','mm','admin'),('ibrahim',100,'خصم','2025-02-17','','admin'),('ibrahim',100,'مكافئة','2025-02-17','عمل اضافي','admin'),('احمد محمد',30,'خصم','2025-02-20','سحب','admin');
/*!40000 ALTER TABLE `record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `salaries`
--

DROP TABLE IF EXISTS `salaries`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `salaries` (
  `الاسم` varchar(20) NOT NULL,
  `القيمة` int DEFAULT NULL,
  `النوع` enum('خصم','مكافئة') DEFAULT NULL,
  `التاريخ` varchar(20) DEFAULT NULL,
  `السبب` varchar(100) DEFAULT NULL,
  `المستخدم` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `salaries`
--

LOCK TABLES `salaries` WRITE;
/*!40000 ALTER TABLE `salaries` DISABLE KEYS */;
INSERT INTO `salaries` VALUES ('ahmed',22,'خصم','2003-02-11','dfsdfdfsf',NULL),('ahmed',22,'خصم','2003-02-11','dfsdfdfsf',NULL),('ahmed',22,'خصم','2003-02-11','dfsdfdfsf',NULL),('ahmed',22,'خصم','2003-02-11','dfsdfdfsf',NULL),('ahmed',22,'خصم','2003-12-30','fdfffffff',NULL),('dfsf',33,'خصم','2025-02-08','سحب',NULL),('fdfdsfd',33,'خصم','2025-02-08','سحب',NULL),('fdfdsfd',22,'مكافئة','2025-02-08','عمل اضافي',NULL),('dfsf',3,'خصم','2025-02-08','سحب',NULL),('',23,'مكافئة','2025-02-08','عمل اضافي',NULL),('ahmed',21,'خصم','2025-02-08','سحب',NULL),('محمد',15,'خصم','2025-02-09','سحب',NULL),('محمد',15,'مكافئة','2025-02-09','سحب',NULL),('ahmed',11,'خصم','2025-02-09','سحب',NULL),('ahmed',12,'خصم','2025-02-09','fdfdf',NULL),('ahmed',30,'خصم','2025-02-10','سحب',NULL),('ahmed',10,'مكافئة','2025-02-10','عمل اضافي',NULL),('mohamed',10,'مكافئة','2025-02-10','قوادة',NULL),('ahmed',15,'خصم','2025-02-10','سحب',NULL),('مهند',10,'مكافئة','2025-02-16','عمل اضافي',NULL),('مهند',10,'مكافئة','2025-02-16','عمل اضافي',NULL),('مهند',20,'مكافئة','2025-02-16','عمل اضافي',NULL),('مهند',15,'خصم','2025-02-17','سحب',NULL),('مهند',50,'خصم','2025-02-17','سحب',NULL),('',14,'خصم','2025-02-17','سحب',NULL),('مهند',1,'خصم','2025-02-17','سحب',NULL),('مهند',111,'خصم','2025-02-17','سحب','admin'),('مهند',500,'مكافئة','2025-02-17','عمل اضافي','admin'),('',1,'مكافئة','2025-02-17','عمل اضافي','admin'),('مهند',1,'مكافئة','2025-02-17','عمل اضافي','admin'),('مهند',30,'خصم','2025-02-17','سحب','admin'),('ibrahim',15,'خصم','2025-02-17','سحب','admin'),('ibrahim',10,'مكافئة','2025-02-17','عمل اضافي','admin'),('ibrahim',100,'خصم','2025-02-17','mm','admin'),('ibrahim',100,'خصم','2025-02-17','','admin'),('ibrahim',100,'مكافئة','2025-02-17','عمل اضافي','admin');
/*!40000 ALTER TABLE `salaries` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-02-22 14:26:03
