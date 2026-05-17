package com.example.session02_it211_bai5.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GenieService {

    private int wishesLeft = 3;

    private List<String> history = new ArrayList<>();


    public boolean hasWish() {

        return wishesLeft > 0;
    }

    public void useWish() {

        wishesLeft--;
    }


    public List<String> getHistory() {

        return history;
    }


    public void addHistory(String text) {

        history.add(text);
    }

}