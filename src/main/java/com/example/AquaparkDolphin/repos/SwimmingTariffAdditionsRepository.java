package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.SwimmingTariffAdditions;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции дополнительных услуг для плавательного тарифа
 */
@Repository
public interface SwimmingTariffAdditionsRepository extends CrudRepository<SwimmingTariffAdditions, String> {
    SwimmingTariffAdditions findSwimmingTariffAdditionsById(int id);
    List<SwimmingTariffAdditions> findAll();
}