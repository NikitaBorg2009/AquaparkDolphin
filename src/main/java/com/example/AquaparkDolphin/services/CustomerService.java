package com.example.AquaparkDolphin.services;

import com.example.AquaparkDolphin.entity.*;

import java.util.List;

public interface CustomerService {
    Integer checkUserAccount(String login, String password);

    void addMoneyAccount(int money);

    boolean buyBowlingTariff(int id);
    boolean buyGymTariff(int id);
    boolean buySwimmingTariff(int id);
    boolean buySwimmingTariffAddition(int id);

    List<BowlingTariff> findAllBowlingTariffs();
    List<GymTariff> findAllGymTariffs();
    List<SwimmingTariff> findAllSwimmingTariffs();

    void setCustomer(String login, String password, String name, String surname, String phoneNumber);
    void addCustomer(String login, String password, String name, String surname, String phoneNumber, int pocket);
}