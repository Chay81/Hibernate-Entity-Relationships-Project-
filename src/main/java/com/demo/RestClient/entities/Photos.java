package com.demo.RestClient.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "photos")
public class Photos {

    @Id
    private Long id;
    private String title;
    private String url;
    private String thumbnailUrl;

    @ManyToOne
    @JoinColumn(name = "albums_id")
    private Albums albums;

}