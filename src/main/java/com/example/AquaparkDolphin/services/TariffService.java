package com.example.AquaparkDolphin.services;

import java.util.List;

/**
 * Интерфейс отвечает за действия работы с тарифами
 */
public interface TariffService {
    /**
     * Метод позволяет администратору удалить нужный тариф
     *
     * @param idTariff   ID тарифа, который нужно удалить
     * @param tariffType тип тарифа (Боулинг, Тренажёрный зал, Плавательный)
     */
    void deleteTariff(int idTariff, String tariffType);

    /**
     * Метод позволяет администратору удалить дополнительную услугу для Плавательного тарифа
     *
     * @param idTariff ID дополнительной услуги Плавательного тарифа, которую нужно удалить
     */
    void deleteSwimmingTariffAddition(int idTariff);

    /**
     * Метод передаёт список ID дополнительных услуг Плавательных тарифов
     *
     * @return список ID (уникальные номера) дополнительных услуг Плавательных тарифов
     */
    List<Integer> getSwimmingTariffAdditionIDs();

    /**
     * Метод позволяет администратору изменить информацию о существующем дополнительной услуги Плавательного тарифа
     *
     * @param idTariff     ID тарифа
     * @param name         название тарифа
     * @param extraPayment цена дополнительной услуги к Плавательному тарифу
     * @param idChoice     ID Плавательного тарифа, к которому будет относиться эта дополнительная услуга
     */
    void setSwimmingTariffAddition(int idTariff, String name, int extraPayment, int idChoice);

    /**
     * Метод позволяет администратору добавить дополнительную услугу Плавательного тарифа в таблицу базы данных
     * <strong>Swimming_tariff_additions</strong>
     *
     * @param name         название тарифа
     * @param extraPayment цена дополнительной услуги к Плавательному тарифу
     * @param idChoice     ID Плавательного тарифа, к которому будет относиться эта дополнительная услуга
     */
    void addSwimmingTariffAddition(String name, int extraPayment, int idChoice);

    /**
     * Метод позволяет администратору изменить информацию о существующем тарифе
     *
     * @param idTariff              ID тарифа
     * @param tariffType            тип тарифа (Боулинг, Тренажёрный зал, Плавание)
     * @param name                  название тарифа
     * @param price                 цена тарифа
     * @param time                  время использования (продолжительность) тарифа
     * @param choiceOfGroupTraining одиночная или групповая тренировка (относится к тарифу для Тренажёрного зала)
     */
    void setTariff(int idTariff, String tariffType, String name, int price, int time, String choiceOfGroupTraining);

    /**
     * Метод позволяет администратору добавить тариф в таблицу базы данных
     *
     * @param tariffType            тип тарифа (Боулинг, Тренажёрный зал, Плавание)
     * @param name                  название тарифа
     * @param price                 цена тарифа
     * @param time                  время использования (продолжительность) тарифа
     * @param choiceOfGroupTraining одиночная или групповая тренировка (относится к тарифу для Тренажёрного зала)
     */
    void addTariff(String tariffType, String name, int price, int time, String choiceOfGroupTraining);
}