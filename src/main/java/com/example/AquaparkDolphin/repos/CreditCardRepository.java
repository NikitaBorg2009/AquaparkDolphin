package com.example.AquaparkDolphin.repos;

import com.example.AquaparkDolphin.entity.CreditCard;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditCardRepository extends CrudRepository<CreditCard, String> {
    List<CreditCard> findAll();

    CreditCard findCreditCardByBankAndNumberCard(String bank, int numberCard);
}
