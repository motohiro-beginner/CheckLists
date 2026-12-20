package com.example.demo.Repository;

import com.example.demo.Entity.ItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OneCheckListItemsRepository extends JpaRepository<ItemsEntity,Integer> {
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM ItemsEntity i WHERE i.checkList.checkListId = :id")
    Integer deleteItems(@Param("id") Integer id);
    @Query("SELECT i.itemId FROM ItemsEntity i WHERE i.checkList.checkListId = :id")
    List<Integer> findItemIdByCheckListId(@Param("id") Integer id);
    @Modifying(clearAutomatically = true)
    @Query("DELETE FROM ItemsEntity i WHERE i.itemId = :id")
    Integer deleteItemsByItemId(@Param("id") Integer id);
    @Query("SELECT COUNT(*) FROM ItemsEntity i JOIN i.checkList c WHERE i.itemId = :itemId AND c.checkListId = :checkListId")
    Integer existsByItemIdAndcheckListId(@Param("itemId") Integer itemId,@Param("checkListId") Integer checkListId);
}