package com.example.AquaparkDolphin.services;

import java.util.List;

public interface TariffService {
    void deleteTariff(int idTariff, String tariffType);
    void deleteSwimmingTariffAddition(int idTariff);

    List<Integer> getSwimmingTariffAdditionIDs();
    void setSwimmingTariffAddition(int idTariff, String name, int extraPayment, int idChoice);
    void addSwimmingTariffAddition(String name, int extraPayment, int idChoice);

    void setTariff(int idTariff, String tariffType, String name, int price, int time, String choiceOfGroupTraining);
    void addTariff(String tariffType, String name, int price, int time, String choiceOfGroupTraining);
}