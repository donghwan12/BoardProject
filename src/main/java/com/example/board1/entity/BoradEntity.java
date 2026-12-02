package com.example.board1.entity;

import lombok.Builder;
import jakarta.persistence.*;

import tools.jackson.databind.annotation.JsonPOJOBuilder;

import javax.annotation.processing.Generated;

@Entity
@Builder
public class BoradEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private String title;

    @Column
    private  String content;

    @Column
    private String  name;

}
