package com.example.demo.Repository;

import com.example.demo.DTO.OneCheckListDTO;
import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class OneCheckListRepositoryTest {
    @Autowired
    OneCheckListRepository repository;
    @Autowired
    OneCheckListItemsRepository iRepository;
    @Test
    void findOneCheckListのテスト(){
        CheckListsEntity checkList = createCheckListsEntity("買い物",LocalDate.of(2026,1,1));
        repository.save(checkList);
        iRepository.save(createItemsEntity(checkList,"りんご",true));
        iRepository.save(createItemsEntity(checkList,"みかん",false));
        CheckListsEntity checkList2 = createCheckListsEntity("勉強",LocalDate.of(2026,1,2));
        repository.save(checkList2);
        iRepository.save(createItemsEntity(checkList2,"国語",true));
        iRepository.save(createItemsEntity(checkList2,"数学",false));
        List<OneCheckListDTO> result = repository.findOneCheckList(checkList.getCheckListId());
        assertCheck(result.get(0),checkList.getCheckListId(),"買い物","りんご",true,LocalDate.of(2026,1,1));
        assertCheck(result.get(1),checkList.getCheckListId(),"買い物","みかん",false,LocalDate.of(2026,1,1));
    }
    @Test
    void findOneCheckListで戻り値がnullの場合(){
        CheckListsEntity checkList = createCheckListsEntity("買い物",LocalDate.of(2026,1,1));
        repository.save(checkList);
        iRepository.save(createItemsEntity(checkList,"りんご",true));
        iRepository.save(createItemsEntity(checkList,"みかん",false));
        CheckListsEntity checkList2 = createCheckListsEntity("勉強",LocalDate.of(2026,1,2));
        repository.save(checkList2);
        iRepository.save(createItemsEntity(checkList2,"国語",true));
        iRepository.save(createItemsEntity(checkList2,"数学",false));
        List<OneCheckListDTO> result = repository.findOneCheckList(5);
        assertEquals(List.of(),result);
    }
    @Test
    void deleteBycheckListIdのテスト(){
        CheckListsEntity checkList = createCheckListsEntity("買い物",LocalDate.of(2026,1,1));
        repository.save(checkList);
        iRepository.save(createItemsEntity(checkList,"りんご",true));
        iRepository.save(createItemsEntity(checkList,"みかん",false));
        CheckListsEntity checkList2 = createCheckListsEntity("勉強",LocalDate.of(2026,1,2));
        repository.save(checkList2);
        iRepository.save(createItemsEntity(checkList2,"国語",true));
        iRepository.save(createItemsEntity(checkList2,"数学",false));
        Integer result = repository.deleteByCheckListId(checkList2.getCheckListId());
        assertEquals(1,result);
    }
    private CheckListsEntity createCheckListsEntity(String checkListName, LocalDate createdAt){
        CheckListsEntity checkList = new CheckListsEntity();
        checkList.setCheckListName(checkListName);
        checkList.setCreatedAt(createdAt);
        return checkList;
    }
    private ItemsEntity createItemsEntity(CheckListsEntity checkList,String itemName,boolean isChecked){
        ItemsEntity items = new ItemsEntity();
        items.setCheckList(checkList);
        items.setItemName(itemName);
        items.setIsChecked(isChecked);
        return items;
    }
    private void assertCheck(OneCheckListDTO result,Integer checkListId,String checkListName,String itemName,boolean isChecked,LocalDate createdAt){
        assertEquals(checkListId,result.getCheckListId());
        assertEquals(checkListName,result.getCheckListName());
        assertEquals(itemName,result.getItemName());
        assertEquals(isChecked,result.getIsChecked());
        assertEquals(createdAt,result.getCreatedAt());
    }
}
