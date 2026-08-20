package org.bootcamp.models;

import org.bootcamp.enums.Type;

import java.time.LocalDate;
import java.util.spi.ToolProvider;

public abstract class Transactions {
    private int id;
    private Type type;
    private LocalDate data;
    private String  descritions;
    private double amount;
    private Category category;
    private Users user;


    public Transactions() {
    }

    public Transactions(int id,Type type, LocalDate data, String descritions, double amount, Category category, Users user) {
        this.id=id;
        this.type = type;
        this.data = data;
        this.descritions = descritions;
        this.amount = amount;
        this.category = category;
        this.user = user;

    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescritions() {
        return descritions;
    }

    public void setDescritions(String descritions) {
        this.descritions = descritions;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }


    public Type getType() {
        return type;
    }


    public void setId(int id) {
        this.id=id;
    }

    public int getId() {
        return id;
    }
}
