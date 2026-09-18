package com.ggvol.PriceLibrary.controller;

import com.ggvol.PriceLibrary.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

import java.util.*;

@RestController
public class MainController {
    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping("/api/listener")
    public String MainListener() {
        return "Hello World";
    }
    @GetMapping("/api/price")
    public String GetItem() {
        Item item = new Item("sword", 125);
        String jsonData = null;
        try {
            jsonData = objectMapper.writeValueAsString(item);
        } catch (JsonNodeException e) {
            System.out.println("item unserializable");
        }
        return jsonData;
    }

}
