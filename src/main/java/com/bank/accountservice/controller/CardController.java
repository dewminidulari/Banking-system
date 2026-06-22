package com.bank.accountservice.controller;

import com.bank.accountservice.model.Card;
import com.bank.accountservice.service.CardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService service;

    public CardController(CardService service) {
        this.service = service;
    }

    @GetMapping
    public List<Card> getAllCards() {
        return service.getAllCards();
    }

    @PostMapping
    public Card createCard(@RequestBody Card card) {
        return service.saveCard(card);
    }

    @GetMapping("/{id}")
    public Card getCard(@PathVariable Long id) {
        return service.getCardById(id);
    }

    @PutMapping("/{id}")
    public Card updateCard(@PathVariable Long id,
                           @RequestBody Card card) {
        return service.updateCard(id, card);
    }

    @DeleteMapping("/{id}")
    public String deleteCard(@PathVariable Long id) {
        service.deleteCard(id);
        return "Card Deleted Successfully";
    }
}