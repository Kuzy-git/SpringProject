package ru.kuznetsova.SpringProject.model;

public class Product {

    private String name;

    public Product(String name) {
        this.name = name;
    }

    // геттер
    public String getName() {
        return name;
    }

    // сеттер (не обязательно, но удобно)
    public void setName(String name) {
        this.name = name;
    }
}

