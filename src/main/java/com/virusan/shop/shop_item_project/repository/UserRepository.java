package com.virusan.shop.shop_item_project.repository;

import com.virusan.shop.shop_item_project.Entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<AppUser,Long> {
    AppUser findByUsername(String username);
}
