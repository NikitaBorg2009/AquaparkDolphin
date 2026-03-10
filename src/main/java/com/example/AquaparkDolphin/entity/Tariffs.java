package com.example.AquaparkDolphin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Entity class отвечает за описания основных данных, которые нужны ко всем видам тарифов
 */
@Entity
@Setter
@Getter
public abstract class Tariffs {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    protected String name;
    protected int time;
    protected int price;

    @OneToMany(mappedBy = "tariff", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Customer> customersId;
}