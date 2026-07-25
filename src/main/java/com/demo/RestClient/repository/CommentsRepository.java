package com.demo.RestClient.repository;

import com.demo.RestClient.entities.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentsRepository
        extends JpaRepository<Comments,Integer> {
}
