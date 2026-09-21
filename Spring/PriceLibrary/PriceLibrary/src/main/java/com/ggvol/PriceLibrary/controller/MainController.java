package com.ggvol.PriceLibrary.controller;

import com.ggvol.PriceLibrary.Item;
import com.ggvol.PriceLibrary.ItemRepository;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

import java.util.*;

@RestController
public class MainController {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private ItemRepository itemRepository;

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
    @PostMapping("/api")
    public Item SetItem() {
        Item item = new Item("sword", 125);
        return  itemRepository.save(item);
    }

    @PatchMapping("/api")
    public Item ChangeItem(@RequestBody Item item) {
        if (itemRepository.existsById(item.getId())) {
            return itemRepository.save(item);
        } else return null;
    }

    @DeleteMapping("/api")
    public void DeleteItem(@RequestParam long id) {
        itemRepository.deleteById(id);
    }

    @GetMapping("/api/find")
    public Item ReturnSpecialItem(@RequestParam long id) {
        return itemRepository.findById(id).orElseThrow();
    }
    @SneakyThrows
    @GetMapping("api/all")
    public List<Item> GetAll() {
         return itemRepository.findAll();
    }

}
