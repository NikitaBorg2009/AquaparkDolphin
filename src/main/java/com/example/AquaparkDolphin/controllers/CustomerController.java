package com.example.AquaparkDolphin.controllers;

import com.example.AquaparkDolphin.entity.Customer;
import com.example.AquaparkDolphin.repos.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller отвечает за основной функционал клиентов
 */
@Controller
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;


    /**
     * Метод перекидывает пользователя на страницу для добавления в таблицу <strong>customer</strong> нового клиента
     *
     * @return представление страницы для добавления в таблицу нового клиента
     */
    @GetMapping("/getAddCustomerPage")
    public String getAddCustomerPage() {
        return "addCustomerPage";
    }

    /**
     * Метод добавляет нового клиента в таблицу <strong>customer</strong>
     *
     * @param name        имя клиента
     * @param surname     фамилия клиента
     * @param phoneNumber номер телефона клиента
     * @param pocket      кошелёк клиента, хранение денежных средств
     * @return представление страницы, которая отвечает за добавление нового клиента
     */
    @PostMapping("/addCustomer")
    public String addCustomer(@RequestParam("name") String name, @RequestParam("surname") String surname,
                              @RequestParam("phoneNumber") String phoneNumber, @RequestParam("pocket") int pocket) {
        Customer customer = new Customer();

        customer.setName(name);
        customer.setSurname(surname);
        customer.setPocket(pocket);
        customer.setPhoneNumber(phoneNumber);

        customerRepository.save(customer);

        return "addCustomerPage";
    }
}