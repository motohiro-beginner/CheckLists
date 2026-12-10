package com.example.demo.DTO;

import java.time.LocalDate;

public class TableDTO {
    private final Integer checkListId;
    private final String checkListName;
    private final Integer itemId;
    private final String itemName;
    private final boolean isChecked;
    private final LocalDate createdAt;
    public TableDTO(Integer checkListId,String checkListName,Integer itemId,String itemName,boolean isChecked,LocalDate createdAt){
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
