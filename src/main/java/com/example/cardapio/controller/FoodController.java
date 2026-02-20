package com.example.cardapio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cardapio.food.FoodRepository;
import com.example.cardapio.food.FoodResponseDTO;

@RestController
@RequestMapping("/food")
public class FoodController {


    @Autowired
    private FoodRepository repository;

    @GetMapping
    public List<FoodResponseDTO> getAll(){

        // map entities to DTOs and collect to a list
        List<FoodResponseDTO> dtos = repository.findAll().stream().map(FoodResponseDTO::new).toList();

        return dtos;
    }
}
