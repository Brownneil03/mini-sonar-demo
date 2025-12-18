package com.school.app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void deposit_increases_balance_and_records_history(){
        BankAccount acc = new BankAccount("A-001","Ali",100);
        acc.deposit(50);
        assertEquals(150, acc.getBalance(), 0.0001);
    }

    @Test
    void withdraw_decreases_balance_when_possible(){
        BankAccount acc = new BankAccount("A-001","Ali",100);
        assertTrue(acc.withdraw(40));
        assertEquals(60, acc.getBalance(), 0.0001);
    }

    @Test
    void withdraw_fails_when_insufficient(){
        BankAccount acc = new BankAccount("A-001","Ali",100);
        assertFalse(acc.withdraw(200));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void deposit_invalid_amount_throws(){
        BankAccount acc = new BankAccount("A-001","Ali",100);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-5));
    }

    @Test
    void withdraw_invalid_amount_throws(){
        BankAccount acc = new BankAccount("A-001","Ali",100);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-10));
    }
}
