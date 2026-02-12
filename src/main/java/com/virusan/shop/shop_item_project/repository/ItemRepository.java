package com.virusan.shop.shop_item_project.repository;
import com.virusan.shop.shop_item_project.Entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}
