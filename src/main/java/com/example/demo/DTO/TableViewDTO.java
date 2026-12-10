package com.example.demo.DTO;

import java.util.List;

//Serviceクラスにチェックリストのデータを渡すために用意するDTO
public class TableViewDTO {
    private final String checkListId;
    private final String checkListName;
    private final List<TableItemsViewDTO> items;
    private final String createdAt;
    public TableViewDTO(String checkListId,String checkListName,List<TableItemsViewDTO> items,String createdAt){
        this.checkListId = checkListId;
        this.checkListName = checkListName;
        this.items = List.copyOf(items);
        this.createdAt = createdAt;
    }
    public String getCheckListId(){
        return checkListId;
    }
    public String getCheckListName(){
        return checkListName;
    }
    public List<TableItemsViewDTO> getItems(){
        return items;
    }
    public String getCreatedAt(){
        return createdAt;
    }
}
