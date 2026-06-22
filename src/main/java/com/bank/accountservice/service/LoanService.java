package com.bank.accountservice.service;

import com.bank.accountservice.model.Loan;
import com.bank.accountservice.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }

    public List<Loan> getAllLoans() {
        return repository.findAll();
    }

    public Loan saveLoan(Loan loan) {
        return repository.save(loan);
    }

    public Loan getLoanById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Loan updateLoan(Long id, Loan loan) {

        Loan existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setLoanType(loan.getLoanType());
            existing.setLoanAmount(loan.getLoanAmount());
            existing.setLoanPeriod(loan.getLoanPeriod());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteLoan(Long id) {
        repository.deleteById(id);
    }
}