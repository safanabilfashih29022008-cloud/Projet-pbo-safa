-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 21, 2026 at 04:44 AM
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
-- Database: `pelunasan`
--

-- --------------------------------------------------------

--
-- Stand-in structure for view `data_pelunasan`
-- (See below for the actual view)
--
CREATE TABLE `data_pelunasan` (
`id_transaksi` int(11)
,`nama_pelanggan` varchar(100)
,`tanggal` date
,`total_hutang` decimal(10,2)
,`total_bayar` decimal(32,2)
,`sisa_hutang` decimal(33,2)
,`status_pembayaran` varchar(11)
);

-- --------------------------------------------------------

--
-- Table structure for table `pelanggan`
--

CREATE TABLE `pelanggan` (
  `id_pelanggan` int(11) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `alamat` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pelanggan`
--

INSERT INTO `pelanggan` (`id_pelanggan`, `nama`, `alamat`) VALUES
(1, 'nicholls acosta', 'Medan'),
(2, 'safa nabil fashih', 'Jakarta'),
(3, 'nixson gerrado', 'Bandung'),
(4, 'dwi kardi frans sitorus', 'Surabaya'),
(5, 'sendy wijaya sinaga', 'Binjai'),
(6, 'sandy salomo', 'Delitua'),
(7, 'christiadi samuel kurniawan', 'Yogyakarta');

-- --------------------------------------------------------

--
-- Table structure for table `pelunasan`
--

CREATE TABLE `pelunasan` (
  `id_pelunasan` int(11) NOT NULL,
  `id_transaksi` int(11) DEFAULT NULL,
  `no_va` varchar(20) DEFAULT NULL,
  `tanggal_bayar` date DEFAULT NULL,
  `jumlah_bayar` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pelunasan`
--

INSERT INTO `pelunasan` (`id_pelunasan`, `id_transaksi`, `no_va`, `tanggal_bayar`, `jumlah_bayar`) VALUES
(1, 1, '8888615178735661', '2026-05-27', 50000.00),
(2, 2, '8888970080466354', '2026-05-27', 50000.00),
(3, 3, '8888204866152447', '2026-05-27', 50000.00),
(4, 4, '8888714089390834', '2026-05-27', 50000.00),
(5, 5, '8888155848524492', '2026-05-27', 50000.00),
(6, 6, '8888336974477616', '2026-05-27', 50000.00),
(7, 7, '8888217326842264', '2026-05-27', 50000.00),
(8, 1, '8888875710806134', '2026-05-27', 50000.00),
(9, 2, '8888926573531540', '2026-05-27', 100000.00),
(10, 3, '8888105735266959', '2026-05-27', 150000.00),
(11, 4, '8888348955767833', '2026-05-27', 200000.00),
(12, 6, NULL, NULL, 20.00),
(13, 7, NULL, NULL, 350000.00),
(18, 3, NULL, NULL, 30000.00);

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `id_pengguna` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`id_pengguna`, `username`, `password`) VALUES
(1, 'admin', 'acosta2007'),
(2, 'safa', 'safa123');

-- --------------------------------------------------------

--
-- Table structure for table `sisa_hutang`
--

CREATE TABLE `sisa_hutang` (
  `id_sisa` int(11) NOT NULL,
  `id_transaksi` int(11) NOT NULL,
  `sisa` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `transaksi`
--

CREATE TABLE `transaksi` (
  `id_transaksi` int(11) NOT NULL,
  `tanggal` date DEFAULT NULL,
  `total_hutang` decimal(10,2) DEFAULT NULL,
  `keterangan` varchar(100) DEFAULT NULL,
  `id_pelanggan` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `transaksi`
--

INSERT INTO `transaksi` (`id_transaksi`, `tanggal`, `total_hutang`, `keterangan`, `id_pelanggan`) VALUES
(1, '2026-05-10', 100000.00, 'Utang Buku', 1),
(2, '2026-05-11', 150000.00, 'Utang Modul', 2),
(3, '2026-05-12', 200000.00, 'Utang Kas', 3),
(4, '2026-05-13', 250000.00, 'Utang ATK', 4),
(5, '2026-05-14', 300000.00, 'Utang Print', 5),
(6, '2026-05-15', 350000.00, 'Utang Fotokopi', 6),
(7, '2026-05-16', 400000.00, 'Utang Jilid', 7);

-- --------------------------------------------------------

--
-- Structure for view `data_pelunasan`
--
DROP TABLE IF EXISTS `data_pelunasan`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `data_pelunasan`  AS SELECT `t`.`id_transaksi` AS `id_transaksi`, `p`.`nama` AS `nama_pelanggan`, `t`.`tanggal` AS `tanggal`, `t`.`total_hutang` AS `total_hutang`, coalesce(sum(`pl`.`jumlah_bayar`),0) AS `total_bayar`, `t`.`total_hutang`- coalesce(sum(`pl`.`jumlah_bayar`),0) AS `sisa_hutang`, if(`t`.`total_hutang` - coalesce(sum(`pl`.`jumlah_bayar`),0) = 0,'Sudah Lunas','Belum Lunas') AS `status_pembayaran` FROM ((`transaksi` `t` join `pelanggan` `p` on(`t`.`id_pelanggan` = `p`.`id_pelanggan`)) left join `pelunasan` `pl` on(`t`.`id_transaksi` = `pl`.`id_transaksi`)) GROUP BY `t`.`id_transaksi`, `p`.`nama`, `t`.`tanggal` ;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `pelanggan`
--
ALTER TABLE `pelanggan`
  ADD PRIMARY KEY (`id_pelanggan`);

--
-- Indexes for table `pelunasan`
--
ALTER TABLE `pelunasan`
  ADD PRIMARY KEY (`id_pelunasan`),
  ADD KEY `id_transaksi` (`id_transaksi`);

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`id_pengguna`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `sisa_hutang`
--
ALTER TABLE `sisa_hutang`
  ADD PRIMARY KEY (`id_sisa`),
  ADD KEY `id_transaksi` (`id_transaksi`);

--
-- Indexes for table `transaksi`
--
ALTER TABLE `transaksi`
  ADD PRIMARY KEY (`id_transaksi`),
  ADD KEY `id_pelanggan` (`id_pelanggan`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `pelanggan`
--
ALTER TABLE `pelanggan`
  MODIFY `id_pelanggan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `pelunasan`
--
ALTER TABLE `pelunasan`
  MODIFY `id_pelunasan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `pengguna`
--
ALTER TABLE `pengguna`
  MODIFY `id_pengguna` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `sisa_hutang`
--
ALTER TABLE `sisa_hutang`
  MODIFY `id_sisa` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `transaksi`
--
ALTER TABLE `transaksi`
  MODIFY `id_transaksi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `pelunasan`
--
ALTER TABLE `pelunasan`
  ADD CONSTRAINT `pelunasan_ibfk_1` FOREIGN KEY (`id_transaksi`) REFERENCES `transaksi` (`id_transaksi`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `sisa_hutang`
--
ALTER TABLE `sisa_hutang`
  ADD CONSTRAINT `sisa_hutang_ibfk_1` FOREIGN KEY (`id_transaksi`) REFERENCES `transaksi` (`id_transaksi`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `transaksi`
--
ALTER TABLE `transaksi`
  ADD CONSTRAINT `transaksi_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id_pelanggan`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
