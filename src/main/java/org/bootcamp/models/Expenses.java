package org.bootcamp.models;

import org.bootcamp.enums.Type;

import java.time.LocalDate;

public class Expenses extends Transactions {
    public Expenses(){
        super();
    }

    public Expenses(int id,Type type, LocalDate data, String descritions, double amount, Category category, Users user) {
        super(id,type, data, descritions, amount, category, user);
    }


}
