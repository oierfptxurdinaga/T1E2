-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3306
-- Tiempo de generación: 17-12-2026 a las 07:23:41
-- Versión del servidor: 5.7.24
-- Versión de PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bigarren_aukera`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `albaitaria`
--

CREATE TABLE `albaitaria` (
  `nan` varchar(9) COLLATE utf8mb4_spanish_ci NOT NULL,
  `klinika` varchar(100) COLLATE utf8mb4_spanish_ci NOT NULL,
  `lisentzia` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `animalia`
--

CREATE TABLE `animalia` (
  `animaliID` int(11) NOT NULL,
  `izena` varchar(50) COLLATE utf8mb4_spanish_ci NOT NULL,
  `jaiotze_data` date NOT NULL,
  `pisua` decimal(6,2) NOT NULL,
  `txertatuta` tinyint(1) NOT NULL,
  `adoptatuta` tinyint(1) NOT NULL,
  `zauri_mota` varchar(50) COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `bezeroa`
--

CREATE TABLE `bezeroa` (
  `nan` varchar(9) COLLATE utf8mb4_spanish_ci NOT NULL,
  `kontaktua` varchar(34) COLLATE utf8mb4_spanish_ci NOT NULL,
  `premium` char(1) COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `faktura`
--

CREATE TABLE `faktura` (
  `fakturaID` int(11) NOT NULL,
  `Data` date DEFAULT NULL,
  `bezeroNAN` varchar(9) COLLATE utf8mb4_spanish_ci NOT NULL,
  `produktuID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `katua`
--

CREATE TABLE `katua` (
  `animaliID` int(11) NOT NULL,
  `arraza` varchar(60) COLLATE utf8mb4_spanish_ci NOT NULL,
  `albaitariNAN` varchar(9) COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pertsona`
--

CREATE TABLE `pertsona` (
  `nan` varchar(9) COLLATE utf8mb4_spanish_ci NOT NULL,
  `izena` varchar(50) COLLATE utf8mb4_spanish_ci NOT NULL,
  `abizena` varchar(80) COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `produktuak`
--

CREATE TABLE `produktuak` (
  `produktuID` int(11) NOT NULL,
  `izena` varchar(100) COLLATE utf8mb4_spanish_ci NOT NULL,
  `prezioa` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `txakurra`
--

CREATE TABLE `txakurra` (
  `animaliID` int(11) NOT NULL,
  `arraza` varchar(60) COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `zauria`
--

CREATE TABLE `zauria` (
  `Zauri_mota` varchar(50) COLLATE utf8mb4_spanish_ci NOT NULL,
  `Zauri_Larritasun` enum('ARINA','ERTAINA','LARRIA') COLLATE utf8mb4_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `albaitaria`
--
ALTER TABLE `albaitaria`
  ADD PRIMARY KEY (`nan`);

--
-- Indices de la tabla `animalia`
--
ALTER TABLE `animalia`
  ADD PRIMARY KEY (`animaliID`),
  ADD KEY `zauri_mota` (`zauri_mota`);

--
-- Indices de la tabla `bezeroa`
--
ALTER TABLE `bezeroa`
  ADD PRIMARY KEY (`nan`);

--
-- Indices de la tabla `faktura`
--
ALTER TABLE `faktura`
  ADD PRIMARY KEY (`fakturaID`),
  ADD KEY `bezeroNAN` (`bezeroNAN`),
  ADD KEY `produktuID` (`produktuID`);

--
-- Indices de la tabla `katua`
--
ALTER TABLE `katua`
  ADD PRIMARY KEY (`animaliID`),
  ADD UNIQUE KEY `albaitariNAN` (`albaitariNAN`);

--
-- Indices de la tabla `pertsona`
--
ALTER TABLE `pertsona`
  ADD PRIMARY KEY (`nan`);

--
-- Indices de la tabla `produktuak`
--
ALTER TABLE `produktuak`
  ADD PRIMARY KEY (`produktuID`);

--
-- Indices de la tabla `txakurra`
--
ALTER TABLE `txakurra`
  ADD PRIMARY KEY (`animaliID`);

--
-- Indices de la tabla `zauria`
--
ALTER TABLE `zauria`
  ADD PRIMARY KEY (`Zauri_mota`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `albaitaria`
--
ALTER TABLE `albaitaria`
  ADD CONSTRAINT `albaitaria_ibfk_1` FOREIGN KEY (`nan`) REFERENCES `pertsona` (`nan`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `animalia`
--
ALTER TABLE `animalia`
  ADD CONSTRAINT `animalia_ibfk_1` FOREIGN KEY (`zauri_mota`) REFERENCES `zauria` (`Zauri_mota`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `bezeroa`
--
ALTER TABLE `bezeroa`
  ADD CONSTRAINT `bezeroa_ibfk_1` FOREIGN KEY (`nan`) REFERENCES `pertsona` (`nan`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `faktura`
--
ALTER TABLE `faktura`
  ADD CONSTRAINT `faktura_ibfk_1` FOREIGN KEY (`bezeroNAN`) REFERENCES `bezeroa` (`nan`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `faktura_ibfk_2` FOREIGN KEY (`produktuID`) REFERENCES `produktuak` (`produktuID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `katua`
--
ALTER TABLE `katua`
  ADD CONSTRAINT `katua_ibfk_1` FOREIGN KEY (`animaliID`) REFERENCES `animalia` (`animaliID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `katua_ibfk_2` FOREIGN KEY (`albaitariNAN`) REFERENCES `albaitaria` (`nan`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `txakurra`
--
ALTER TABLE `txakurra`
  ADD CONSTRAINT `txakurra_ibfk_1` FOREIGN KEY (`animaliID`) REFERENCES `animalia` (`animaliID`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
