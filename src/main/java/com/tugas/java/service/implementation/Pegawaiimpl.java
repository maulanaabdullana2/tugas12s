package com.tugas.java.service.implementation;

import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tugas.java.model.dto.PegawaiDto;
import com.tugas.java.model.entity.Pegawai;
import com.tugas.java.repository.PegawaiRepository;
import com.tugas.java.service.PegawaiService;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class Pegawaiimpl implements PegawaiService {

    private final PegawaiRepository pegawaiRepository;

    public static PegawaiDto mapToDto(Pegawai pegawai) {
        return PegawaiDto.builder()
                .nik(pegawai.getNik())
                .namaLengkap(pegawai.getNamaLengkap())
                .jenisKelamin(pegawai.getJenisKelamin())
                .alamat(pegawai.getAlamat())
                .negara(pegawai.getNegara())
                .tanggalLahir(pegawai.getTanggalLahir())
                .build();
    }

    @Override
    public Page<PegawaiDto> findAll(Pageable pageable) {
        log.debug("Mengambil data pegawai dengan pagination");
        return this.pegawaiRepository.findAll(pageable)
                .map(Pegawaiimpl::mapToDto);
    }

    @Override
    public PegawaiDto findById(String id) {
        return this.pegawaiRepository.findById(id)
                .map(Pegawaiimpl::mapToDto)
                .orElseThrow(() -> new EntityNotFoundException("Pegawai dengan NIK " + id + " tidak ditemukan!"));
    }

    @Override
    public PegawaiDto save(PegawaiDto dto) {
        Pegawai pegawai = new Pegawai();
        pegawai.setNik(dto.getNik());
        pegawai.setNamaLengkap(dto.getNamaLengkap());
        pegawai.setJenisKelamin(dto.getJenisKelamin());
        pegawai.setAlamat(dto.getAlamat());
        pegawai.setNegara(dto.getNegara());
        pegawai.setTanggalLahir(dto.getTanggalLahir());
        pegawai.setCreatedDate(LocalDateTime.now());

        Pegawai saved = pegawaiRepository.save(pegawai);
        return mapToDto(saved);
    }

    @Override
    public PegawaiDto update(String id, PegawaiDto entity) {
        Pegawai pegawai = pegawaiRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pegawai dengan NIK " + id + " tidak ditemukan!"));

        pegawai.setNamaLengkap(entity.getNamaLengkap());
        pegawai.setAlamat(entity.getAlamat());
        pegawai.setJenisKelamin(entity.getJenisKelamin());
        pegawai.setNegara(entity.getNegara());
        pegawai.setTanggalLahir(entity.getTanggalLahir());
        pegawai.setModifiedDate(LocalDateTime.now());

        return mapToDto(pegawaiRepository.save(pegawai));
    }

    @Override
    public void delete(String id) {
        Pegawai pegawai = pegawaiRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pegawai dengan NIK " + id + " tidak ditemukan!"));
        pegawaiRepository.delete(pegawai);
    }

    @Override
public Page<PegawaiDto> searchByName(String keyword, Pageable pageable) {
    return pegawaiRepository.findByNamaLengkapContainingIgnoreCase(keyword, pageable)
            .map(Pegawaiimpl::mapToDto);
}
}