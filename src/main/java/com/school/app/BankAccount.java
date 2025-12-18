package com.school.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    private final String id;
    private final String ownerName;
    private double balance;

    private final List<String> history = new ArrayList<>();

    public BankAccount(String id, String ownerName, double balance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public List<String> getHistory(){ return Collections.unmodifiableList(history); }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount");
        balance += amount;
        history.add("+" + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount");
        if (balance < amount) return false;
        balance -= amount;
        history.add("-" + amount);
        return true;
    }
}
