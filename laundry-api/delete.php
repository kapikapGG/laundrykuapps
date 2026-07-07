<?php
require_once 'config.php';

if ($_SERVER['REQUEST_METHOD'] === 'GET' || $_SERVER['REQUEST_METHOD'] === 'DELETE') {
    $id = isset($_GET['id']) ? intval($_GET['id']) : 0;

    if ($id > 0) {
        $stmt = $koneksi->prepare("DELETE FROM tb_laundry WHERE id = ?");
        $stmt->bind_param("i", $id);

        if ($stmt->execute()) {
            echo json_encode(["status" => true, "message" => "Data laundry berhasil dihapus."]);
        } else {
            echo json_encode(["status" => false, "message" => "Gagal menghapus data."]);
        }
        $stmt->close();
    } else {
        echo json_encode(["status" => false, "message" => "ID tidak valid."]);
    }
} else {
    echo json_encode(["status" => false, "message" => "Metode request salah."]);
}
$koneksi->close();
?>