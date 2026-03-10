package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий, который отвечает за базовые функции клиента
 */
@Repository
public interface CustomerRepository extends CrudRepository<Customer, String> {

}