package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.BowlingTariff;
import com.example.AquaparkDolphin.entity.Tariffs;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции тарифа для боулинга
 */
@Repository
public interface BowlingTariffRepository extends CrudRepository<BowlingTariff, String> {
    List<BowlingTariff> findAll();

    BowlingTariff findBowlingTariffsById(int id);

    Tariffs findGymTariffsById(int id);
}