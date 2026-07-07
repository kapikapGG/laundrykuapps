<?php
require_once 'config.php';
header('Content-Type: application/json');

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
    // 🔍 AMBIL SEMUA DATA JASA (Solusi Gagal Memuat)
    $query = "SELECT * FROM tb_jasa ORDER BY id DESC";
    $result = $koneksi->query($query);
    
    $data_jasa = [];
    while ($row = $result->fetch_assoc()) {
        $data_jasa[] = $row;
    }
    
    echo json_encode([
        "status" => true,
        "data" => $data_jasa
    ]);

} else if ($method === 'POST') {
    $action = isset($_POST['action']) ? $_POST['action'] : '';

    if ($action === 'delete') {
        // 🗑️ AKSI HAPUS JASA
        $id = isset($_POST['id']) ? intval($_POST['id']) : 0;

        if ($id > 0) {
            $stmt = $koneksi->prepare("DELETE FROM tb_jasa WHERE id = ?");
            $stmt->bind_param("i", $id);
            if ($stmt->execute()) {
                echo json_encode(["status" => true, "message" => "Data jasa berhasil dihapus."]);
            } else {
                echo json_encode(["status" => false, "message" => "Gagal menghapus data dari database."]);
            }
            $stmt->close();
        } else {
            echo json_encode(["status" => false, "message" => "ID Jasa tidak valid."]);
        }

    } else if ($action === 'update') {
        // 📝 AKSI EDIT / UPDATE JASA (Menggunakan POST + action agar lebih aman dibanding PUT)
        $id           = isset($_POST['id']) ? intval($_POST['id']) : 0;
        $nama_jasa    = isset($_POST['nama_jasa']) ? $_POST['nama_jasa'] : '';
        $harga_per_kg = isset($_POST['harga_per_kg']) ? intval($_POST['harga_per_kg']) : 0;

        if ($id > 0 && !empty($nama_jasa) && $harga_per_kg > 0) {
            $stmt = $koneksi->prepare("UPDATE tb_jasa SET nama_jasa = ?, harga_per_kg = ? WHERE id = ?");
            $stmt->bind_param("sii", $nama_jasa, $harga_per_kg, $id);
            if ($stmt->execute()) {
                echo json_encode(["status" => true, "message" => "Data jasa berhasil diperbarui."]);
            } else {
                echo json_encode(["status" => false, "message" => "Gagal memperbarui data."]);
            }
            $stmt->close();
        } else {
            echo json_encode(["status" => false, "message" => "Parameter update tidak lengkap."]);
        }

    } else {
        // ➕ AKSI TAMBAH JASA BARU
        $nama_jasa    = isset($_POST['nama_jasa']) ? $_POST['nama_jasa'] : '';
        $harga_per_kg = isset($_POST['harga_per_kg']) ? intval($_POST['harga_per_kg']) : 0;

        if (!empty($nama_jasa) && $harga_per_kg > 0) {
            $stmt = $koneksi->prepare("INSERT INTO tb_jasa (nama_jasa, harga_per_kg) VALUES (?, ?)");
            $stmt->bind_param("si", $nama_jasa, $harga_per_kg);
            if ($stmt->execute()) {
                echo json_encode(["status" => true, "message" => "Jasa baru berhasil ditambahkan."]);
            } else {
                echo json_encode(["status" => false, "message" => "Gagal menyimpan ke database."]);
            }
            $stmt->close();
        } else {
            echo json_encode(["status" => false, "message" => "Input data tidak valid."]);
        }
    }
}

$koneksi->close();
?>