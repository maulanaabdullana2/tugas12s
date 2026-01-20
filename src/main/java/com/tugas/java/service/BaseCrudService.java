package com.tugas.java.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tugas.java.model.dto.PegawaiDto;
public interface BaseCrudService<T, ID> {
   Page<PegawaiDto> searchByName(String keyword, Pageable pageable);
    Page<T> findAll(Pageable pageable);

    T findById(ID id);

    T save(T entity);

    T update(ID id, T entity);

    void delete(ID id);

}
