package com.example.AquaparkDolphin.services.impl;


import com.example.AquaparkDolphin.entity.*;
import com.example.AquaparkDolphin.repos.*;
import com.example.AquaparkDolphin.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private AdministratorRepository administratorRepository;
    @Autowired
    private BowlingTariffRepository bowlingTariffRepository;
    @Autowired
    private GymTariffRepository gymTariffRepository;
    @Autowired
    private SwimmingTariffAdditionsRepository swimmingTariffAdditionsRepository;
    @Autowired
    private SwimmingTariffRepository swimmingTariffRepository;

    private Customer activeAccountCustomer;

    @Override
    public Integer checkUserAccount(String login, String password) {
        List<Customer> customerList = customerRepository.findAll();
        List<Administrator> administratorList = administratorRepository.findAll();

        for (Customer customer : customerList) {
            if (Objects.equals(customer.getLogin(), login) && Objects.equals(customer.getPassword(), password)) {
                activeAccountCustomer = customer;
                return 1;
            }
        }

        for (Administrator administrator : administratorList) {
            if (Objects.equals(administrator.getLogin(), login) &&
                    Objects.equals(administrator.getPassword(), password)) {
                return 2;
            }
        }

        return 3;
    }

    @Override
    public void addMoneyAccount(int money) {
        activeAccountCustomer.setPocket(activeAccountCustomer.getPocket() + money);
        customerRepository.save(activeAccountCustomer);
    }

    @Override
    public boolean buyBowlingTariff(int id) {
        if (activeAccountCustomer.getPocket() >= bowlingTariffRepository.findBowlingTariffsById(id).getPrice()) {
            activeAccountCustomer.setPocket(activeAccountCustomer.getPocket() - bowlingTariffRepository.
                    findBowlingTariffsById(id).getPrice());

            activeAccountCustomer.setTariff(bowlingTariffRepository.findBowlingTariffsById(id));

            Customer customer = customerRepository.findCustomerById(activeAccountCustomer.getId());
            customer.setTariff(bowlingTariffRepository.findBowlingTariffsById(id));

            customer.setPocket(customer.getPocket() - bowlingTariffRepository.findBowlingTariffsById(id).getPrice());

            customerRepository.save(customer);

            return true;
        }

        return false;
    }

    @Override
    public boolean buySwimmingTariffAddition(int id) {
        if (activeAccountCustomer.getPocket() >= swimmingTariffAdditionsRepository.findSwimmingTariffAdditionsById(id).
                getExtraPayment()) {
            activeAccountCustomer.setPocket(activeAccountCustomer.getPocket() - swimmingTariffAdditionsRepository.
                    findSwimmingTariffAdditionsById(id).getExtraPayment());

            activeAccountCustomer.setTariff(swimmingTariffRepository.
                    findSwimmingTariffBySwimmingTariffAddition(swimmingTariffAdditionsRepository.
                            findSwimmingTariffAdditionsById(id)));

            Customer customer = customerRepository.findCustomerById(activeAccountCustomer.getId());

            customer.setTariff(swimmingTariffRepository.
                    findSwimmingTariffBySwimmingTariffAddition(swimmingTariffAdditionsRepository.
                            findSwimmingTariffAdditionsById(id)));

            customer.setPocket(customer.getPocket() - swimmingTariffAdditionsRepository.
                    findSwimmingTariffAdditionsById(id).getExtraPayment());

            customerRepository.save(customer);

            return true;

        }

        return false;
    }

    @Override
    public boolean buySwimmingTariff(int id) {
        if (activeAccountCustomer.getPocket() >= swimmingTariffRepository.findSwimmingTariffById(id).getPrice()) {
            activeAccountCustomer.setPocket(activeAccountCustomer.getPocket() - swimmingTariffRepository.
                    findSwimmingTariffById(id).getPrice());

            activeAccountCustomer.setTariff(swimmingTariffRepository.findSwimmingTariffById(id));

            Customer customer = customerRepository.findCustomerById(activeAccountCustomer.getId());
            customer.setTariff(swimmingTariffRepository.findSwimmingTariffById(id));

            customer.setPocket(customer.getPocket() - swimmingTariffRepository.findSwimmingTariffById(id).getPrice());

            customerRepository.save(customer);

            return true;
        }

        return false;
    }

    @Override
    public boolean buyGymTariff(int id) {
        if (activeAccountCustomer.getPocket() >= gymTariffRepository.findGymTariffById(id).getPrice()) {
            activeAccountCustomer.setPocket(activeAccountCustomer.getPocket() - gymTariffRepository.
                    findGymTariffById(id).getPrice());

            activeAccountCustomer.setTariff(gymTariffRepository.findGymTariffById(id));

            Customer customer = customerRepository.findCustomerById(activeAccountCustomer.getId());
            customer.setTariff(gymTariffRepository.findGymTariffById(id));

            customer.setPocket(customer.getPocket() - gymTariffRepository.findGymTariffById(id).getPrice());

            customerRepository.save(customer);

            return true;
        }

        return false;
    }

    @Override
    public List<SwimmingTariff> findAllSwimmingTariffs() {
        return swimmingTariffRepository.findAll();
    }

    @Override
    public List<GymTariff> findAllGymTariffs() {
        return gymTariffRepository.findAll();
    }

    @Override
    public List<BowlingTariff> findAllBowlingTariffs() {
        return bowlingTariffRepository.findAll();
    }

    @Override
    public void setCustomer(String login, String password, String name, String surname, String phoneNumber) {
        Customer customer = customerRepository.findCustomerById(activeAccountCustomer.getId());

        customer.setLogin(login);
        customer.setPassword(password);
        customer.setName(name);
        customer.setSurname(surname);
        customer.setPhoneNumber(phoneNumber);

        customerRepository.save(customer);
        activeAccountCustomer = customer;
    }

    @Override
    public void addCustomer(String login, String password, String name, String surname, String phoneNumber,
                            int pocket) {
        Customer customer = new Customer();

        customer.setLogin(login);
        customer.setPassword(password);
        customer.setName(name);
        customer.setSurname(surname);
        customer.setPocket(pocket);
        customer.setPhoneNumber(phoneNumber);

        customerRepository.save(customer);
    }
}