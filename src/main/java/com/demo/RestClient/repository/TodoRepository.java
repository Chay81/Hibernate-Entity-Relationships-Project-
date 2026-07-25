package com.demo.RestClient.repository;

import com.demo.RestClient.entities.Todos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todos, Long> {
}
