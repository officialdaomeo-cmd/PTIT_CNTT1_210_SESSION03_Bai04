package com.restaurant.bai2.controller;

import com.restaurant.bai2.model.Dish;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishes = new ArrayList<>();

        dishes.add(new Dish(1, "Phở Bò", 55000, true));
        dishes.add(new Dish(2, "Bún Chả", 45000, false));
        dishes.add(new Dish(3, "Cơm Tấm", 35000, true));
        dishes.add(new Dish(4, "TomYum", 20000, false));

        dishes.add(new Dish(4, "Bánh Mì", 20000, false));

        model.addAttribute("dishes", dishes);
        return "dish-list";
    }
}