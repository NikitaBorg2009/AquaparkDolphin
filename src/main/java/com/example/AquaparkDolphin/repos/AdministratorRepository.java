package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.Administrator;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции администратора
 */
@Repository
public interface AdministratorRepository extends CrudRepository<Administrator, String> {
    List<Administrator> findAll();
}