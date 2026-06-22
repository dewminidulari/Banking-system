package com.bank.accountservice.service;

import com.bank.accountservice.model.Card;
import com.bank.accountservice.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    private final CardRepository repository;

    public CardService(CardRepository repository) {
        this.repository = repository;
    }

    public List<Card> getAllCards() {
        return repository.findAll();
    }

    public Card saveCard(Card card) {
        return repository.save(card);
    }

    public Card getCardById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Card updateCard(Long id, Card card) {

        Card existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setCardNumber(card.getCardNumber());
            existing.setCardType(card.getCardType());
            existing.setCardLimit(card.getCardLimit());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteCard(Long id) {
        repository.deleteById(id);
    }
}