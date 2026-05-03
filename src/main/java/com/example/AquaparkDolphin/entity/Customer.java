package com.example.AquaparkDolphin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class отвечает за описания клиента
 */
@Entity
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private String surname;
    private String phoneNumber;
    private int pocket;
    private String login;
    private String password;
    private String swimmingTariffAdditionAccess;

    @ManyToOne
    @JoinColumn(name = "tariff_id")
    private Tariffs tariff;
}