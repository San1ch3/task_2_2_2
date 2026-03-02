package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("BMW", 3, "Black"));
        cars.add(new Car("Audi", 4, "White"));
        cars.add(new Car("Mercedes", 5, "Silver"));
        cars.add(new Car("Toyota", 2, "Blue"));
        cars.add(new Car("Honda", 1, "Red"));
    }

    @Override
    public List<Car> getCars(int count) {
        if (count <= 0) return cars;
        if (count >= cars.size()) return cars;
        return cars.subList(0, count);
    }
}