package com.bank.accountservice.model;


import jakarta.persistence.*;

    @Entity
    @Table(name = "accounts")
    public class Account {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String customerName;

        private String accountType;

        private Double balance;

        public Account() {
        }

        public Account(Long id, String customerName, String accountType, Double balance) {
            this.id = id;
            this.customerName = customerName;
            this.accountType = accountType;
            this.balance = balance;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

        public Double getBalance() {
            return balance;
        }

        public void setBalance(Double balance) {
            this.balance = balance;
        }
    }

