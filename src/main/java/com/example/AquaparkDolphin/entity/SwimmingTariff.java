package com.example.AquaparkDolphin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class отвечает за описание плавательного тарифа
 */
@Entity
@Getter
@Setter
public class SwimmingTariff extends Tariffs {
    @OneToOne(mappedBy = "swimmingTariffAddition")
    private SwimmingTariffAdditions swimmingTariffAdditions;
}