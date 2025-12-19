package com.sujith.springWeb.controller;

import com.sujith.springWeb.model.Car;
import com.sujith.springWeb.service.CarService;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@RestController
public class CarController {

    private final CarService carService;


    public CarController(CarService carService) {
        this.carService = carService;
    }
    @GetMapping("/cars")
    public List<Car> getCars(){
        return carService.fetchCars();
    }
    @GetMapping("/cars/{id}")
    public Car getById(@PathVariable int id){
        return carService.getCarById(id);
    }
    @PostMapping("/cars")
    public Car addCars(@RequestBody Car car){
        return carService.addNewCar(car);
    }
    @PutMapping("/cars/{id}")
    public Car updateCar(@PathVariable int id, @RequestBody Car car){
        return carService.updateCar(id, car);
    }
    @DeleteMapping("/cars/{id}")
    public String deleteCar(@PathVariable int id){
        carService.deleteCar(id);
        return "Deleted "+id+" successfully";
    }
}
