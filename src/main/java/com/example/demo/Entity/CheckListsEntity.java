package com.example.demo.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

/*check_lists表は
* CREATE TABLE `check_lists` (
* check_lists_id int NOT NULL AUTO_INCREMENT,
* user_id int NOT NULL,
* check_lists_name varchar(50) NOT NULL,
* created_at datetime DEFAULT NULL,
* PRIMARY KEY (`check_lists_id`),
* KEY `user_id` (`user_id`),
* */
@Entity
@Table(name = "check_lists")
public class CheckListsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "check_lists_id")
    private Integer checkListId;
    @Column(name = "check_lists_name",nullable = false,unique = true)
    private String checkListName;
    @Column(name = "created_at",nullable = false)
    private LocalDate createdAt;
    public Integer getCheckListId(){
        return checkListId;
    }
    public void setCheckListId(Integer checkListId){
        this.checkListId = checkListId;
    }
    public UsersEntity getUser(){
        return user;
    }
    public void setUser(UsersEntity userId){
        this.user = userId;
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
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UsersEntity user;
    @OneToMany(mappedBy = "checkList")
    private List<ItemsEntity> items;
}
