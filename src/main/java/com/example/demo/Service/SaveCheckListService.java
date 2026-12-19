package com.example.demo.Service;

import com.example.demo.DTO.*;
import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import com.example.demo.Repository.OneCheckListItemsRepository;
import com.example.demo.Repository.OneCheckListRepository;
import com.example.demo.Repository.OneCheckListUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SaveCheckListService {
    private OneCheckListUserRepository uRepository;
    private OneCheckListRepository cRepository;
    private OneCheckListItemsRepository iRepository;
    public SaveCheckListService(OneCheckListUserRepository uRepository,OneCheckListRepository cRepository,OneCheckListItemsRepository iRepository){
        this.uRepository = uRepository;
        this.cRepository = cRepository;
        this.iRepository = iRepository;
    }
    /*updateColumnsはユーザーが変更したチェックリスト名、日付、項目名、チェックがついているか否かの情報をデータベースに更新するためのメソッドである。*/
    public void updateColumns(String userName,SaveCheckListDTO dto){
        try {
            if(uRepository.existsByCheckListIdAndUserName(Integer.parseInt(dto.getCheckListId()),userName) <= 0){
                throw new RuntimeException("参照するチェックリストにアクセスする権限がありません。チェックリストIDを改ざんしましたね?");
            }
            for (SaveItemsDTO item : dto.getItems()) {
                if(iRepository.existsByItemIdAndcheckListId(Integer.parseInt(item.getItemId()),Integer.parseInt(dto.getCheckListId())) <= 0){
                    throw new IllegalArgumentException("参照する項目にアクセスする権限がありません。項目IDを改ざんしましたね?");
                }
            }
            //チェックリスト本体を保存する。
            CheckListsEntity checkList = cRepository.findById(Integer.parseInt(dto.getCheckListId()))
                    .orElseThrow(() ->
                            new IllegalArgumentException("チェックリストがありません。"));
            /*テスト用コード
            System.out.println(dto.getCheckListId());
            System.out.println(dto.getCheckListName());
            System.out.println(dto.getItems());
            System.out.println(dto.getYear());
            System.out.println(dto.getMonth());
            System.out.println(dto.getDay());*/
            Integer checkListId = Integer.parseInt(dto.getCheckListId());
            checkList.setCheckListId(checkListId);
            checkList.setCheckListName(dto.getCheckListName());
            checkList.setUser(uRepository.findByUserName(userName));
            //DTOではStringで受け取った日付をLocalDateに変換する。
            Integer year = Integer.parseInt(dto.getYear());
            Integer month = Integer.parseInt(dto.getMonth());
            Integer day = Integer.parseInt(dto.getDay());
            //LocalDate.ofで実在する日付かどうかをチェックすることができる。
            LocalDate saveDate = LocalDate.of(year, month, day);
            LocalDate nowDate = LocalDate.now();
            if(saveDate.isBefore(nowDate)){
                throw new IllegalArgumentException("チェックリストに入力する日付に過去の日付を入力しないでください。");
            }
            checkList.setCreatedAt(saveDate);
            cRepository.save(checkList);
            if((dto.getItems().isEmpty()) && (dto.getNewItems().isEmpty())){
                throw new IllegalArgumentException("更新後のチェックリストに項目がありません。");
            }
            //チェックリストに含まれる各項目を保存する。
            for (SaveItemsDTO item : dto.getItems()) {
                Integer itemId = Integer.parseInt(item.getItemId());
                if(iRepository.existsByItemIdAndcheckListId(itemId,Integer.parseInt(dto.getCheckListId())) <= 0){
                    throw new IllegalArgumentException("参照する項目にアクセスする権限がありません。チェックリストIDを改ざんしましたね?");
                }
                //項目を取得してそこから変更する
                ItemsEntity oneItem = iRepository.findById(itemId)
                        .orElseThrow(() ->
                                new IllegalArgumentException("項目がありません。")
                        );
                oneItem.setItemId(itemId);
                oneItem.setItemName(item.getItemName());
                oneItem.setIsChecked(item.getIsChecked());
                iRepository.save(oneItem);
            }
            //新しく作成された項目を保存する
            for(NewItemsDTO item:dto.getNewItems()){
                ItemsEntity newItem = new ItemsEntity();
                newItem.setCheckList(checkList);
                newItem.setItemName(item.getItemName());
                newItem.setIsChecked(item.getIsChecked());
                iRepository.save(newItem);
            }
            //データベースに保存されているとある項目の情報が更新された項目の中に無かった場合、その項目を削除する。
            //具体的にはデータベースから取得したitemIdとdtoの中のitemIdを突き合わせる。
            List<ItemsEntity> oldItemsName = iRepository.findByCheckListId(Integer.parseInt(dto.getCheckListId()));
            List<Integer> someItemId = new ArrayList<>();
            for(SaveItemsDTO saveDTO:dto.getItems()){
                someItemId.add(Integer.parseInt(saveDTO.getItemId()));
            }
            for(NewItemsDTO saveDTO:dto.getNewItems()){

            }
            for(ItemsEntity oldItem:oldItemsName){
                if(!someItemId.contains(oldItem.)){
                    iRepository.deleteItemsByItemId(oldItem);
                }
            }
        }catch(DataAccessException e){
            //Serviceクラスの例外をControllerクラスに伝播する。
            throw new RuntimeException("データの保存に失敗しました。");
        }catch(IllegalArgumentException e){
            throw new RuntimeException(e.getMessage());
        }catch(DateTimeException e){
            throw new RuntimeException("実在しない日付が入力されています。");
        }
    }
}
