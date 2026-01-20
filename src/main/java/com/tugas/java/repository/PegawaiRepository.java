package com.tugas.java.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tugas.java.model.entity.Pegawai;

@Repository
public interface PegawaiRepository extends JpaRepository<Pegawai, String> {

    Page<Pegawai> findByNamaLengkapContainingIgnoreCase(String namaLengkap, Pageable pageable);
} 
