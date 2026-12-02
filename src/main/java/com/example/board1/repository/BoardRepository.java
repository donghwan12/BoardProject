package com.example.board1.repository;

import com.example.board1.entity.BoradEntity;
import org.springframework.data.repository.CrudRepository;

public interface BoardRepository extends CrudRepository<BoradEntity, Long> {
}
