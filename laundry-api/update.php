<?php
require_once 'config.php';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id     = isset($_POST['id']) ? intval($_POST['id']) : 0;
    $nama   = isset($_POST['nama']) ? $_POST['nama'] : '';
    $no_hp  = isset($_POST['no_hp']) ? $_POST['no_hp'] : '';
    $jenis  = isset($_POST['jenis']) ? $_POST['jenis'] : '';
    $berat  = isset($_POST['berat']) ? floatval($_POST['berat']) : 0;
    $harga  = isset($_POST['harga']) ? intval($_POST['harga']) : 0;
    $status = isset($_POST['status']) ? $_POST['status'] : '';

    if ($id > 0 && !empty($nama) && !empty($no_hp) && !empty($jenis) && $berat > 0 && $harga > 0 && !empty($status)) {
        $stmt = $koneksi->prepare("UPDATE tb_laundry SET nama=?, no_hp=?, jenis=?, berat=?, harga=?, status=? WHERE id=?");
        $stmt->bind_param("sssdisi", $nama, $no_hp, $jenis, $berat, $harga, $status, $id);

        if ($stmt->execute()) {
            echo json_encode(["status" => true, "message" => "Data laundry berhasil diperbarui."]);
        } else {
            echo json_encode(["status" => false, "message" => "Gagal memperbarui data."]);
        }
        $stmt->close();
    } else {
        echo json_encode(["status" => false, "message" => "Data input pembaruan tidak lengkap."]);
    }
} else {
    echo json_encode(["status" => false, "message" => "Metode request salah."]);
}
$koneksi->close();
?>