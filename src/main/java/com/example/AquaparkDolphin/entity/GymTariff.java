package com.example.AquaparkDolphin.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class отвечает за описания тарифа для тренажёрного зала
 */
@Entity
@Getter
@Setter
public class GymTariff extends Tariffs {
    private String isItTGroupTraining;
}