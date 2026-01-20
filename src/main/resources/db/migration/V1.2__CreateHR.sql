CREATE SCHEMA IF NOT EXISTS hr;

CREATE TABLE hr.data_pribadi (
    nik VARCHAR(20) PRIMARY KEY,
    nama_lengkap VARCHAR(100) NOT NULL,
    jenis_kelamin VARCHAR(10),
    tanggal_lahir DATE,
    alamat TEXT,
    negara VARCHAR(50),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP
);

-- Dummy
INSERT INTO hr.data_pribadi (nik, nama_lengkap, jenis_kelamin, tanggal_lahir, alamat, negara)
VALUES ('1234567890123456', 'Budi Santoso', 'Laki-laki', '1990-01-01', 'Jl. Merdeka No. 1', 'Indonesia');