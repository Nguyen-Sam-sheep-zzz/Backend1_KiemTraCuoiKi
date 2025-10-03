package com.example.udqlkh_jpa.repository;

import com.example.udqlkh_jpa.model.Homestay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IHomestayRepository extends JpaRepository<Homestay, Integer> {

}
