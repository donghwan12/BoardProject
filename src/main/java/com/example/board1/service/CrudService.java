package com.example.board1.service;

import com.example.board1.dto.BoardRequest;
import com.example.board1.entity.BoradEntity;

public interface CrudService {




    void create(BoardRequest boardRequest);
    void read();
    void fix();
    void delete();


    default BoradEntity requestToEntity(){
        return BoradEntity;
    }


}
