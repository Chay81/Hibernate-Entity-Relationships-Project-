package com.demo.RestClient.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "todos")
public class Todos {

    @Id
    private Long id;
    private String title;
    private String completed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}