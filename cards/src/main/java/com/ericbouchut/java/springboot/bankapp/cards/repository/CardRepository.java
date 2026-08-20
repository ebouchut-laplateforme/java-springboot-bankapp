package com.ericbouchut.java.springboot.bankapp.cards.repository;

import com.ericbouchut.java.springboot.bankapp.cards.model.Card;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CardRepository extends CrudRepository<Card, Integer> {
    List<Card> findByCustomerId(int customerId);
}