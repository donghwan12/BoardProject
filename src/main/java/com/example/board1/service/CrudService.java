package com.example.board1.service;

import com.example.board1.dto.BoardRequest;
import com.example.board1.entity.BoardEntity;
import lombok.*;

public interface CrudService {




    void create(BoardRequest boardRequest);
    void read();
    void fix();
    void delete();


    default BoardEntity requestToEntity(BoardRequest boardRequest){

        return BoardEntity.builder()

                .title(boardRequest.title())
                .content(boardRequest.content())
                .name(boardRequest.name())
                .build();
    }


}
