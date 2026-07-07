<?php
require_once 'config.php';

// Mengatur agar response berupa JSON
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Menangkap parameter POST dari Android (Retrofit)
    $nama   = isset($_POST['nama']) ? $_POST['nama'] : '';
    $no_hp  = isset($_POST['no_hp']) ? $_POST['no_hp'] : '';
    $jenis  = isset($_POST['jenis']) ? $_POST['jenis'] : '';
    $berat  = isset($_POST['berat']) ? floatval($_POST['berat']) : 0;
    $harga  = isset($_POST['harga']) ? intval($_POST['harga']) : 0;
    $status = isset($_POST['status']) ? $_POST['status'] : '';

    // Validasi parameter input tidak boleh kosong
    if (!empty($nama) && !empty($no_hp) && !empty($jenis) && $berat > 0 && $harga > 0 && !empty($status)) {
        
        // PERBAIKAN: Mengubah $conn menjadi $koneksi sesuai config.php
        $stmt = $koneksi->prepare("INSERT INTO tb_laundry (nama, no_hp, jenis, berat, harga, status) VALUES (?, ?, ?, ?, ?, ?)");
        
        // sssdvi -> s = string, d = double (berat), i = integer (harga)
        $stmt->bind_param("sssdis", $nama, $no_hp, $jenis, $berat, $harga, $status);

        if ($stmt->execute()) {
            echo json_encode(["status" => true, "message" => "Data laundry berhasil ditambahkan."]);
        } else {
            echo json_encode(["status" => false, "message" => "Gagal menambahkan data: " . $stmt->error]);
        }
        $stmt->close();
    } else {
        echo json_encode(["status" => false, "message" => "Data parameter input tidak valid atau kosong."]);
    }
} else {
    echo json_encode(["status" => false, "message" => "Metode request salah."]);
}

// PERBAIKAN: Mengubah $conn menjadi $koneksi
if (isset($koneksi)) {
    $koneksi->close();
}
?>