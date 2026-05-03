package com.example.AquaparkDolphin.services.impl;

import com.example.AquaparkDolphin.entity.BowlingTariff;
import com.example.AquaparkDolphin.entity.GymTariff;
import com.example.AquaparkDolphin.entity.SwimmingTariff;
import com.example.AquaparkDolphin.entity.SwimmingTariffAdditions;
import com.example.AquaparkDolphin.repos.BowlingTariffRepository;
import com.example.AquaparkDolphin.repos.GymTariffRepository;
import com.example.AquaparkDolphin.repos.SwimmingTariffAdditionsRepository;
import com.example.AquaparkDolphin.repos.SwimmingTariffRepository;
import com.example.AquaparkDolphin.services.TariffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TariffServiceImpl implements TariffService {
    @Autowired
    private BowlingTariffRepository bowlingTariffRepository;
    @Autowired
    private GymTariffRepository gymTariffRepository;
    @Autowired
    private SwimmingTariffAdditionsRepository swimmingTariffAdditionsRepository;
    @Autowired
    private SwimmingTariffRepository swimmingTariffRepository;

    @Override
    public void deleteTariff(int idTariff, String tariffType) {
        if (tariffType.equals("1) Bowling Tariff")) {
            bowlingTariffRepository.delete(bowlingTariffRepository.findBowlingTariffsById(idTariff));

        } else if (tariffType.equals("2) Swimming Tariff")) {
            swimmingTariffRepository.delete(swimmingTariffRepository.findSwimmingTariffById(idTariff));

        } else {
            gymTariffRepository.delete(gymTariffRepository.findGymTariffById(idTariff));
        }
    }

    @Override
    public void deleteSwimmingTariffAddition(int idSwimmingTariffAddition) {
        swimmingTariffAdditionsRepository.
                delete(swimmingTariffAdditionsRepository.findSwimmingTariffAdditionsById(idSwimmingTariffAddition));
    }

    @Override
    public List<Integer> getSwimmingTariffAdditionIDs() {
        List<SwimmingTariff> swimmingTariffsById = swimmingTariffRepository.findAll();
        List<Integer> swimmingTariffsId = new ArrayList<>();

        for (SwimmingTariff swimmingTariff : swimmingTariffsById) {
            swimmingTariffsId.add(swimmingTariff.getId());
        }

        return swimmingTariffsId;
    }

    @Override
    public void setSwimmingTariffAddition(int idTariff, String name, int extraPayment, int idChoice) {
        SwimmingTariffAdditions swimmingTariffAddition =
                swimmingTariffAdditionsRepository.findSwimmingTariffAdditionsById(idTariff);

        swimmingTariffAddition.setName(name);
        swimmingTariffAddition.setExtraPayment(extraPayment);
        swimmingTariffAddition.setSwimmingTariffAddition(swimmingTariffRepository.findSwimmingTariffById(idChoice));

        swimmingTariffAdditionsRepository.save(swimmingTariffAddition);
    }

    @Override
    public void addSwimmingTariffAddition(String name, int extraPayment, int idChoice) {
        SwimmingTariffAdditions swimmingTariffAddition = new SwimmingTariffAdditions();

        swimmingTariffAddition.setName(name);
        swimmingTariffAddition.setExtraPayment(extraPayment);
        swimmingTariffAddition.setSwimmingTariffAddition(swimmingTariffRepository.findSwimmingTariffById(idChoice));

        swimmingTariffAdditionsRepository.save(swimmingTariffAddition);
    }

    @Override
    public void setTariff(int idTariff, String tariffType, String name, int price, int time,
                          String choiceOfGroupTraining) {
        if (tariffType.equals("1) Bowling Tariff")) {
            BowlingTariff bowlingTariff = bowlingTariffRepository.findBowlingTariffsById(idTariff);

            bowlingTariff.setName(name);
            bowlingTariff.setTime(time);
            bowlingTariff.setPrice(price);

            bowlingTariffRepository.save(bowlingTariff);

        } else if (tariffType.equals("2) Swimming Tariff")) {
            SwimmingTariff swimmingTariff = swimmingTariffRepository.findSwimmingTariffById(idTariff);

            swimmingTariff.setTime(time);
            swimmingTariff.setName(name);
            swimmingTariff.setPrice(price);

            swimmingTariffRepository.save(swimmingTariff);
        } else {
            GymTariff gymTariff = gymTariffRepository.findGymTariffById(idTariff);

            gymTariff.setTime(time);
            gymTariff.setName(name);
            gymTariff.setPrice(price);
            gymTariff.setIsItTGroupTraining(choiceOfGroupTraining);

            gymTariffRepository.save(gymTariff);
        }
    }

    @Override
    public void addTariff(String tariffType, String name, int price, int time,
                          String choiceOfGroupTraining) {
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
    }
}