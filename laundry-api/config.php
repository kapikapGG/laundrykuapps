<?php
$host = "localhost";
$user = "root";
$pass = "";
$db   = "laundry_db"; //GANTI dengan nama database MySQL Anda

$koneksi = mysqli_connect($host, $user, $pass, $db);

if (!$koneksi) {
    die("Koneksi database gagal: " . mysqli_connect_error());
}