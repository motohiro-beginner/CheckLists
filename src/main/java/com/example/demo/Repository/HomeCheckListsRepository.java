package com.example.demo.Repository;

import com.example.demo.Entity.CheckListsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeCheckListsRepository extends JpaRepository<CheckListsEntity,Integer> {
}//今のところテストのために作られたRepository
