package org.bootcamp.models;

import java.time.LocalDate;

public abstract class Transactions {
    private LocalDate data;
    private String  discritions;
    private double amount;
    private Category category;
    private Users user;

    public Transactions() {
    }

    public Transactions(LocalDate data, String discritions, double amount, Category category, Users user) {
        this.data = data;
        this.discritions = discritions;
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

    public String getDiscritions() {
        return discritions;
    }

    public void setDiscritions(String discritions) {
        this.discritions = discritions;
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

    public abstract String algumaCoisa();
}
