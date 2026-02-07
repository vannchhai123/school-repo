package com.vannchhai.school.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 20)
    private String firstName;

    @Column(name = "last_name", length = 20)
    private String lastName;

    @Column(unique = true, length = 20)
    private String email;
}
