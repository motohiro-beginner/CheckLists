package com.example.demo.Service;

import com.example.demo.DTO.NewItemsDTO;
import com.example.demo.DTO.SaveCheckListDTO;
import com.example.demo.DTO.SaveItemsDTO;
import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import com.example.demo.Entity.UsersEntity;
import com.example.demo.Repository.OneCheckListItemsRepository;
import com.example.demo.Repository.OneCheckListRepository;
import com.example.demo.Repository.OneCheckListUserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SaveCheckListServiceTest {
    @Mock
    OneCheckListUserRepository uRepository;
    @Mock
    OneCheckListRepository repository;
    @Mock
    OneCheckListItemsRepository iRepository;
    @InjectMocks
    SaveCheckListService service;
    @Test
    void 問題なくこうしんできたばあい(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(itemDTO,"1","リンゴ",true);
        createItemsDTO(itemDTO,"2","みかん",false);
        List<NewItemsDTO> newItems = new ArrayList<>();
        createNewItemsDTO(newItems,"いちご",true);
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItems,
                "2030",
                "01",
                "01"
        );
        ArgumentCaptor<CheckListsEntity> captor =
                ArgumentCaptor.forClass(CheckListsEntity.class);
        ArgumentCaptor<ItemsEntity> captor2 =
                ArgumentCaptor.forClass(ItemsEntity.class);
        ArgumentCaptor<Integer> captor3 =
                ArgumentCaptor.forClass(Integer.class);
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        when(iRepository.existsByItemIdAndcheckListId(any(),any()))
                .thenReturn(1);
        when(iRepository.findItemIdByCheckListId(1))
                .thenReturn(List.of(1,2,3,4));
        UsersEntity u = new UsersEntity();
        createUsersEntity(u,1,"abcdefg","qwerty12");
        CheckListsEntity c = new CheckListsEntity();
        createEntity(c,1,"買い物1",LocalDate.of(2026,12,31),u);
        ItemsEntity i = new ItemsEntity();
        ItemsEntity i2 = new ItemsEntity();
        //こちらのデータは一つ前(更新前のデータ)
        createItemsEntity(i,1,"リンゴ",false,c);
        createItemsEntity(i2,2,"みかん",true,c);
        when(repository.findById(1))
                .thenReturn(Optional.of(c));
        when(iRepository.findById(1))
                .thenReturn(Optional.of(i));
        when(iRepository.findById(2))
                .thenReturn(Optional.of(i2));
        service.updateColumns("abcdefg",dto);
        verify(repository).save(captor.capture());
        verify(iRepository,times(3)).save(captor2.capture());
        verify(iRepository,times(2)).deleteItemsByItemId(captor3.capture());
        entityCheck(
                captor.getValue(),
                1,
                "買い物1",
                LocalDate.of(2030,1,1)
        );
        List<ItemsEntity> values = captor2.getAllValues();
        entityCheck2(
                values.get(0),
                1,
                "リンゴ",
                true
        );
        entityCheck2(values.get(1),
                2,
                "みかん",
                false
        );
        entityCheck3(values.get(2),
                "いちご",
                true);
        List<Integer> someItemId = captor3.getAllValues();
        entityCheck4(someItemId,List.of(3,4));
    }
    @Test
    void 例外が発生した場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(
                itemDTO,
                "1",
                "リンゴ",
                true
        );
        createItemsDTO(
                itemDTO,
                "2",
                "みかん",
                false
        );
        List<NewItemsDTO> newItemDTO = new ArrayList<>();
        createNewItemsDTO(
                newItemDTO,
                "いちご",
                true
        );
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItemDTO,
                "2026",
                "11",
                "01"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        when(iRepository.existsByItemIdAndcheckListId(any(),any()))
                .thenReturn(1);
        doThrow(new DataAccessException("DBエラー"){})
                .when(repository)
                .save(
                        argThat(entity ->
                                entity.getCheckListId() == 1 &&
                                entity.getCheckListName().equals("買い物") &&
                                entity.getCreatedAt().equals(LocalDate.of(2026,11,1)))
                );
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"データの保存に失敗しました。");
    }
    //このテストは行わない。SaveCheckListServiceではチェックリスト名の文字数をチェックしていない。
    @Test
    void チェックリスト名が50文字を超えていた場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(itemDTO,"1","リンゴ",true);
        createItemsDTO(itemDTO,"2","みかん",false);
        List<NewItemsDTO> newItems = new ArrayList<>();
        createNewItemsDTO(newItems,"いちご",true);
        createDTO(
                dto,
                "1",
                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",
                itemDTO,
                newItems,
                "2026",
                "11",
                "1"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"チェックリスト名は50文字以内にしてください。");
    }
    //このテストは行わない。SaveCheckListServiceでは項目名の文字数をチェックしていない。
    @Test
    void 項目名が50文字を超えていた場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(itemDTO,"1","aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",true);
        createItemsDTO(itemDTO,"2","みかん",false);
        List<NewItemsDTO> newItems = new ArrayList<>();
        createNewItemsDTO(newItems,"いちご",true);
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItems,
                "2026",
                "11",
                "1"
        );
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"項目名は50文字以内にしてください。");
    }
    @Test
    void 入力する日付が過去の日付だった場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(
                itemDTO,
                "1",
                "リンゴ",
                true
        );
        createItemsDTO(
                itemDTO,
                "2",
                "みかん",
                false
        );
        List<NewItemsDTO> newItemDTO = new ArrayList<>();
        createNewItemsDTO(
                newItemDTO,
                "いちご",
                true
        );
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItemDTO,
                "2026",
                "1",
                "1"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        when(iRepository.existsByItemIdAndcheckListId(any(),any()))
                .thenReturn(1);
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"チェックリストに入力する日付に過去の日付を入力しないでください。");
    }
    @Test
    void 入力された日付が実在しない日付だった場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(
                itemDTO,
                "1",
                "リンゴ",
                true
        );
        createItemsDTO(
                itemDTO,
                "2",
                "みかん",
                false
        );
        List<NewItemsDTO> newItemDTO = new ArrayList<>();
        createNewItemsDTO(
                newItemDTO,
                "いちご",
                true
        );
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItemDTO,
                "2026",
                "9",
                "31"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        when(iRepository.existsByItemIdAndcheckListId(any(),any()))
                .thenReturn(1);
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"実在しない日付が入力されています。");
    }
    @Test
    void 該当するチェックリストがなかった場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(
                itemDTO,
                "1",
                "リンゴ",
                true
        );
        createItemsDTO(
                itemDTO,
                "2",
                "みかん",
                false
        );
        List<NewItemsDTO> newItemDTO = new ArrayList<>();
        createNewItemsDTO(
                newItemDTO,
                "いちご",
                true
        );
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItemDTO,
                "2026",
                "11",
                "01"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(0);
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"参照するチェックリストにアクセスする権限がありません。チェックリストIDを改ざんしましたね?");
    }
    @Test
    void 該当する項目がなかった場合(){
        SaveCheckListDTO dto = new SaveCheckListDTO();
        List<SaveItemsDTO> itemDTO = new ArrayList<>();
        createItemsDTO(
                itemDTO,
                "1",
                "リンゴ",
                true
        );
        createItemsDTO(
                itemDTO,
                "2",
                "みかん",
                false
        );
        List<NewItemsDTO> newItemDTO = new ArrayList<>();
        createNewItemsDTO(
                newItemDTO,
                "いちご",
                true
        );
        createDTO(
                dto,
                "1",
                "買い物",
                itemDTO,
                newItemDTO,
                "2026",
                "11",
                "01"
        );
        when(uRepository.existsByCheckListIdAndUserName(1,"abcdefg"))
                .thenReturn(1);
        when(iRepository.existsByItemIdAndcheckListId(1,1))
                .thenReturn(0);
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.updateColumns("abcdefg",dto)
        );
        errorCheck(exception,"参照する項目にアクセスする権限がありません。項目IDを改ざんしましたね?");
    }
    private void createDTO(SaveCheckListDTO dto, String checkListId, String checkListName, List<SaveItemsDTO> items,List<NewItemsDTO> newItems,String year,String month,String day){
        dto.setCheckListId(checkListId);
        dto.setCheckListName(checkListName);
        dto.setItems(items);
        dto.setNewItems(newItems);
        dto.setYear(year);
        dto.setMonth(month);
        dto.setDay(day);
    }
    private void createItemsDTO(List<SaveItemsDTO> dto,String itemId,String itemName,boolean isChecked){
        SaveItemsDTO items = new SaveItemsDTO();
        items.setItemId(itemId);
        items.setItemName(itemName);
        items.setIsChecked(isChecked);
        dto.add(items);
    }
    private void createNewItemsDTO(List<NewItemsDTO> dto, String itemName, boolean isChecked){
        NewItemsDTO items = new NewItemsDTO();
        items.setItemName(itemName);
        items.setIsChecked(isChecked);
        dto.add(items);
    }
    //チェックリストをチェックする
    private void entityCheck(CheckListsEntity value, Integer checkListId, String checkListName,LocalDate createdAt){
        assertEquals(checkListId,value.getCheckListId());
        assertEquals(checkListName,value.getCheckListName());
        assertEquals(createdAt,value.getCreatedAt());
    }
    //通常の項目をチェックする
    private void entityCheck2(ItemsEntity value,Integer itemId,String itemName,boolean isChecked){
        assertEquals(itemId,value.getItemId());
        assertEquals(itemName,value.getItemName());
        assertEquals(isChecked,value.getIsChecked());
    }
    //項目IDがない項目(newItems)をチェックするために用意する
    private void entityCheck3(ItemsEntity value,String itemName,boolean isChecked){
        assertEquals(itemName,value.getItemName());
        assertEquals(isChecked,value.getIsChecked());
    }
    private void entityCheck4(List<Integer> someItemId,List<Integer> someCorrectItemId2){
        for(int i=0;i<someItemId.size();i++){
            assertEquals(someItemId.get(i),someCorrectItemId2.get(i));
        }
    }
    private void errorCheck(RuntimeException e,String message){
        assertEquals(message,e.getMessage());
    }
    private void createUsersEntity(UsersEntity u,Integer userId,String userName,String password){
        u.setUserId(userId);
        u.setUserName(userName);
        u.setPassword(password);
    }
    private void createEntity(CheckListsEntity c, Integer checkListId, String checkListName, LocalDate createdAt, UsersEntity users){
        c.setCheckListId(checkListId);
        c.setCheckListName(checkListName);
        c.setCreatedAt(createdAt);
        c.setUser(users);
    }
    private void createItemsEntity(ItemsEntity i,Integer itemId,String itemName,boolean isChecked,CheckListsEntity checkList){
        i.setItemId(itemId);
        i.setItemName(itemName);
        i.setIsChecked(isChecked);
        i.setCheckList(checkList);
    }
}
