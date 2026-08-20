package org.bootcamp.models;

import org.bootcamp.enums.Type;

import java.time.LocalDate;

public class Income extends Transactions {
    public Income() {
        super();
    }

    public Income(int id,Type type, LocalDate data, String descritions, double amount, Category category, Users user) {
        super(id,type, data, descritions, amount, category, user);


    }

}
