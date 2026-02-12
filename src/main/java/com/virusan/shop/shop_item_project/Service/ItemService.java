package com.virusan.shop.shop_item_project.Service;
import com.virusan.shop.shop_item_project.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.virusan.shop.shop_item_project.Entity.Item;
import java.util.List;


@Service
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id " + id));
    }

    public void deleteItemById(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Item not found with id " + id);
        }
        itemRepository.deleteById(id);
    }

    public Item updateItemById(Long id, Item updatedItem) {

        Item existingItem = itemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item not found with id " + id));

        existingItem.setName(updatedItem.getName());
        existingItem.setPrice(updatedItem.getPrice());
        existingItem.setQuantity(updatedItem.getQuantity());

        return itemRepository.save(existingItem);
    }


}
