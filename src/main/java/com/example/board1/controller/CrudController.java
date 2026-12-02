package com.example.board1.controller;


import com.example.board1.dto.BoardRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CrudController {

    @PostMapping
    public void create(
            @RequestBody BoardRequest boardRequest

            ){}




}





