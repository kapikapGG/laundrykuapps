<?php
require_once 'config.php';

if ($_SERVER['REQUEST_METHOD'] === 'GET') {
    $id = isset($_GET['id']) ? intval($_GET['id']) : 0;

    if ($id > 0) {
        $stmt = $conn->prepare("SELECT * FROM tb_laundry WHERE id = ?");
        $stmt->bind_param("i", $id);
        $stmt->execute();
        $result = $stmt->get_result();

        if ($result->num_num_rows > 0 || $row = $result->fetch_assoc()) {
            $row['id'] = intval($row['id']);
            $row['berat'] = floatval($row['berat']);
            $row['harga'] = intval($row['harga']);
            echo json_encode(["status" => true, "message" => "Data ditemukan.", "data" => [$row]]);
        } else {
            echo json_encode(["status" => false, "message" => "Data tidak ditemukan.", "data" => []]);
        }
        $stmt->close();
    } else {
        echo json_encode(["status" => false, "message" => "ID tidak valid.", "data" => []]);
    }
} else {
    echo json_encode(["status" => false, "message" => "Metode request salah.", "data" => []]);
}
$koneksi->close();
?>