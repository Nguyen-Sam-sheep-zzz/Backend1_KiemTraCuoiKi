package com.example.udqlkh_jpa.model;


import javax.persistence.*;

@Entity
@Table(name = "homestay")

public class Homestay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nameHomestay;;
    private int numberOfBedrooms;
    private Long price;
    private int numberOfBathrooms;
    private String descriptionOfHomestay;

    @ManyToOne
    @JoinColumn(name = "city_id", referencedColumnName = "id")
    private City city;

    public Homestay() {
    }

    public Homestay(int id, String nameHomestay, int numberOfBedrooms, Long price, int numberOfBathrooms, String descriptionOfHomestay, City city) {
        this.id = id;
        this.nameHomestay = nameHomestay;
        this.numberOfBedrooms = numberOfBedrooms;
        this.price = price;
        this.numberOfBathrooms = numberOfBathrooms;
        this.descriptionOfHomestay = descriptionOfHomestay;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameHomestay() {
        return nameHomestay;
    }

    public void setNameHomestay(String nameHomestay) {
        this.nameHomestay = nameHomestay;
    }

    public int getNumberOfBedrooms() {
        return numberOfBedrooms;
    }

    public void setNumberOfBedrooms(int numberOfBedrooms) {
        this.numberOfBedrooms = numberOfBedrooms;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public int getNumberOfBathrooms() {
        return numberOfBathrooms;
    }

    public void setNumberOfBathrooms(int numberOfBathrooms) {
        this.numberOfBathrooms = numberOfBathrooms;
    }

    public String getDescriptionOfHomestay() {
        return descriptionOfHomestay;
    }

    public void setDescriptionOfHomestay(String descriptionOfHomestay) {
        this.descriptionOfHomestay = descriptionOfHomestay;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}