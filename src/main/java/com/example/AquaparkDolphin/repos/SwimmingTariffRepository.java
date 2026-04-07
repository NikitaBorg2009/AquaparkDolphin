package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.SwimmingTariff;
import com.example.AquaparkDolphin.entity.SwimmingTariffAdditions;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции плавательного тарифа
 */
@Repository
public interface SwimmingTariffRepository extends CrudRepository<SwimmingTariff, String> {
    List<SwimmingTariff> findAll();

    SwimmingTariff findSwimmingTariffBySwimmingTariffAddition(SwimmingTariffAdditions swimmingTariffAddition);

    SwimmingTariff findSwimmingTariffById(int id);
}