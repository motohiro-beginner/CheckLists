package com.example.demo.Repository;

import com.example.demo.Entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AddUserRepository extends JpaRepository<UsersEntity,Integer> {
    UsersEntity findByUserName(@Param("userName") String userName);
}
