package com.demo.RestClient.repository;

import com.demo.RestClient.entities.Post;
import com.demo.RestClient.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository
        extends JpaRepository<Post,Integer> {
}
