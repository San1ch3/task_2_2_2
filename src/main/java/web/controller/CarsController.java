package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;

@Controller
public class CarsController {

    private final CarService carService;

    public CarsController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String cars(
            @RequestParam(value = "count", required = false) Integer count,
            Model model
    ) {
        int c = (count == null) ? 5 : count;
        model.addAttribute("cars", carService.getCars(c));
        return "cars";
    }
}