package com.ankita.inventory.item;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {

    
    boolean existsByItemNumber(String itemNumber);

    
    Optional<Item> findByItemNumber(String itemNumber);
}