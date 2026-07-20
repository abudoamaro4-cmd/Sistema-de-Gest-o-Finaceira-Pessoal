package org.bootcamp.models;

import java.time.LocalDate;

public class Expenses extends Transactions {
    public Expenses(){
        super();
    }

    public Expenses(LocalDate data, String discritions, double amount, Category category, Users user) {
        super(data, discritions, amount, category, user);
    }

    @Override
    public String algumaCoisa() {
        return "Algum income";
    }
}
