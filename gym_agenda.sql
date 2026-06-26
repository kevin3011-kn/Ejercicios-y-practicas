CREATE DATABASE gym_agenda;

use gym_agenda;

CREATE TABLE `rutinas` (
  `con_id` int(11) NOT NULL auto_increment COMMENT 'identificador del contacto',
  `con_nombre` varchar(30) NOT NULL COMMENT 'nombre del contacto',
  `con_edad` int(11) NOT NULL  COMMENT 'edad',
  `con_altura` varchar(15) NOT NULL COMMENT 'altura',
  `con_peso` varchar(15) NOT NULL COMMENT 'peso',
  `con_dias` int(11) NOT NULL  COMMENT 'dias que se desea ejercitar',
  `con_zona` varchar(150) NOT NULL COMMENT 'zona que se desea trabajar',
  PRIMARY KEY  (`con_id`)
) ENGINE=InnoDB;

INSERT INTO `contactos` VALUES (1,'Victor Alejandro','23','1,68','65','2','espalda'),
(2,'Juana Maria','35','1,76','75','5','abdominales');

