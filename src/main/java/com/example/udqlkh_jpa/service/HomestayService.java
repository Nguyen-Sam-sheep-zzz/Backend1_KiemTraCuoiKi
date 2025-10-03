package com.example.udqlkh_jpa.service;

import com.example.udqlkh_jpa.model.Homestay;
import com.example.udqlkh_jpa.repository.IHomestayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomestayService implements IHomestayService {

    @Autowired
    private IHomestayRepository homestayRepository;

    @Override
    public List<Homestay> findAll() {
        return homestayRepository.findAll();
    }

    @Override
    public Page<Homestay> findAll(Pageable pageable) {
        return homestayRepository.findAll(pageable);
    }

    @Override
    public void save(Homestay homestay) {
        homestayRepository.save(homestay);
    }

    @Override
    public Homestay findById(Integer id) {
        Optional<Homestay> result = homestayRepository.findById(id);
        return result.orElse(null);
    }

    @Override
    public void remove(Integer id) {
        homestayRepository.deleteById(id);
    }
}
