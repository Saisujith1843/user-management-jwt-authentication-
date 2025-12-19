package com.sujith.springWeb.service;

import com.sujith.springWeb.model.Car;

import java.util.List;

public interface CarServiceInterface {
    List<Car> fetchCars();
    Car getCarById(int id);
    Car addNewCar(Car car);
    Car updateCar(int id, Car car);
    void deleteCar(int id);
}
