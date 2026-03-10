package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.BowlingTariff;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий, который отвечает за базовые функции тарифа для боулинга
 */
@Repository
public interface BowlingTariffRepository extends CrudRepository<BowlingTariff, String> {

}