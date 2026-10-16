package com.ggvol.PriceLibrary.controller;

import com.ggvol.PriceLibrary.Object.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

import java.util.*;

@Tag(name = "System_methods", description = "CURD functions")
@Slf4j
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
    public Object SetItem(@RequestBody ItemDTO itemDTO) {
        itemRepository.save(Item.builder()
                .description(itemDTO.getDescription())
                .price(itemDTO.getPrice()).build());
        return new Responce(true, itemDTO.getDescription() + " added successfully");
    }

    @PatchMapping("/api")
    public Object ChangeItem(@RequestBody Item item) {
        if (itemRepository.existsById(item.getId())) {
            itemRepository.save(item);
            return new Responce(true,
                    item.getDescription() + " updated successfully");
        } else return new Responce(false, item.getId() + " doesn't exist");

    }

    @DeleteMapping("/api")
    public Object DeleteItem(@RequestBody DeleteItemDTO dto) {
        if (itemRepository.existsById(dto.getId())) {
            itemRepository.deleteById(dto.getId());
            return new Responce(true, "Item was deleted successfully");
        } else {
            return new Responce(false, "didn't find the object with id " + dto.getId());
        }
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
