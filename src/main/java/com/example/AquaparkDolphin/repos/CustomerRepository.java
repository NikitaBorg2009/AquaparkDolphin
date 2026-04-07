package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий, который отвечает за базовые функции клиента
 */
@Repository
public interface CustomerRepository extends CrudRepository<Customer, String> {
    List<Customer> findAll();

    Customer findCustomerById(int id);
}