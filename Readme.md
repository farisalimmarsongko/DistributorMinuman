# Aplikasi Distributor Minuman

Aplikasi manajemen data distributor minuman berbasis Java Swing + MySQL, dibangun menggunakan pola arsitektur MVC + DAO.

---

## Spesifikasi Teknis

| Komponen     | Keterangan                                      |
|--------------|-------------------------------------------------|
| Bahasa & GUI | Java + Swing (NetBeans),                        |
| Database     | MySQL via JDBC + PreparedStatement              |
| Arsitektur   | Pola MVC + DAO                                  |
| Fitur CRUD   | Tambah, Lihat (tabel), Ubah, Hapus              |
| Login        | Form login sederhana sebelum menu utama         |
| Cari / Urut  | Pencarian data distributor by nama              |
| Validasi     | Input wajib divalidasi (tidak kosong)           |

---

## Fitur Aplikasi

- Login dengan username dan password
- Tambah data distributor baru
- Lihat semua data distributor dalam tabel
- Ubah data distributor yang sudah ada
- Hapus data distributor dengan konfirmasi
- Pencarian data distributor berdasarkan nama

---

## Struktur Project
DistributorMinuman/
│
├── distributorminuman/
│   └── DistributorMinuman.java
│
├── koneksi/
│   └── Koneksi.java
│
├── model/
│   ├── Distributor.java
│   └── User.java
│
├── dao/
│   ├── DistributorDAO.java
│   └── UserDAO.java
│
└── view/
├── LoginForm.java
├── MenuUtama.java
└── DistributorForm.java

---

## Cara Menjalankan

### 1. Persiapan Database

Jalankan SQL berikut di MySQL:

```sql
CREATE DATABASE distributor_minuman;
USE distributor_minuman;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);

INSERT INTO users (username, password) VALUES ('admin', 'admin');

CREATE TABLE distributor (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nama_distributor VARCHAR(100),
    nama_pemilik     VARCHAR(100),
    alamat           VARCHAR(200),
    kota             VARCHAR(50),
    telepon          VARCHAR(20),
    jenis_minuman    VARCHAR(100)
);
```

### 2. Tambahkan Library JDBC

- Download `mysql-connector-j` (versi 9.x) dari [MySQL Official](https://dev.mysql.com/downloads/connector/j/)
- Di NetBeans, klik kanan project → Properties → Libraries → Compile → classpath, sebelah kanan ada tanda plus → Add JAR/Folder
- Pilih file `mysql-connector-j-9.x.x.jar`

### 3. Sesuaikan Koneksi

Edit file `koneksi/Koneksi.java` sesuai konfigurasi MySQL Anda:

```java
private static final String URL = "jdbc:mysql://localhost:3306/distributor_minuman";
private static final String USER = "root";
private static final String PASSWORD = ""; // sesuaikan password MySQL Anda
```

### 4. Jalankan Aplikasi

- Clean and Build project di NetBeans
- Jalankan `DistributorMinuman.java`
- Login dengan: username: `admin` | password: `admin`

---

## Teknologi yang Digunakan

- Java 24
- Java Swing
- NetBeans IDE
- MySQL 8.0
- MySQL Connector/J 9.7.0
- JDBC PreparedStatement
