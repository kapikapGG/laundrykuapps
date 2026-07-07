<?php
require_once 'config.php';

// Wajib ditambahkan agar Retrofit tahu ini adalah response JSON bersih
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] === 'GET') {
    $search = isset($_GET['search']) ? $_GET['search'] : '';
    $status = isset($_GET['status']) ? $_GET['status'] : '';

    $query = "SELECT * FROM tb_laundry WHERE 1=1";
    
    if (!empty($search)) {
        // PERBAIKAN: Mengubah $conn menjadi $koneksi
        $query .= " AND nama LIKE '%" . $koneksi->real_escape_string($search) . "%'";
    }
    if (!empty($status) && $status !== 'Semua Status') { // Tambahan opsional jika ada filter "Semua Status"
        // PERBAIKAN: Mengubah $conn menjadi $koneksi
        $query .= " AND status = '" . $koneksi->real_escape_string($status) . "'";
    }
    
    $query .= " ORDER BY id DESC";
    
    // PERBAIKAN: Mengubah $conn menjadi $koneksi
    $result = $koneksi->query($query);

    if ($result) {
        $data = [];
        while ($row = $result->fetch_assoc()) {
            $row['id'] = intval($row['id']);
            $row['berat'] = floatval($row['berat']);
            $row['harga'] = intval($row['harga']);
            $data[] = $row;
        }
        
        // Sesuaikan dengan struktur Model Response di Android Anda. 
        // Jika class response langsung meminta array/list data tanpa dibungkus object, 
        // Anda bisa langsung menulis: echo json_encode($data);
        echo json_encode(["status" => true, "message" => "Sukses memuat data.", "data" => $data]);
    } else {
        echo json_encode(["status" => false, "message" => "Gagal mengambil data.", "data" => []]);
    }
} else {
    echo json_encode(["status" => false, "message" => "Metode request salah.", "data" => []]);
}

// PERBAIKAN: Mengubah $conn menjadi $koneksi
if (isset($koneksi)) {
    $koneksi->close();
}
?>