package com.example.disastercheck.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class ItemService {

    private List<String> items = new ArrayList<>();

    public ItemService() {
        items.add("水");
        items.add("非常食");
        items.add("懐中電灯");
        items.add("救急セット");
    }

    public List<String> getItems() {
        return items;
    }
}
