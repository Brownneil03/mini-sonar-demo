package com.school.app;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Client {
    private static final Logger logger = Logger.getLogger(Client.class.getName());

    private final String name;
    private final List<BankAccount> accounts = new ArrayList<>();

    public Client(String name) {
        this.name = name;
    }

    public void addAccount(BankAccount acc) { accounts.add(acc); }

    public List<BankAccount> getAccounts() {
        return List.copyOf(accounts);
    }

    public void afficherClient(){
        logger.log(Level.INFO, "nom du client: {0}", name);
        for (BankAccount a : accounts){
            logger.log(Level.INFO, () -> a.getId() + ":" + a.getBalance());
        }
    }
}
