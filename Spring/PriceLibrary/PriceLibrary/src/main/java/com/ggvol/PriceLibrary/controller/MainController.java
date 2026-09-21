package com.ggvol.PriceLibrary.controller;

import com.ggvol.PriceLibrary.Item;
import com.ggvol.PriceLibrary.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

import java.util.*;

@RestController
public class MainController {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private ItemRepository itemRepository;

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
    @GetMapping("/api/post")
    public Item SetItem() {
        Item item = new Item("sword", 125);
        return  itemRepository.save(item);
    }
    @PostMapping("/api/findI")
    public String ReturnSpecialItem(@RequestParam long id) {
        Item item = new Item(id,"Iron bow", 215);
        String jsonData = null;
        try {
            jsonData = objectMapper.writeValueAsString(item);
        } catch (JsonNodeException e) {
            System.out.println("Error with specified item on return");
        }
        return jsonData;
    }

}
