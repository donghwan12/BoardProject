package com.example.board1.service;


import com.example.board1.dto.BoardRequest;
import com.example.board1.entity.BoardEntity;
import com.example.board1.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CrudServiceImpl implements CrudService{

    private final BoardRepository boardRepository;




    @Override
    public void create(BoardRequest boardRequest) {
        BoardEntity boardEntity=requestToEntity(boardRequest);

        boardRepository.save(boardEntity);
    }

    @Override
    public void read() {

    }

    @Override
    public void fix() {

    }

    @Override
    public void delete() {

    }
}
