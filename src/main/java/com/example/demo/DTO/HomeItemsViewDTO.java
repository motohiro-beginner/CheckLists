package com.example.demo.DTO;

public class HomeItemsViewDTO {
    private final String itemId;
    private final String itemName;
    private final boolean isChecked;
    public HomeItemsViewDTO(String itemId,String itemName,boolean isChecked){
        this.itemId = itemId;
        this.itemName = itemName;
        this.isChecked = isChecked;
    }
    public String getItemId(){
        return itemId;
    }
    public String getItemName(){
        return itemName;
    }
    public boolean getIsChecked(){
        return isChecked;
    }
}
