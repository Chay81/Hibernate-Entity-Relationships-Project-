package com.demo.RestClient.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "geo")
public class Geo {

    @Id
    @GeneratedValue
    private Long id;

    private String lat;
    private String lng;
}