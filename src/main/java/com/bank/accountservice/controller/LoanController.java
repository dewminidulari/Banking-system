package com.bank.accountservice.controller;

import com.bank.accountservice.model.Loan;
import com.bank.accountservice.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return service.getAllLoans();
    }

    @PostMapping
    public Loan createLoan(@RequestBody Loan loan) {
        return service.saveLoan(loan);
    }

    @GetMapping("/{id}")
    public Loan getLoan(@PathVariable Long id) {
        return service.getLoanById(id);
    }

    @PutMapping("/{id}")
    public Loan updateLoan(@PathVariable Long id,
                           @RequestBody Loan loan) {
        return service.updateLoan(id, loan);
    }

    @DeleteMapping("/{id}")
    public String deleteLoan(@PathVariable Long id) {
        service.deleteLoan(id);
        return "Loan Deleted Successfully";
    }
}
