package com.example.board1.controller;


import com.example.board1.dto.BoardRequest;
import com.example.board1.service.CrudService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CrudController {

    private final CrudService crudService;

    public CrudController(CrudService crudService) {
        this.crudService = crudService;
    }

    @PostMapping("/create")
    public void create(
            @RequestBody BoardRequest boardRequest

            ){
        crudService.create(boardRequest);

    }




}





