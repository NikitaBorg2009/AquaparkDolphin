package com.example.AquaparkDolphin.services;

import com.example.AquaparkDolphin.entity.*;

import java.util.List;

/**
 * Интерфейс отвечает за действиями работы с покупателями
 */
public interface CustomerService {
    /**
     * Метод проверяет кто вошёл в аккаунт: администратор или клиент
     *
     * @param login    логин пользователя
     * @param password пароль пользователя
     * @return цифры для проверки в зависимости от того, кто вошёл в аккаунт
     */
    Integer checkUserAccount(String login, String password);

    /**
     * Метод пополняет кошелёк пользователя
     *
     * @param money нужная сумма, которую нужно положить на аккаунт
     * @return true, если пополнение прошло успешно денежных средств, иначе false
     */
    boolean addMoneyAccount(String bank, int numberCard, int money);

    /**
     * Метод позволяет покупателю покупать тариф для Боулинга
     *
     * @param id ID тарифа, который нужно купить
     * @return true если оплата прошла, иначе false
     */
    boolean buyBowlingTariff(int id);

    /**
     * Метод позволяет покупателю покупать тариф для тренажёрного зала
     *
     * @param id ID тарифа, который нужно купить
     * @return true если оплата прошла, иначе false
     */
    boolean buyGymTariff(int id);

    /**
     * Метод позволяет покупателю покупать тариф для плавания
     *
     * @param id ID тарифа, который нужно купить
     * @return true если оплата прошла, иначе false
     */
    boolean buySwimmingTariff(int id);

    /**
     * Метод позволяет покупателю покупать дополнительную услугу с тарифом для плавания
     *
     * @param id ID дополнительной услуги, который нужно купить
     * @return true если оплата прошла, иначе false
     */
    boolean buySwimmingTariffAddition(int id);

    /**
     * Метод позволяет найти все тарифы для Боулинга
     *
     * @return список тарифов для Боулинга
     */
    List<BowlingTariff> findAllBowlingTariffs();

    /**
     * Метод позволяет найти все тарифы для тренажёрного зала
     *
     * @return список тарифов для тренажёрного зала
     */
    List<GymTariff> findAllGymTariffs();

    /**
     * Метод позволяет найти все тарифы для плавания в аквапарке
     *
     * @return список тарифов для плавания в аквапарке
     */
    List<SwimmingTariff> findAllSwimmingTariffs();

    /**
     * Метод позволяет найти все дополнительные услуги тарифов для плавания в аквапарке
     *
     * @return список дополнительных услуг тарифов для плавания в аквапарке
     */
    List<SwimmingTariffAdditions> findAllSwimmingTariffAdditions();

    /**
     * Метод позволяет изменить информацию об покупателе
     *
     * @param login       логин покупателя
     * @param password    пароль покупателя
     * @param name        имя покупателя
     * @param surname     фамилия покупателя
     * @param phoneNumber номер телефона покупателя
     */
    void setCustomer(String login, String password, String name, String surname, String phoneNumber);

    /**
     * Метод позволяет покупателю создать новый аккаунт и добавить его в таблицу базы данных <strong>Customer</strong>
     *
     * @param login       логин покупателя
     * @param password    пароль покупателя
     * @param name        имя покупателя
     * @param surname     фамилия покупателя
     * @param phoneNumber номер телефона покупателя
     * @param pocket      кошелёк покупателя
     */
    void addCustomer(String login, String password, String name, String surname, String phoneNumber, int pocket);

    /**
     * Метод позволяет пропустить покупку дополнительных услуг для плавательного тарифа у покупателей
     */
    void skipBuyingSwimmingTariffAddition();

    /**
     * Метод передаёт список банков у кредитных карт
     *
     * @return список банков кредитных карт
     */
    List<String> returnBanks();
}