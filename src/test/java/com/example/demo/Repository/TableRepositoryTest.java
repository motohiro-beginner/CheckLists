package com.example.demo.Repository;

import com.example.demo.DTO.TableDTO;
import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import com.example.demo.Entity.UsersEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class TableRepositoryTest {
    @Autowired
    TableRepository repository;
    @Autowired
    TableCheckListsRepository Crepository;
    @Autowired
    TableItemsRepository Irepository;
    @Test
    void repositoryTest(){
        UsersEntity user = new UsersEntity();
        user.setUserName("abcdefg");
        user.setPassword("qwerty12");
        repository.save(user);
        CheckListsEntity checkLists = new CheckListsEntity();
        checkLists.setCheckListId(1);
        checkLists.setCheckListName("買い物");
        checkLists.setUserEntity(user);
        LocalDate date = LocalDate.of(2026,1,1);
        checkLists.setCreatedAt(date);
        Crepository.save(checkLists);
        CheckListsEntity checkLists2 = new CheckListsEntity();
        checkLists2.setCheckListId(2);
        checkLists2.setCheckListName("勉強");
        checkLists2.setUserEntity(user);
        LocalDate date2 = LocalDate.of(2026,1,2);
        checkLists2.setCreatedAt(date2);
        Crepository.save(checkLists2);
        ItemsEntity items = new ItemsEntity();
        items.setItemId(1);
        items.setItemName("リンゴ");
        items.setIsChecked(true);
        items.setCheckListsEntity(checkLists);
        Irepository.save(items);
        ItemsEntity items2 = new ItemsEntity();
        items2.setItemId(2);
        items2.setItemName("数学");
        items2.setIsChecked(false);
        items2.setCheckListsEntity(checkLists2);
        Irepository.save(items2);

        Integer result = repository.existsByUserCheckLists("abcdefg");
        assertTrue(result>0);
        List<TableDTO> dto = repository.findTableAllCheckLists("abcdefg");
        assertEquals("買い物",dto.get(0).getCheckListName());
        assertEquals("リンゴ",dto.get(0).getItemName());
        assertTrue(dto.get(0).getIsChecked());
        assertEquals(date,dto.get(0).getCreatedAt());
        assertEquals("勉強",dto.get(1).getCheckListName());
        assertEquals("数学",dto.get(1).getItemName());
        assertFalse(dto.get(1).getIsChecked());
        assertEquals(date2,dto.get(1).getCreatedAt());


        /*
        Integer result = repository.existsByUserCheckLists("aaaaa");
        assertFalse(result>0);
         */
    }
    @Test
    void findSearchedCheckListsのテスト(){
        UsersEntity abcdefg = saveUserEntity("abcdefg","qwerty");
        LocalDate date = LocalDate.of(2026,1,1);
        LocalDate date2 = LocalDate.of(2026,1,2);
        CheckListsEntity shopping = saveCheckListsEntity(abcdefg,"買い物",date);
        CheckListsEntity study = saveCheckListsEntity(abcdefg,"勉強",date2);
        ItemsEntity fruit = saveItemsEntity(shopping,"リンゴ",true);
        ItemsEntity subject = saveItemsEntity(study,"数学",false);
        List<TableDTO> result = repository.findSearchedCheckLists("abcdefg","%買い物%",2026,1,1);
        //resultに買い物のチェックリストの情報しか入っていないことを確認する。
        assertEquals(shopping.getCheckListId(),result.get(0).getCheckListId());
        assertEquals(shopping.getCheckListName(),result.get(0).getCheckListName());
        assertEquals(shopping.getCreatedAt(),result.get(0).getCreatedAt());
        assertEquals(fruit.getItemId(),result.get(0).getItemId());
        assertEquals(fruit.getItemName(),result.get(0).getItemName());
        assertEquals(fruit.getIsChecked(),result.get(0).getIsChecked());
        assertFalse(
                result.stream()
                        .anyMatch(dto -> (
                            dto.getCheckListName().equals("勉強")
                        ))
        );
    }
    @Test
    void existsBySearchedCheckListsのテスト(){
        UsersEntity abcdefg = saveUserEntity("abcdefg","qwerty");
        LocalDate date = LocalDate.of(2026,1,1);
        LocalDate date2 = LocalDate.of(2026,1,2);
        CheckListsEntity shopping = saveCheckListsEntity(abcdefg,"買い物",date);
        CheckListsEntity study = saveCheckListsEntity(abcdefg,"勉強",date2);
        ItemsEntity fruit = saveItemsEntity(shopping,"リンゴ",true);
        ItemsEntity subject = saveItemsEntity(study,"数学",false);
        Integer result = repository.existsBySearchedCheckLists("abcdefg","%買い物%",2026,1,1);
        assertEquals(1,result);
    }
    //この下のメソッドはテストデータ作成のために作っている。
    private UsersEntity saveUserEntity(String userName,String password){
        UsersEntity user = new UsersEntity();
        user.setUserName(userName);
        user.setPassword(password);
        return repository.save(user);
    }
    private CheckListsEntity saveCheckListsEntity(UsersEntity user,String checkListName,LocalDate createdAt){
        CheckListsEntity list = new CheckListsEntity();
        list.setCheckListName(checkListName);
        list.setCreatedAt(createdAt);
        list.setUserEntity(user);
        return Crepository.save(list);
    }
    private ItemsEntity saveItemsEntity(CheckListsEntity list,String itemName,boolean isChecked){
        ItemsEntity items = new ItemsEntity();
        items.setItemName(itemName);
        items.setIsChecked(isChecked);
        items.setCheckListsEntity(list);
        return Irepository.save(items);
    }
}
