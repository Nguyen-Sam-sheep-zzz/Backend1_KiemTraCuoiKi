package com.example.udqlkh_jpa.service;

import com.example.udqlkh_jpa.model.City;

import java.util.List;

public interface ICityService {
    List<City> findAll();
    City findById(int id);
    void save(City city);
    void remove(int id);
}
