package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.GymTariff;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции тарифа для тренажёрного зала
 */
@Repository
public interface GymTariffRepository extends CrudRepository<GymTariff, String> {
    List<GymTariff> findAll();

    GymTariff findGymTariffById(int id);

    int id(int id);
}