package com.example.demo.Repository;

import com.example.demo.Entity.CheckListsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddCheckListRepository extends JpaRepository<CheckListsEntity,Integer> {
}