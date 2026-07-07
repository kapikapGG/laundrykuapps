-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 07, 2026 at 10:13 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `laundry_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `tb_jasa`
--

CREATE TABLE `tb_jasa` (
  `id` int(11) NOT NULL,
  `nama_jasa` varchar(100) NOT NULL,
  `harga_per_kg` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_jasa`
--

INSERT INTO `tb_jasa` (`id`, `nama_jasa`, `harga_per_kg`) VALUES
(1, 'Cuci Kering + Setrika', 7000),
(2, 'Cuci Kering Saja', 5000),
(14, 'sepatu', 25000),
(15, 'Selimut', 15000);

-- --------------------------------------------------------

--
-- Table structure for table `tb_laundry`
--

CREATE TABLE `tb_laundry` (
  `id` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `jenis` varchar(50) NOT NULL,
  `berat` double NOT NULL,
  `harga` int(11) NOT NULL,
  `status` varchar(50) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_laundry`
--

INSERT INTO `tb_laundry` (`id`, `nama`, `no_hp`, `jenis`, `berat`, `harga`, `status`, `created_at`, `updated_at`) VALUES
(2, 'Budi Luhur', '081398765432', 'Cuci', 5, 25000, 'Dicuci', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(4, 'Ahmad Fauzi', '081922334455', 'Cuci + Setrika', 4, 28000, 'Sudah Diambil', '2026-07-06 01:21:03', '2026-07-06 05:37:36'),
(5, 'Rizky Perdana', '082155667788', 'Cuci', 1.5, 7500, 'Sudah Diambil', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(6, 'Amalia Putri', '089677889900', 'Cuci + Setrika', 2, 14000, 'Diproses', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(7, 'Dewi Lestari', '081288990011', 'Setrika', 6, 24000, 'Dicuci', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(8, 'Eko Prasetyo', '083811223344', 'Cuci', 10, 50000, 'Disetrika', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(9, 'Farhan Tariq', '085299887766', 'Cuci + Setrika', 3.5, 24500, 'Selesai', '2026-07-06 01:21:03', '2026-07-06 01:21:03'),
(11, 'ambatuwash', '08990764513', 'Setrika Saja', 10, 40000, 'Disetrika', '2026-07-06 03:35:21', '2026-07-07 06:27:41'),
(16, 'vebi', '08976464846', 'selimut besar', 2, 40000, 'Disetrika', '2026-07-06 11:43:26', '2026-07-07 00:15:42'),
(19, 'tupac', '0876454846', 'Setrika Saja', 10, 30000, 'Diproses', '2026-07-07 05:49:40', '2026-07-07 05:49:40'),
(21, 'kafi', '08990764513', 'Setrika Saja', 5.69, 22760, 'Dicuci', '2026-07-07 07:10:58', '2026-07-07 07:11:06'),
(23, 'kafiazfar', '07546484988', 'Selimut', 2, 30000, 'Selesai', '2026-07-07 07:44:00', '2026-07-07 07:44:00');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tb_jasa`
--
ALTER TABLE `tb_jasa`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tb_laundry`
--
ALTER TABLE `tb_laundry`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `tb_jasa`
--
ALTER TABLE `tb_jasa`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `tb_laundry`
--
ALTER TABLE `tb_laundry`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
