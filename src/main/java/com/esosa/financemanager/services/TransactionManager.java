package com.esosa.financemanager.services;

import com.esosa.financemanager.models.Transaction;
import java.util.ArrayList;
import java.util.List;

public class TransactionManager {
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public  List<Transaction> getAll() {
        return transactions;
    }

    public double getBalance() {
        double balance = 0;
        for (Transaction t : transactions) {
            balance += t.isIncome() ? t.getAmount() : -t.getAmount();
        }
        return balance;
    }
}
