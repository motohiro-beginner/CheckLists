package com.example.demo.Repository;

import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class OneCheckListItemsRepositoryTest {
    @Autowired
    OneCheckListRepository repository;
    @Autowired
    OneCheckListItemsRepository iRepository;
    @Test
    void deleteItemsのテスト(){
        CheckListsEntity checkList = new CheckListsEntity();
        saveCheckListsEntity(checkList,"買い物",LocalDate.of(2026,1,1));
        ItemsEntity items = new ItemsEntity();
        saveItemsEntity(items,"りんご",true,checkList);
        ItemsEntity items2 = new ItemsEntity();
        saveItemsEntity(items2,"みかん",false,checkList);
        CheckListsEntity checkList2 = new CheckListsEntity();
        saveCheckListsEntity(checkList2,"勉強",LocalDate.of(2026,1,2));
        ItemsEntity items3 = new ItemsEntity();
        saveItemsEntity(items3,"数学",true,checkList2);
        ItemsEntity items4 = new ItemsEntity();
        saveItemsEntity(items4,"国語",false,checkList2);
        beforeCheck(items);
        beforeCheck(items2);
        Integer result = iRepository.deleteItems(checkList.getCheckListId());
        assertEquals(2,result);
        afterNoneCheck(items);
        afterNoneCheck(items2);
        afterExistCheck(items3);
        afterExistCheck(items4);
    }
    @Test
    void findItemIdBycheckListIdのテスト(){
        CheckListsEntity checkList = new CheckListsEntity();
        saveCheckListsEntity(checkList,"買い物",LocalDate.of(2026,1,1));
        ItemsEntity items = new ItemsEntity();
        saveItemsEntity(items,"りんご",true,checkList);
        ItemsEntity items2 = new ItemsEntity();
        saveItemsEntity(items2,"みかん",false,checkList);
        CheckListsEntity checkList2 = new CheckListsEntity();
        saveCheckListsEntity(checkList2,"勉強",LocalDate.of(2026,1,2));
        ItemsEntity items3 = new ItemsEntity();
        saveItemsEntity(items3,"数学",true,checkList2);
        ItemsEntity items4 = new ItemsEntity();
        saveItemsEntity(items4,"国語",false,checkList2);
        List<Integer> result = iRepository.findItemIdBycheckListId(checkList.getCheckListId());
        findCheck(result,List.of(items.getItemId(),items2.getItemId()));
    }
    @Test
    void deleteItemsByItemIdのテスト(){
        CheckListsEntity checkList = new CheckListsEntity();
        saveCheckListsEntity(checkList,"買い物",LocalDate.of(2026,1,1));
        ItemsEntity items = new ItemsEntity();
        saveItemsEntity(items,"りんご",true,checkList);
        ItemsEntity items2 = new ItemsEntity();
        saveItemsEntity(items2,"みかん",false,checkList);
        CheckListsEntity checkList2 = new CheckListsEntity();
        saveCheckListsEntity(checkList2,"勉強",LocalDate.of(2026,1,2));
        ItemsEntity items3 = new ItemsEntity();
        saveItemsEntity(items3,"数学",true,checkList2);
        ItemsEntity items4 = new ItemsEntity();
        saveItemsEntity(items4,"国語",false,checkList2);
        beforeCheck(items);
        beforeCheck(items2);
        beforeCheck(items3);
        beforeCheck(items4);
        Integer result = iRepository.deleteItemsByItemId(items.getItemId());
        assertEquals(1,result);
        afterNoneCheck(items);
        afterExistCheck(items2);
        afterExistCheck(items3);
        afterExistCheck(items4);
    }
    @Test
    void existsByItemIdAndcheckListIdのテスト(){
        CheckListsEntity checkList = new CheckListsEntity();
        saveCheckListsEntity(checkList,"買い物",LocalDate.of(2026,1,1));
        ItemsEntity items = new ItemsEntity();
        saveItemsEntity(items,"りんご",true,checkList);
        ItemsEntity items2 = new ItemsEntity();
        saveItemsEntity(items2,"みかん",false,checkList);
        CheckListsEntity checkList2 = new CheckListsEntity();
        saveCheckListsEntity(checkList2,"勉強",LocalDate.of(2026,1,2));
        ItemsEntity items3 = new ItemsEntity();
        saveItemsEntity(items3,"数学",true,checkList2);
        ItemsEntity items4 = new ItemsEntity();
        saveItemsEntity(items4,"国語",false,checkList2);
        beforeCheck(items);
        beforeCheck(items2);
        beforeCheck(items3);
        beforeCheck(items4);
        Integer  result = iRepository.existsByItemIdAndcheckListId(items.getItemId(),checkList.getCheckListId());
        assertEquals(1,result);
    }
    private void saveCheckListsEntity(CheckListsEntity checkList,String checkListName,LocalDate createdAt){
        checkList.setCheckListName(checkListName);
        checkList.setCreatedAt(createdAt);
        repository.save(checkList);
    }
    private void saveItemsEntity(ItemsEntity items,String itemName,boolean isChecked,CheckListsEntity checkList){
        items.setItemName(itemName);
        items.setIsChecked(isChecked);
        items.setCheckListsEntity(checkList);
        iRepository.save(items);
    }
    private void beforeCheck(ItemsEntity items){
        Optional<ItemsEntity> before =
                iRepository.findById(items.getItemId());
        assertTrue(before.isPresent());
    }
    private void afterNoneCheck(ItemsEntity items){
        Optional<ItemsEntity> after =
                iRepository.findById(items.getItemId());
        assertFalse(after.isPresent());

    }
    private void afterExistCheck(ItemsEntity items){
        Optional<ItemsEntity> after =
                iRepository.findById(items.getItemId());
        assertTrue(after.isPresent());
    }
    private void findCheck(List<Integer> result,List<Integer> correct){
        for(int i=0;i<result.size();i++){
            assertEquals(result.get(i),correct.get(i));
        }
    }
}
