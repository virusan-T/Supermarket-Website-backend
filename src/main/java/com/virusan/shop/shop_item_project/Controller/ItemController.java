package com.virusan.shop.shop_item_project.Controller;

import com.virusan.shop.shop_item_project.Entity.Item;
import com.virusan.shop.shop_item_project.Service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/supermarket/items")
@CrossOrigin(origins = "http://localhost:3000") // if you use frontend
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping
    public Item addItem(@RequestBody Item item) { // <-- Important: @RequestBody
        return itemService.addItem(item);
    }

    @GetMapping
    public List<Item> getItems() {
        return itemService.getAllItems();
    }
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItemById(id);
        return "Item deleted successfully with id " + id;
    }

    @PutMapping("/{id}")
    public Item updateItem(
            @PathVariable Long id,
            @RequestBody Item item) {

        return itemService.updateItemById(id, item);
    }


}
