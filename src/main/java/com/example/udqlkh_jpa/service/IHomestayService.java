package com.example.udqlkh_jpa.service;

import com.example.udqlkh_jpa.model.Homestay;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface IHomestayService {
    List<Homestay> findAll();

    Page<Homestay> findAll(Pageable pageable);

    void save(Homestay homestay);

    Homestay findById(Integer id);

    void remove(Integer id);
}
