package com.example.AquaparkDolphin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class отвечает за описания администратора
 */
@Getter
@Setter
@Entity
public class Administrator {
    @Id
    private int id;

    private String name;
    private String surname;
    private String phoneNumber;
    private String login;
    private String password;
}