package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount("Aman", 12345, 1000.0);
    }

    @Test
    public void testDeposit() {
        account.deposit(500);
        assertEquals(1500.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdraw() {
        account.withdraw(300);
        assertEquals(700.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawInsufficientBalance() {
        account.withdraw(2000);
        assertEquals(1000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testInvalidDeposit() {
        account.deposit(-100);
        assertEquals(1000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testInvalidWithdraw() {
        account.withdraw(-50);
        assertEquals(1000.0, account.getBalance(), 0.001);
    }
}
