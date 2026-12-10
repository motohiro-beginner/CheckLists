package com.example.demo.DTO;

import java.time.LocalDate;
/*HomeCheckListsDTOはHomeRepositoryに定義したメソッドが複数のデータを戻り値として返すために作成したDTOである。*/
public class HomeCheckListsDTO {
    private final Integer checkListId;
    private final String checkListName;
    private final Integer itemId;
    private final String itemName;
    private final boolean isChecked;
    private final LocalDate createdAt;
    public HomeCheckListsDTO(Integer checkListId,String checkListName, Integer itemId,String itemName, boolean isChecked, LocalDate createdAt){
        this.checkListId = checkListId;
        this.checkListName = checkListName;
        this.itemId = itemId;
        this.itemName = itemName;
        this.isChecked = isChecked;
        this.createdAt = createdAt;
    }
    public Integer getCheckListId(){
        return checkListId;
    }
    public String getCheckListName(){
        return checkListName;
    }
    public Integer getItemId(){
        return itemId;
    }
    public String getItemName(){
        return itemName;
    }
    public boolean getIsChecked(){
        return isChecked;
    }
    public LocalDate getCreatedAt(){
        return createdAt;
    }
}
