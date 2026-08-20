package com.ericbouchut.java.springboot.bankapp.cards.controller;

import com.ericbouchut.java.springboot.bankapp.cards.model.Card;
import com.ericbouchut.java.springboot.bankapp.cards.repository.CardRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CardController {

    private CardRepository cardRepository;

    public CardController(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @GetMapping("/customer/{customerId}/cards")
    public List<Card> getCardDetails(@PathVariable("customerId") int customerId) {
        return cardRepository.findByCustomerId(customerId);
    }
}