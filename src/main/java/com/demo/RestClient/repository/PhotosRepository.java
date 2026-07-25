package com.demo.RestClient.repository;

import com.demo.RestClient.entities.Photos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotosRepository extends JpaRepository<Photos, Long> {
}
