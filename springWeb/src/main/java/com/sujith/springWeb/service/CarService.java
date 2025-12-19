package com.sujith.springWeb.service;

import com.sujith.springWeb.exception.CarNotFoundException;
import com.sujith.springWeb.model.Car;
import com.sujith.springWeb.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService implements CarServiceInterface {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public List<Car> fetchCars() {
        return carRepository.findAll();
    }

    @Override
    public Car getCarById(int id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException("Car not found with id: " + id));
    }

    @Override
    public Car addNewCar(Car car) {
        return carRepository.save(car);
    }

    @Override
    public Car updateCar(int id, Car car) {
        Car existing = carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException("Car not found with id: " + id));

        existing.setName(car.getName());
        return carRepository.save(existing);
    }



    @Override
    public void deleteCar(int id) {
        if(!carRepository.existsById(id)) {
            throw new CarNotFoundException("Car not found with id: " + id);
        }
        carRepository.deleteById(id);
    }

}
