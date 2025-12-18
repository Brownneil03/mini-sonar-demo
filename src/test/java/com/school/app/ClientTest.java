package com.school.app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ClientTest {

    @Test
    void add_accounts_and_read_only_view(){
        Client cli = new Client("Ali");
        BankAccount a1 = new BankAccount("A-001","Ali", 1000);
        BankAccount a2 = new BankAccount("A-002","Ali", 500);
        cli.addAccount(a1);
        cli.addAccount(a2);

        assertEquals(2, cli.getAccounts().size());
        assertEquals("A-001", cli.getAccounts().get(0).getId());

        // list returned is unmodifiable: keep only ONE invocation in the lambda
        var view = cli.getAccounts();
        var a3 = new BankAccount("A-003","Ali", 0);
        assertThrows(UnsupportedOperationException.class, () -> view.add(a3));

        // smoke: should not throw when displaying
        assertDoesNotThrow(cli::afficherClient);
    }
}
