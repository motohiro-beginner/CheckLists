package com.example.demo.Repository;

import com.example.demo.Entity.ItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddItemsRepository extends JpaRepository<ItemsEntity,Integer> {
}
