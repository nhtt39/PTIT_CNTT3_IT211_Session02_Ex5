package com.example.session02_it211_bai5.model;


public class Item {

    private String name;
    private String status;

    public Item() {
    }

    public Item(String name, String status) {
        this.name = name;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}