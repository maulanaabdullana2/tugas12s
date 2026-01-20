package com.tugas.java.model.entity;



import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "data_pribadi", schema = "hr")
public class Pegawai {
    @Id
    @Column(name = "nik") 
    private String nik;

    @Column(name = "nama_lengkap", nullable = false)
    private String namaLengkap;

    @Column(name = "jenis_kelamin")
    private String jenisKelamin;

    @Column (name = "alamat")
    private String alamat;
    
    @Column (name = "negara")
    private String negara;

    @Column(name = "tanggal_lahir")
    private LocalDate tanggalLahir;

    @Column(name = "created_date", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;
}
