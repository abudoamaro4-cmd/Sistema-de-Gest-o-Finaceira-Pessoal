package org.bootcamp.models;

import java.time.LocalDate;

public class Income extends Transactions{
    public Income() {
        super();
    }

    public Income(LocalDate data, String discritions, double amount, Category category, Users user) {
        super(data, discritions, amount, category, user);


    }

    @Override
    public String algumaCoisa() {
        return "Alcum expense";
    }
}
