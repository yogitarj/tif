package com.tiffino.controller;

import com.tiffino.model.FoodItem;
import com.tiffino.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    @Autowired
    private FoodRepository repo;

    @GetMapping
    public List<FoodItem> all(){ return repo.findAll(); }

    @PostMapping
    public FoodItem create(@RequestBody FoodItem item){ return repo.save(item); }
}
