CREATE DATABASE  IF NOT EXISTS `oficinadb` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `oficinadb`;
-- MySQL dump 10.13  Distrib 8.0.19, for Win64 (x86_64)
--
-- Host: localhost    Database: oficinadb
-- ------------------------------------------------------
-- Server version	8.0.19-commercial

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
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `id_cliente` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) DEFAULT NULL,
  `documento` varchar(20) DEFAULT NULL,
  `telefone` varchar(15) DEFAULT NULL,
  `telefone2` varchar(15) DEFAULT NULL,
  `endereco` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `fabricantes`
--

DROP TABLE IF EXISTS `fabricantes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `fabricantes` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fabricantes`
--

LOCK TABLES `fabricantes` WRITE;
/*!40000 ALTER TABLE `fabricantes` DISABLE KEYS */;
INSERT INTO `fabricantes` VALUES (1,'Outro'),(2,'Audi'),(3,'BMW'),(4,'Cadillac'),(5,'Chery'),(6,'Chevrolet'),(7,'Citroën'),(8,'Fiat'),(9,'Ford'),(10,'Honda'),(11,'Hyundai'),(12,'Jeep'),(13,'Kia'),(14,'Lexus'),(15,'Mercedes-Benz'),(16,'Mitsubishi'),(17,'Nissan'),(18,'Peugeot'),(19,'Renault'),(20,'Toyota'),(21,'Volkswagen');
/*!40000 ALTER TABLE `fabricantes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `modelos`
--

DROP TABLE IF EXISTS `modelos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `modelos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `fabricante_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fabricante_id` (`fabricante_id`),
  CONSTRAINT `modelos_ibfk_1` FOREIGN KEY (`fabricante_id`) REFERENCES `fabricantes` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=747 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `modelos`
--

LOCK TABLES `modelos` WRITE;
/*!40000 ALTER TABLE `modelos` DISABLE KEYS */;
INSERT INTO `modelos` VALUES (1,'Outro',1),(2,'A1',2),(3,'A3',2),(4,'A4',2),(5,'A4 Allroad',2),(6,'A4 Avant',2),(7,'A5',2),(8,'A6',2),(9,'A6 Allroad',2),(10,'A6 Avant',2),(11,'A7',2),(12,'A7 Sportback',2),(13,'A8',2),(14,'A8 L',2),(15,'A8 L W12',2),(16,'e-tron',2),(17,'Q2',2),(18,'Q3',2),(19,'Q3 Sportback',2),(20,'Q4 e-tron',2),(21,'Q5',2),(22,'Q5 Sportback',2),(23,'Q7',2),(24,'Q7 Sportback',2),(25,'Q8',2),(26,'Q8 Sportback',2),(27,'R8',2),(28,'RS Q3',2),(29,'RS Q3 Sportback',2),(30,'RS Q4',2),(31,'RS Q8',2),(32,'RS3',2),(33,'RS4',2),(34,'RS5',2),(35,'RS5 Sportback',2),(36,'RS6',2),(37,'RS7',2),(38,'RS7 Sportback',2),(39,'S3',2),(40,'S4',2),(41,'S4 Avant',2),(42,'S5',2),(43,'S5 Cabriolet',2),(44,'S6',2),(45,'S6 Avant',2),(46,'S7',2),(47,'S7 Avant',2),(48,'S8',2),(49,'S8 L',2),(50,'TT',2),(51,'i3',3),(52,'i4',3),(53,'i5',3),(54,'i7',3),(55,'i8',3),(56,'iX',3),(57,'iX1',3),(58,'iX3',3),(59,'M135i',3),(60,'M2',3),(61,'M235i',3),(62,'M3',3),(63,'M4',3),(64,'M5',3),(65,'M550i',3),(66,'M6',3),(67,'M8',3),(68,'Série 1',3),(69,'Série 2',3),(70,'Série 2 Gran Coupé',3),(71,'Série 3',3),(72,'Série 3 Touring',3),(73,'Série 4 Cabrio',3),(74,'Série 4 Coupé',3),(75,'Série 4 Gran Coupé',3),(76,'Série 5',3),(77,'Série 5 Touring',3),(78,'Série 6 Gran Turismo',3),(79,'Série 7',3),(80,'Série 8 Cabrio',3),(81,'Série 8 Coupé',3),(82,'Série 8 Gran Coupé',3),(83,'X1',3),(84,'X1 M35i',3),(85,'X2',3),(86,'X2 M35i',3),(87,'X3',3),(88,'X3 M',3),(89,'X4',3),(90,'X4 M',3),(91,'X5',3),(92,'X5 M',3),(93,'X6',3),(94,'X6 M',3),(95,'X7',3),(96,'X7 M60i',3),(97,'XM',3),(98,'Z4',3),(99,'Escalade V',4),(100,'Escalade ESV',4),(101,'Escalade V Sport',4),(102,'CT4-V',4),(103,'CT5-V',4),(104,'CT6-V',4),(105,'LYRIQ Sport',4),(106,'XT5 Sport',4),(107,'XT6 Sport',4),(108,'XT4 Sport',4),(109,'ATS-V',4),(110,'V-Sport',4),(111,'CTS',4),(112,'CTS-V',4),(113,'Brougham V',4),(114,'DeVille V',4),(115,'Seville STS',4),(116,'Fleetwood Sport',4),(117,'Cimarron V',4),(118,'Escalade Hybrid',4),(119,'XLR-V',4),(120,'Vistiq V',4),(121,'Arrizo 3',5),(122,'Arrizo 3 Pro',5),(123,'Arrizo 5',5),(124,'Arrizo 5 Plus',5),(125,'Arrizo 6',5),(126,'Arrizo 6 Pro',5),(127,'Arrizo 7',5),(128,'Arrizo 8',5),(129,'Arrizo GX',5),(130,'Bonus',5),(131,'Cowin',5),(132,'Cowin X3',5),(133,'Cowin X5',5),(134,'Eastar',5),(135,'Eastar Cross',5),(136,'Exeed LX',5),(137,'Exeed LX Plus',5),(138,'Exeed TX',5),(139,'Exeed TXL',5),(140,'Exeed VX',5),(141,'Fulwin',5),(142,'Fulwin 2',5),(143,'J11',5),(144,'QQ',5),(145,'A3',5),(146,'A5',5),(147,'V5',5),(148,'V7',5),(149,'V8',5),(150,'V9',5),(151,'Tiggo',5),(152,'Tiggo 2',5),(153,'Tiggo 2 Pro',5),(154,'Tiggo 3',5),(155,'Tiggo 3X',5),(156,'Tiggo 5',5),(157,'Tiggo 5X',5),(158,'Tiggo 7',5),(159,'Tiggo 7 Pro',5),(160,'Tiggo 8',5),(161,'Tiggo 8 Pro',5),(162,'Agile',6),(163,'Astro',6),(164,'Avalanche',6),(165,'Aveo',6),(166,'Blazer',6),(167,'Caprice',6),(168,'Celta',6),(169,'Chevrolet S10',6),(170,'Chevrolet Tracker',6),(171,'Chevrolet Trailblazer',6),(172,'Cobalt',6),(173,'Colorado',6),(174,'Corvette',6),(175,'Cruze',6),(176,'El Camino',6),(177,'Equinox',6),(178,'HHR',6),(179,'Impala',6),(180,'Malibu',6),(181,'Montana',6),(182,'Onix',6),(183,'Prisma',6),(184,'S10',6),(185,'Silverado',6),(186,'Sonic',6),(187,'Spin',6),(188,'Suburban',6),(189,'Tahoe',6),(190,'Tracker',6),(191,'TrailBlazer',6),(192,'Trailblazer',6),(193,'Traverse',6),(194,'Uplander',6),(195,'Vega',6),(196,'Venture',6),(197,'Zafira',6),(198,'AMI',7),(199,'Berlingo',7),(200,'BX',7),(201,'C1',7),(202,'C15',7),(203,'C3',7),(204,'C3 Aircross',7),(205,'C3 Picasso',7),(206,'C3 Pluriel',7),(207,'C3 XTR',7),(208,'C4',7),(209,'C4 Aircross',7),(210,'C4 Cactus',7),(211,'C4 Picasso',7),(212,'C4 SpaceTourer',7),(213,'C5',7),(214,'C5 Aircross',7),(215,'C6',7),(216,'C6 X',7),(217,'C-Elysée',7),(218,'C-Zero',7),(219,'CX',7),(220,'CX Prestige',7),(221,'DS3',7),(222,'DS4',7),(223,'DS5',7),(224,'Dyane',7),(225,'GS',7),(226,'GSA',7),(227,'Grand C4 Picasso',7),(228,'Hypnos',7),(229,'Metropolis',7),(230,'Rosalie',7),(231,'Saxo',7),(232,'SM',7),(233,'Traction Avant',7),(234,'Visa',7),(235,'Xsara',7),(236,'124',8),(237,'125',8),(238,'128',8),(239,'131',8),(240,'132',8),(241,'147',8),(242,'500',8),(243,'500E',8),(244,'500L',8),(245,'500X',8),(246,'600',8),(247,'Argo',8),(248,'Barchetta',8),(249,'Bravo',8),(250,'Bravo HGT',8),(251,'Campagnola',8),(252,'Croma',8),(253,'Cronos',8),(254,'Coupe',8),(255,'Doblo',8),(256,'Ducato',8),(257,'Ducato Maxi',8),(258,'Fiorino',8),(259,'Fullback',8),(260,'Freemont',8),(261,'Idea',8),(262,'Idea Adventure',8),(263,'Lancia Delta',8),(264,'Lancia Ypsilon',8),(265,'Linea',8),(266,'Marea',8),(267,'Marengo',8),(268,'Mobi',8),(269,'Multipla',8),(270,'Palio',8),(271,'Palio Weekend',8),(272,'Panda',8),(273,'Panda 4x4',8),(274,'Punto',8),(275,'Punto Evo',8),(276,'Regata',8),(277,'Ritmo',8),(278,'Scudo',8),(279,'Sedici',8),(280,'Seicento',8),(281,'Siena',8),(282,'Stilo',8),(283,'Strada',8),(284,'Tempra',8),(285,'Tempra SW',8),(286,'Tipo',8),(287,'Toro',8),(288,'Uno',8),(289,'X1/9',8),(290,'X70',8),(291,'Anglia',9),(292,'Aspire',9),(293,'Bronco',9),(294,'Bronco II',9),(295,'Capri',9),(296,'Contour',9),(297,'Cortina',9),(298,'Ecosport',9),(299,'Escort',9),(300,'Expedition',9),(301,'Explorer',9),(302,'F-150',9),(303,'F-150 King Ranch',9),(304,'F-150 Lariat',9),(305,'F-150 Platinum',9),(306,'F-150 Raptor',9),(307,'F-150 XLT',9),(308,'F-250',9),(309,'F-350',9),(310,'Fairlane',9),(311,'Falcon',9),(312,'Fiesta',9),(313,'Focus',9),(314,'Focus RS',9),(315,'Focus ST',9),(316,'Focus Sedan',9),(317,'Fusion',9),(318,'Fusion Hybrid',9),(319,'Fusion Titanium',9),(320,'Galaxie',9),(321,'Granada',9),(322,'GT',9),(323,'Ka',9),(324,'Ka+',9),(325,'Lightning',9),(326,'LTD',9),(327,'Maverick',9),(328,'Mondeo',9),(329,'Mustang',9),(330,'Mustang Bullitt',9),(331,'Mustang Mach 1',9),(332,'Mustang Shelby GT500',9),(333,'Pinto',9),(334,'Probe',9),(335,'Ranchero',9),(336,'Ranger',9),(337,'Ranger Lariat',9),(338,'Ranger Raptor',9),(339,'Ranger Wildtrak',9),(340,'Ranger XLT',9),(341,'Sierra',9),(342,'Taunus',9),(343,'Taurus',9),(344,'Taurus Limited',9),(345,'Taurus SHO',9),(346,'Thunderbird',9),(347,'Accord',10),(348,'Avancier',10),(349,'Brio',10),(350,'Civic',10),(351,'CR-V',10),(352,'CR-Z',10),(353,'Element',10),(354,'Fit',10),(355,'HR-V',10),(356,'Insight',10),(357,'Integra',10),(358,'Jazz',10),(359,'Mobilio',10),(360,'NSX',10),(361,'Odyssey',10),(362,'Passport',10),(363,'Pilot',10),(364,'Prelude',10),(365,'Ridgeline',10),(366,'S2000',10),(367,'Street',10),(368,'Vezel',10),(369,'Accent',11),(370,'Azera',11),(371,'Bayon',11),(372,'Creta',11),(373,'Elantra',11),(374,'Equus',11),(375,'Genesis',11),(376,'Grandeur',11),(377,'H-1',11),(378,'HB20',11),(379,'i10',11),(380,'i20',11),(381,'i30',11),(382,'ix20',11),(383,'ix35',11),(384,'Kona',11),(385,'Lantra',11),(386,'Lavita',11),(387,'Matrix',11),(388,'Nexo',11),(389,'Palisade',11),(390,'Santa Fe',11),(391,'Sonata',11),(392,'Staria',11),(393,'Stellar',11),(394,'Terracan',11),(395,'Tiburon',11),(396,'Trajet',11),(397,'Tucson',11),(398,'Veloster',11),(399,'Venue',11),(400,'Cherokee',12),(401,'Commander',12),(402,'Compass',12),(403,'Gladiator',12),(404,'Grand Cherokee',12),(405,'Liberty',12),(406,'Patriot',12),(407,'Renegade',12),(408,'Wagoneer',12),(409,'Wrangler',12),(410,'Avella',13),(411,'Besta',13),(412,'Bongo',13),(413,'Cadenza',13),(414,'Carens',13),(415,'Carnival',13),(416,'Carstar',13),(417,'Cee\'d',13),(418,'Cerato',13),(419,'Clarus',13),(420,'Combi',13),(421,'Concord',13),(422,'Credos',13),(423,'Cresta',13),(424,'Ev6',13),(425,'Forte',13),(426,'Grand Carnival',13),(427,'H-1',13),(428,'H-100',13),(429,'Joice',13),(430,'K2700',13),(431,'K900',13),(432,'KX3',13),(433,'KX5',13),(434,'KX7',13),(435,'KX9',13),(436,'Magentis',13),(437,'Mohave',13),(438,'Niro',13),(439,'Optima',13),(440,'Picanto',13),(441,'Pride',13),(442,'Pregio',13),(443,'ProCeed',13),(444,'Retona',13),(445,'Rio',13),(446,'Sedona',13),(447,'Sephia',13),(448,'Seltos',13),(449,'Shuma',13),(450,'Sorento',13),(451,'Soul',13),(452,'Sportage',13),(453,'Stinger',13),(454,'Stonic',13),(455,'Telluride',13),(456,'Venga',13),(457,'XCeed',13),(458,'Zoom',13),(459,'CT',14),(460,'ES',14),(461,'GS',14),(462,'GX',14),(463,'HS',14),(464,'IS',14),(465,'LC',14),(466,'LM',14),(467,'LS',14),(468,'LX',14),(469,'NX',14),(470,'RC',14),(471,'RX',14),(472,'RZ',14),(473,'SC',14),(474,'TX',14),(475,'UX',14),(476,'190E',15),(477,'280SE',15),(478,'300SL',15),(479,'A-Class',15),(480,'AMG GT',15),(481,'B-Class',15),(482,'C-Class',15),(483,'CLA',15),(484,'CLE',15),(485,'CLS',15),(486,'E-Class',15),(487,'EQA',15),(488,'EQB',15),(489,'EQE',15),(490,'EQE SUV',15),(491,'EQS',15),(492,'EQS SUV',15),(493,'G-Class',15),(494,'GLA',15),(495,'GLB',15),(496,'GLC',15),(497,'GLE',15),(498,'GLS',15),(499,'Maybach GLS',15),(500,'Maybach S-Class',15),(501,'S-Class',15),(502,'SL',15),(503,'CLK',15),(504,'SLK',15),(505,'SEC',15),(506,'SEL',15),(507,'SLC',15),(508,'SLS AMG',15),(509,'Sprinter',15),(510,'T-Class',15),(511,'V-Class',15),(512,'3000GT',16),(513,'ASX',16),(514,'Attrage',16),(515,'Carisma',16),(516,'Challenger',16),(517,'Colt',16),(518,'Cordia',16),(519,'Debonair',16),(520,'Dignity',16),(521,'Dingo',16),(522,'Eclipse',16),(523,'Endeavor',16),(524,'Expo',16),(525,'FTO',16),(526,'Freeca',16),(527,'Galant',16),(528,'i-MiEV',16),(529,'Jeep J3',16),(530,'Lancer',16),(531,'Mighty Max',16),(532,'Mirage',16),(533,'Montero',16),(534,'Outlander',16),(535,'Pajero',16),(536,'Pistachio',16),(537,'Precis',16),(538,'Raider',16),(539,'RVR',16),(540,'Savrin',16),(541,'Sigma',16),(542,'Space Star',16),(543,'Starion',16),(544,'Tredia',16),(545,'Triton',16),(546,'Zinger',16),(547,'350Z',17),(548,'370Z',17),(549,'Altima',17),(550,'Altima Hybrid',17),(551,'Cube',17),(552,'Frontier',17),(553,'GT-R',17),(554,'Juke',17),(555,'Kicks',17),(556,'Leaf',17),(557,'Leaf e+ (Elétrico)',17),(558,'March',17),(559,'Maxima',17),(560,'Murano',17),(561,'Navara',17),(562,'Pathfinder',17),(563,'Pathfinder Hybrid',17),(564,'Pulsar',17),(565,'Qashqai',17),(566,'Rogue',17),(567,'Rogue Sport',17),(568,'Senta',17),(569,'Sentra',17),(570,'Skyline',17),(571,'Sunny',17),(572,'Titan',17),(573,'Titan XD',17),(574,'Versa',17),(575,'X-Trail',17),(576,'Xterra',17),(577,'2008',18),(578,'301',18),(579,'306',18),(580,'307',18),(581,'308',18),(582,'309',18),(583,'405',18),(584,'406',18),(585,'407',18),(586,'408',18),(587,'504',18),(588,'505',18),(589,'508',18),(590,'604',18),(591,'605',18),(592,'607',18),(593,'806',18),(594,'807',18),(595,'Bipper',18),(596,'Boxer',18),(597,'Citystar',18),(598,'Coupe',18),(599,'DJango',18),(600,'Elysée',18),(601,'Expert',18),(602,'Hoggar',18),(603,'iOn',18),(604,'Ludix',18),(605,'Metropolis',18),(606,'Metropolis 400',18),(607,'Partner',18),(608,'Pulsion',18),(609,'RCZ',18),(610,'Rifter',18),(611,'Satelis',18),(612,'Satelis 125',18),(613,'Satelis 500',18),(614,'Speedfight',18),(615,'Traveller',18),(616,'Tweet',18),(617,'Vibrance',18),(618,'Alaskan',19),(619,'Captur',19),(620,'Clio',19),(621,'Clio RS',19),(622,'Dokker',19),(623,'Duster',19),(624,'Espace',19),(625,'Express',19),(626,'Fluence',19),(627,'Kadjar',19),(628,'Kangoo',19),(629,'Koleos',19),(630,'Koleos II',19),(631,'Kwid',19),(632,'Laguna',19),(633,'Logan',19),(634,'Logan MCV',19),(635,'Master',19),(636,'Mégane',19),(637,'Mégane RS',19),(638,'Pulse',19),(639,'R.S. 01',19),(640,'Sandero',19),(641,'Sandero Stepway',19),(642,'Scenic',19),(643,'Talisman',19),(644,'Trafic',19),(645,'Twingo',19),(646,'Wind',19),(647,'Zoe',19),(648,'4Runner',20),(649,'Alphard',20),(650,'Avalon',20),(651,'Avensis',20),(652,'bZ4X',20),(653,'C-HR',20),(654,'Camry',20),(655,'Carina',20),(656,'Carina ED',20),(657,'Celica',20),(658,'Celica GT-Four',20),(659,'Century',20),(660,'Corona',20),(661,'Corolla Hatchback',20),(662,'Corolla Sedan',20),(663,'Corolla Verso',20),(664,'Crown',20),(665,'Crown Majesta',20),(666,'Echo',20),(667,'FJ Cruiser',20),(668,'Fortuner',20),(669,'GR Supra',20),(670,'HiAce',20),(671,'Highlander',20),(672,'Hilux',20),(673,'Land Cruiser',20),(674,'Land Cruiser 70 Series',20),(675,'Land Cruiser 200 Series',20),(676,'Land Cruiser 300 Series',20),(677,'Land Cruiser Prado',20),(678,'LiteAce',20),(679,'Mark II',20),(680,'Matrix',20),(681,'Mega Cruiser',20),(682,'Mirai',20),(683,'MR2',20),(684,'Paseo',20),(685,'Previa',20),(686,'Prius',20),(687,'Publica',20),(688,'Raize',20),(689,'RAV4',20),(690,'Scion tC',20),(691,'Scion xA',20),(692,'Scion xB',20),(693,'Sequoia',20),(694,'Sienna',20),(695,'Solara',20),(696,'Starlet',20),(697,'Supra',20),(698,'Tacoma',20),(699,'Tercel',20),(700,'TownAce',20),(701,'Tundra',20),(702,'Urban Cruiser',20),(703,'Venza',20),(704,'Vios',20),(705,'Wish',20),(706,'Yaris',20),(707,'Yaris Cross',20),(708,'Z4',20),(709,'Amarok',21),(710,'Atlas',21),(711,'Beetle',21),(712,'Caddy',21),(713,'California',21),(714,'Corrado',21),(715,'Crafter',21),(716,'Derby',21),(717,'Eos',21),(718,'Fusca',21),(719,'Gol',21),(720,'ID. Buzz',21),(721,'ID.3',21),(722,'ID.4',21),(723,'Jetta',21),(724,'Karmann Ghia',21),(725,'Lambretta',21),(726,'Logus',21),(727,'Lupo',21),(728,'Nivus',21),(729,'Parati',21),(730,'Passat',21),(731,'Phaeton',21),(732,'Pointer',21),(733,'Polo',21),(734,'Quantum',21),(735,'Santana',21),(736,'Saveiro',21),(737,'Scirocco',21),(738,'T-Cross',21),(739,'Taos',21),(740,'Tera',21),(741,'Touareg',21),(742,'Transporter',21),(743,'Up!',21),(744,'Vento',21),(745,'Virtus',21),(746,'Voyage',21);
/*!40000 ALTER TABLE `modelos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ordem_servico`
--

DROP TABLE IF EXISTS `ordem_servico`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ordem_servico` (
  `id_servico` int NOT NULL AUTO_INCREMENT,
  `data_abertura` date DEFAULT NULL,
  `data_conclusao` date DEFAULT NULL,
  `tipo_servico` varchar(100) DEFAULT NULL,
  `pecasUtilizadas` text,
  `valor_total` double DEFAULT NULL,
  `observacoes` text,
  `cliente_id` int DEFAULT NULL,
  `veiculo_id` int DEFAULT NULL,
  PRIMARY KEY (`id_servico`),
  KEY `cliente_id` (`cliente_id`),
  KEY `veiculo_id` (`veiculo_id`),
  CONSTRAINT `ordem_servico_ibfk_1` FOREIGN KEY (`cliente_id`) REFERENCES `cliente` (`id_cliente`),
  CONSTRAINT `ordem_servico_ibfk_2` FOREIGN KEY (`veiculo_id`) REFERENCES `veiculo` (`id_veiculo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ordem_servico`
--

LOCK TABLES `ordem_servico` WRITE;
/*!40000 ALTER TABLE `ordem_servico` DISABLE KEYS */;
/*!40000 ALTER TABLE `ordem_servico` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,'root','root','2025-06-15 22:03:59','2025-06-15 22:03:59');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `veiculo`
--

DROP TABLE IF EXISTS `veiculo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `veiculo` (
  `id_veiculo` int NOT NULL AUTO_INCREMENT,
  `placa` varchar(10) DEFAULT NULL,
  `fabricante` varchar(50) DEFAULT NULL,
  `modelo` varchar(50) DEFAULT NULL,
  `anoModelo` int DEFAULT NULL,
  `cor` varchar(50) DEFAULT NULL,
  `tipoCombustivel` varchar(20) DEFAULT NULL,
  `quilometragem` varchar(20) DEFAULT NULL,
  `cliente_id` int DEFAULT NULL,
  PRIMARY KEY (`id_veiculo`),
  KEY `cliente_id` (`cliente_id`),
  CONSTRAINT `veiculo_ibfk_1` FOREIGN KEY (`cliente_id`) REFERENCES `cliente` (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `veiculo`
--

LOCK TABLES `veiculo` WRITE;
/*!40000 ALTER TABLE `veiculo` DISABLE KEYS */;
/*!40000 ALTER TABLE `veiculo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `vw_tabela_de_servicos`
--

DROP TABLE IF EXISTS `vw_tabela_de_servicos`;
/*!50001 DROP VIEW IF EXISTS `vw_tabela_de_servicos`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vw_tabela_de_servicos` AS SELECT 
 1 AS `id_servico`,
 1 AS `cliente_nome`,
 1 AS `veiculo_placa`,
 1 AS `veiculo_modelo`,
 1 AS `veiculo_tipo_combustivel`,
 1 AS `veiculo_km`,
 1 AS `tipo_servico`,
 1 AS `data_abertura`,
 1 AS `data_conclusao`,
 1 AS `pecas_utilizadas`,
 1 AS `observacoes`,
 1 AS `valor_total`*/;
SET character_set_client = @saved_cs_client;

--
-- Final view structure for view `vw_tabela_de_servicos`
--

/*!50001 DROP VIEW IF EXISTS `vw_tabela_de_servicos`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `vw_tabela_de_servicos` AS select `os`.`id_servico` AS `id_servico`,`cli`.`nome` AS `cliente_nome`,`vei`.`placa` AS `veiculo_placa`,`vei`.`modelo` AS `veiculo_modelo`,`vei`.`tipoCombustivel` AS `veiculo_tipo_combustivel`,`vei`.`quilometragem` AS `veiculo_km`,`os`.`tipo_servico` AS `tipo_servico`,`os`.`data_abertura` AS `data_abertura`,`os`.`data_conclusao` AS `data_conclusao`,`os`.`pecasUtilizadas` AS `pecas_utilizadas`,`os`.`observacoes` AS `observacoes`,`os`.`valor_total` AS `valor_total` from ((`ordem_servico` `os` join `cliente` `cli` on((`os`.`cliente_id` = `cli`.`id_cliente`))) join `veiculo` `vei` on((`os`.`veiculo_id` = `vei`.`id_veiculo`))) */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-25  0:33:16
