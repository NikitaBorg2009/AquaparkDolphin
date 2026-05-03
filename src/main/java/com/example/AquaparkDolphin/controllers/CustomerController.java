package com.example.AquaparkDolphin.controllers;

import com.example.AquaparkDolphin.repos.*;
import com.example.AquaparkDolphin.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller отвечает за основной функционал клиентов
 */
@Controller
public class CustomerController {
    @Autowired
    CustomerService customerService;

    /**
     * Метод позволяет пропустить покупку Дополнительной услуги при покупках Плавательного тарифа
     *
     * @return представление страницы панели для клиентов
     */
    @GetMapping("/getSkipBuyingSwimmingTariffAddition")
    public String skipBuyingSwimmingTariffAddition() {
        return "customerMenuPage";
    }

    /**
     * Метод перекидывает пользователя на страницу пополнения баланса кошелька аккаунта
     *
     * @return представление страницы <strong>addMoneyAccountPage</strong> пополнение кошелька аккаунта
     */
    @GetMapping("/getAddMoneyAccountPage")
    public String getAddMoneyAccountPage(Model model) {
        model.addAttribute("banks", customerService.returnBanks());

        return "addMoneyAccountPage";
    }

    /**
     * Метод осуществляет за пополнение баланса кошелька аккаунта
     *
     * @param money нужная сумма, которую необходимо внести в кошелёк
     * @return представление страницы успешного пополнения баланса кошелька аккаунта
     */
    @PostMapping("/addMoneyAccount")
    public String addMoneyAccount(@RequestParam("selectBank") String bank, @RequestParam("numberCard") int numberCard,
                                  @RequestParam("money") int money) {

        if (customerService.addMoneyAccount(bank, numberCard, money)) {
            return "accessAcceptedAddMoneyPage";
        }


        return "errorAddMoneyAccountPage";
    }

    /**
     * Метод осуществляет покупку тарифа для Боулинга в аквапарке
     *
     * @param id ID тарифа для Боулинга
     * @return представление страницы одобрения, если покупка завершена успешно, иначе ошибку
     */
    @GetMapping("/buyBowlingTariff/{id}")
    public String buyBowlingTariff(@PathVariable int id) {
        if (customerService.buyBowlingTariff(id)) {
            return "boughtCorrectItemPage";
        }

        return "notEnoughMoneyPage";
    }

    /**
     * Метод осуществляет покупку тарифа для Тренажёрного зала в аквапарке
     *
     * @param id ID тарифа для Тренажёрного зала
     * @return представление страницы одобрения, если покупка завершена успешно, иначе ошибку
     */
    @GetMapping("/buyGymTariff/{id}")
    public String buyGymTariff(@PathVariable int id) {
        if (customerService.buyGymTariff(id)) {
            return "boughtCorrectItemPage";
        }

        return "notEnoughMoneyPage";
    }

    /**
     * Метод осуществляет покупку Плавательного тарифа в аквапарке
     *
     * @param id    ID плавательного тарифа
     * @param model осуществляет передачу списка Дополнительных услуг к плавательному тарифу на странице
     *              <strong>buySwimmingTariffAdditionPage</strong>
     * @return представление страницы покупки Дополнительных услуг к плавательному тарифу, если покупка завершена
     * успешно, иначе ошибку
     */
    @GetMapping("/buySwimmingTariff/{id}")
    public String buySwimmingTariff(@PathVariable int id, Model model) {
        if (customerService.buySwimmingTariff(id)) {
            model.addAttribute("swimming", customerService.findAllSwimmingTariffAdditions());
            return "buySwimmingTariffAdditionPage";
        }

        return "notEnoughMoneyPage";
    }

    /**
     * Метод осуществляет покупку Дополнительных услуг к плавательному тарифу в аквапарке
     *
     * @param id ID дополнительной услуги к плавательному тарифу
     * @return представление страницы одобрения, если покупка завершена успешно, иначе ошибку
     */
    @GetMapping("/buySwimmingTariffAddition/{id}")
    public String buySwimmingTariffAddition(@PathVariable int id) {
        if (customerService.buySwimmingTariffAddition(id)) {
            return "boughtCorrectItemPage";
        }

        return "notEnoughMoneyPage";
    }

    /**
     * Метод перекидывает пользователя на страницу с таблицами всех видов тарифов аквапарка
     *
     * @param model отвечает за передачу всех списков тарифов каждого тарифа на эту страницу
     * @return представление страницы <strong>findTariffTypePage</strong>
     */
    @GetMapping("/getFindTariffTypePage")
    public String getFindTariffTypePage(Model model) {
        model.addAttribute("bowling", customerService.findAllBowlingTariffs());
        model.addAttribute("swimming", customerService.findAllSwimmingTariffs());
        model.addAttribute("gym", customerService.findAllGymTariffs());

        return "findTariffTypePage";
    }

    /**
     * Метод перекидывает пользователя на страницу для изменения данных о покупателях в таблице <strong>customer</strong>
     *
     * @return представление страницы для изменения данных о покупателях
     */
    @GetMapping("/getSetCustomerInfoPage")
    public String getSetCustomerInfoPage() {
        return "setCustomerInfoPage";
    }

    /**
     * Метод изменяет данные о пользователе в таблице <strong>customer</strong>
     *
     * @param login       новый логин
     * @param password    новый пароль
     * @param name        новое имя
     * @param surname     новая фамилия
     * @param phoneNumber новый номер телефона
     * @return представление страницы, которая отвечает за интерфейс меню для покупателей
     */
    @PostMapping("/setCustomerInfo")
    public String setCustomerInfo(@RequestParam("login") String login, @RequestParam("password") String password,
                                  @RequestParam("name") String name, @RequestParam("surname") String surname,
                                  @RequestParam("phoneNumber") String phoneNumber) {

        customerService.setCustomer(login, password, name, surname, phoneNumber);

        return "customerMenuPage";
    }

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
    public String addCustomer(@RequestParam("login") String login, @RequestParam("password") String password,
                              @RequestParam("name") String name, @RequestParam("surname") String surname,
                              @RequestParam("phoneNumber") String phoneNumber, @RequestParam("pocket") int pocket) {
        customerService.addCustomer(login, password, name, surname, phoneNumber, pocket);

        return "addCustomerPage";
    }

    /**
     * Метод перекидывает пользователя на главную страницу авторизации аквапарка
     *
     * @return представление страницы, которая отвечает за интерфейс авторизации или создания нового аккаунта
     */
    @GetMapping("/start")
    public String getAuthPage() {
        return "authPage";
    }

    /**
     * Метод проверяет аккаунт пользователя, кем он является: администратором или покупателем. Если пользователь ввёл
     * неправильно данные или таких нет в таблицах, то возвращается ошибка
     *
     * @param login    логин пользователя
     * @param password пароль пользователя
     * @return представление страницы <strong>customerMenuPage</strong>, если это аккаунт покупателя или
     * <strong>adminMenuPage</strong>, если это аккаунт администратора. В противном случае - представление страницы
     * <strong>accessDeniedPage</strong> - ошибка входа
     */
    @PostMapping("/checkAccount")
    public String checkAccount(@RequestParam("login") String login, @RequestParam("password") String password) {
        if (customerService.checkUserAccount(login, password) == 1) {
            return "customerMenuPage";
        } else if (customerService.checkUserAccount(login, password) == 2) {
            return "adminMenuPage";
        }

        return "accessDeniedPage";
    }
}