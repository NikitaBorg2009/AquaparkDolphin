package com.example.AquaparkDolphin.controllers;


import com.example.AquaparkDolphin.entity.*;
import com.example.AquaparkDolphin.repos.*;
import com.example.AquaparkDolphin.services.TariffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller отвечает за основной функционал тарифов
 */
@Controller
public class TariffsController {
    @Autowired
    TariffService tariffService;

    /**
     * Метод перекидывает администратора на страницу удаления тарифа из таблицы тарифов
     *
     * @return представление страницы <strong>deleteTariffPage</strong> для удаления тарифа
     */
    @GetMapping("/getDeleteTariffPage")
    public String getDeleteTariffPage() {
        return "deleteTariffPage";
    }

    /**
     * Метод удаляет тариф из таблицы <strong>tariffs</strong>
     *
     * @param idTariff   ID тарифа, который нужно удалить из таблицы тарифов
     * @param tariffType вид тарифа (боулинг, плавательный, тренажёрный), к которому относится тариф для удаления
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/deleteTariff")
    public String deleteTariff(@RequestParam("id") int idTariff, @RequestParam("selectType") String tariffType) {
        tariffService.deleteTariff(idTariff, tariffType);

        return "adminMenuPage";
    }

    /**
     * Метод перекидывает администратора на страницу удаление дополнительной услуги к плавательному тарифу
     *
     * @return представление страницы <strong>deleteSwimmingTariffAdditionPage</strong> для удаления дополнительной
     * услуги
     */
    @GetMapping("/getDeleteSwimmingTariffAdditionPage")
    public String getDeleteSwimmingTariffAdditionPage() {
        return "deleteSwimmingTariffAdditionPage";
    }

    /**
     * Метод удаляет дополнительную услугу к плавательному тарифу из таблицы <strong>swimming_tariff_additions</strong>
     *
     * @param idTariff ID дополнительной услуги, который нужно удалить из таблицы дополнительных услуг к плавательному
     *                 тарифу
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/deleteSwimmingTariffAddition")
    public String deleteSwimmingTariffAddition(@RequestParam("id") int idTariff) {
        tariffService.deleteSwimmingTariffAddition(idTariff);

        return "adminMenuPage";
    }

    /**
     * Метод перекидывает администратора на страницу изменения данных дополнительной услуги к плавательному тарифу
     *
     * @param model отвечает за передачу списка ID плавательных тарифов, чтобы пользователю при изменении данных было
     *              удобно выбирать другой ID плавательного тарифа из выпадающего списка
     * @return представление страницы <strong>setSwimmingTariffAdditionInfoPage</strong>, отвечающее за изменения данных
     * дополнительной услуги к плавательному тарифу
     */
    @GetMapping("/getSetSwimmingTariffAdditionInfoPage")
    public String getSetSwimmingTariffAdditionInfoPage(Model model) {
        model.addAttribute("tariffs", tariffService.getSwimmingTariffAdditionIDs());

        return "setSwimmingTariffAdditionInfoPage";
    }

    /**
     * Метод перекидывает администратора на страницу изменения данных дополнительной услуги к плавательному тарифу в
     * таблицу <strong>swimming_tarif_additions</strong>
     *
     * @param idTariff     ID дополнительной услуги, у которого нужно изменить данные
     * @param name         изменённое название дополнительной услуги
     * @param extraPayment изменённое предоплата к плавательному тарифу
     * @param idChoice     изменённый ID у плавательного тарифа, к которому будет относиться данная услуга
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/setSwimmingTariffAdditionInfo")
    public String setSwimmingTariffAdditionInfo(@RequestParam("id") int idTariff, @RequestParam("name") String name,
                                                @RequestParam("extraPayment") int extraPayment,
                                                @RequestParam("selectChoice") int idChoice) {

        tariffService.setSwimmingTariffAddition(idTariff, name, extraPayment, idChoice);

        return "adminMenuPage";
    }

    /**
     * Метод перекидывает администратора на страницу изменения данных о тарифе
     *
     * @return представление страницы <strong>setTariffInfoPage</strong> для изменения данных о тарифе
     */
    @GetMapping("/getSetTariffInfoPage")
    public String getSetTariffInfoPage() {
        return "setTariffInfoPage";
    }

    /**
     * Метод изменяет информацию о тарифе в таблице <strong>tariffs</strong>
     *
     * @param idTariff              ID тарифа, у которого нужно изменить информацию
     * @param tariffType            изменённый тип тарифа, который хочет администратор изменить или оставить
     * @param name                  изменённое название тарифа
     * @param price                 изменённая цена тарифа
     * @param time                  изменённое время использования тарифа
     * @param choiceOfGroupTraining изменённый вид тренировке (к тренажёрному залу тарифа)
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/setTariffInfo")
    public String setTariffInfo(@RequestParam("id") int idTariff,
                                @RequestParam("selectType") String tariffType, @RequestParam("name") String name,
                                @RequestParam("price") int price, @RequestParam("time") int time,
                                @RequestParam("selectChoice") String choiceOfGroupTraining) {

        tariffService.setTariff(idTariff, tariffType, name, price, time, choiceOfGroupTraining);

        return "adminMenuPage";
    }


    /**
     * Метод перекидывает администратора на страницу добавления новой дополнительной услуги к плавательному тарифу в
     * таблицу <strong>swimming_tarif_additions</strong>
     *
     * @param model помогает передать на страницу список ID плавательных тарифов, чтобы пользователь мог выбрать к
     *              какому нужно добавить новую дополнительную услугу
     * @return представление страницы, которая отвечает за добавление новой дополнительной услуги к плавательному тарифу
     */
    @GetMapping("/getAddSwimmingTariffAdditionPage")
    public String getAddSwimmingTariffAdditionPage(Model model) {
        model.addAttribute("tariffs", tariffService.getSwimmingTariffAdditionIDs());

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
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/addSwimmingTariffAdditions")
    public String addSwimmingTariffAdditions(@RequestParam("name") String name,
                                             @RequestParam("extraPayment") int extraPayment,
                                             @RequestParam("selectChoice") int idChoice) {

        tariffService.addSwimmingTariffAddition(name, extraPayment, idChoice);

        return "adminMenuPage";
    }

    /**
     * Метод перекидывает администратора на страницу для добавления нового тарифа в таблицу <strong>tariffs</strong>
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
     * @return представление страницы, которая отвечает за интерфейс меню администратора
     */
    @PostMapping("/addTariff")
    public String addTariff(@RequestParam("selectType") String tariffType, @RequestParam("name") String name,
                            @RequestParam("price") int price, @RequestParam("time") int time,
                            @RequestParam("selectChoice") String choiceOfGroupTraining) {

        tariffService.addTariff(tariffType, name, price, time, choiceOfGroupTraining);

        return "adminMenuPage";
    }
}