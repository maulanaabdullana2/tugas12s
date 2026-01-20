package com.tugas.java.model.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class PegawaiDto {
    @NotBlank(message = "NIK Tidak Boleh Kosong")
    @Pattern(regexp = "^[0-9]*$", message = "NIK harus berupa angka")
    @Size(min = 16, max = 16, message = "Nik Harus 16 Digit")
    String nik;
    @NotBlank(message = "Nama Tidak Boleh Kosong")
    String namaLengkap;
    @NotBlank(message = "Jenis Kelamin Tidak Boleh Kosong")
    String jenisKelamin;
    @NotBlank(message = "Jenis Alamat Tidak Boleh Kosong")
    String alamat;
    @NotBlank(message = "Negara Tidak Boleh Kosong")
    String negara;
    @NotNull(message = "Tanggal lahir wajib diisi")
    private LocalDate tanggalLahir;
}
