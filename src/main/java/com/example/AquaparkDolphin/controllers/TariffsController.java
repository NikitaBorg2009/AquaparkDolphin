package com.example.AquaparkDolphin.controllers;


import com.example.AquaparkDolphin.entity.*;
import com.example.AquaparkDolphin.repos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller отвечает за основной функционал тарифов
 */
@Controller
public class TariffsController {
    @Autowired
    private BowlingTariffRepository bowlingTariffRepository;
    @Autowired
    private GymTariffRepository gymTariffRepository;
    @Autowired
    private SwimmingTariffAdditionsRepository swimmingTariffAdditionsRepository;
    @Autowired
    private SwimmingTariffRepository swimmingTariffRepository;


    /**
     * Метод перекидывает пользователя на страницу добавления новой дополнительной услуги к плавательному тарифу в
     * таблицу <strong>swimming_tarif_additions</strong>
     *
     * @param model помогает передать на страницу список ID плавательных тарифов, чтобы пользователь мог выбрать к
     *              какому нужно добавить новую дополнительную услугу
     * @return представление страницы, которая отвечает за добавление новой дополнительной услуги к плавательному тарифу
     */
    @GetMapping("/getAddSwimmingTariffAdditionPage")
    public String getAddSwimmingTariffAdditionPage(Model model) {
        List<SwimmingTariff> swimmingTariffsById = swimmingTariffRepository.findAll();
        List<Integer> swimmingTariffsId = new ArrayList<>();

        for (SwimmingTariff swimmingTariff : swimmingTariffsById) {
            swimmingTariffsId.add(swimmingTariff.getId());
        }

        model.addAttribute("tariffs", swimmingTariffsId);

        return "addSwimmingTariffAdditionPage";
    }

    /**
     * Метод добавляет новую дополнительную услуги к плавательному тарифу в таблицу
     * <strong>swimming_tarif_additions</strong>
     *
     * @param name         название дополнения, что включает в себя дополнительная услуга к плавательному тарифу
     * @param extraPayment цена, которую нужно доплатить к цене тарифа, чтобы клиент мог воспользоваться
     *                     дополнительной услугой
     * @param idChoice     ID плавательного тарифа, к которому будет относиться эта новая дополнительная услуга
     * @return представление страницы, которая отвечает за добавление новой дополнительной услуги к плавательному тарифу
     */
    @PostMapping("/addSwimmingTariffAdditions")
    public String addSwimmingTariffAdditions(@RequestParam("name") String name, @RequestParam("extraPayment") int extraPayment, @RequestParam("selectChoice") int idChoice) {

        SwimmingTariffAdditions swimmingTariffAdditions = new SwimmingTariffAdditions();

        swimmingTariffAdditions.setName(name);
        swimmingTariffAdditions.setExtraPayment(extraPayment);
        swimmingTariffAdditions.setSwimmingTariffAddition(swimmingTariffRepository.findSwimmingTariffById(idChoice));

        swimmingTariffAdditionsRepository.save(swimmingTariffAdditions);

        return "addSwimmingTariffAdditionPage";
    }

    /**
     * Метод перекидывает пользователя на страницу для добавления нового тарифа в таблицу <strong>tariffs</strong>
     *
     * @return представление страницы, которая отвечает за добавление нового тарифа в таблицу
     */
    @GetMapping("/getAddTariffPage")
    public String getAddTariffPage() {
        return "addTariffPage";
    }

    /**
     * Метод добавляет новый тариф в таблицу <strong>tariffs</strong>
     *
     * @param tariffType            выбор типа тарифа: боулинг, плавательный (для плавания в аквапарке) или
     *                              тренировочный (для тренажёрного зала)
     * @param name                  название тарифа
     * @param price                 цена тарифа
     * @param time                  продолжительность тарифа в часах
     * @param choiceOfGroupTraining групповая тренировка или нет (заполняется поле, если это тариф для тренажёрного
     *                              зала)
     * @return представление страницы, которая отвечает за добавление нового тарифа в таблицу
     */
    @PostMapping("/addTariff")
    public String addTariff(@RequestParam("selectType") String tariffType, @RequestParam("name") String name, @RequestParam("price") int price, @RequestParam("time") int time, @RequestParam("selectChoice") String choiceOfGroupTraining) {

        if (tariffType.equals("1) Bowling Tariff")) {
            BowlingTariff bowlingTariff = new BowlingTariff();

            bowlingTariff.setName(name);
            bowlingTariff.setTime(time);
            bowlingTariff.setPrice(price);

            bowlingTariffRepository.save(bowlingTariff);
        } else if (tariffType.equals("2) Swimming Tariff")) {
            SwimmingTariff swimmingTariff = new SwimmingTariff();

            swimmingTariff.setTime(time);
            swimmingTariff.setName(name);
            swimmingTariff.setPrice(price);

            swimmingTariffRepository.save(swimmingTariff);
        } else {
            GymTariff gymTariff = new GymTariff();

            gymTariff.setTime(time);
            gymTariff.setName(name);
            gymTariff.setPrice(price);
            gymTariff.setIsItTGroupTraining(choiceOfGroupTraining);

            gymTariffRepository.save(gymTariff);
        }

        return "addTariffPage";
    }
}