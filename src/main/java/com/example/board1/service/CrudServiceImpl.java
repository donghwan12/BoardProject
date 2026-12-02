package com.example.board1.service;


import com.example.board1.dto.BoardRequest;
import com.example.board1.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CrudServiceImpl implements CrudService{

    private final BoardRepository boardRepository;

    public CrudServiceImpl(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }


    @Override
    public void create(BoardRequest boardRequest) {

        boardRepository.save();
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
