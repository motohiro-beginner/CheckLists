package com.example.demo.Entity;

import jakarta.persistence.*;
import org.apache.logging.log4j.message.AsynchronouslyFormattable;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "check_lists")
public class DeletePastCheckListEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer checkListId;
    @Column(name = "check_lists_name",nullable = false,unique = false)
    private String checkListName;
    @Column(name = "created_at",nullable = false)
    private LocalDate createdAt;
    @OneToMany(mappedBy = "checkList")
    private List<DeletePastItemEntity> items;
    public Integer getCheckListId(){
        return checkListId;
    }
    public void setCheckListId(Integer checkListId){
        this.checkListId = checkListId;
    }
    public String getCheckListName(){
        return checkListName;
    }
    public void setCheckListName(String checkListName){
        this.checkListName = checkListName;
    }
    public LocalDate getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDate createdAt){
        this.createdAt = createdAt;
    }
}