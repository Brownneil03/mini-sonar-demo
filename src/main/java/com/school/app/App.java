package com.school.app;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());
    private final List<String> messages = new ArrayList<>();

    public static void main(String[] args) {
        App app = new App();
        app.messages.add("Bienvenue!");
        logger.log(Level.INFO, "App démarrée: {0} message(s)", app.messages.size());

        BankAccount acc = new BankAccount("A-001", "Ali", 1000);
        acc.deposit(200);
        acc.withdraw(150);

        Client cli = new Client("Ali");
        cli.addAccount(acc);
        cli.afficherClient();
    }
}
