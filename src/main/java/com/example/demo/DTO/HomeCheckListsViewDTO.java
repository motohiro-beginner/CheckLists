package com.example.demo.DTO;

import  com.example.demo.DTO.HomeItemsViewDTO;
import java.time.LocalDateTime;
import java.util.List;
/*HomeCheckListsViewDTOはServiceクラスがControllerにDBで取り出した値を返すために作成したDTOである。
* このDTOをjavaScript側に返す。*/
public class HomeCheckListsViewDTO {
    private final String checkListId;
    private final String checkListName;
    private final List<HomeItemsViewDTO> items;
    private final String createdAt;
    public HomeCheckListsViewDTO(String checkListId,String checkListName,List<HomeItemsViewDTO> items,String createdAt){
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
    public List<HomeItemsViewDTO> getItems(){
        return items;
    }
    public String getCreatedAt(){
        return createdAt;
    }
}
