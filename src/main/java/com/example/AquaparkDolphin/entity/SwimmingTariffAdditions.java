package com.example.AquaparkDolphin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class отвечает за описания дополнительных услуг к плавательному тарифу
 */
@Getter
@Setter
@Entity
public class SwimmingTariffAdditions {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private int extraPayment;

    @OneToOne
    @JoinColumn(name = "swimming_tariff_id")
    private SwimmingTariff swimmingTariffAddition;
}