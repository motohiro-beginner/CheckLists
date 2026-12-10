package com.example.demo.Repository;

import com.example.demo.Entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<UsersEntity,Integer> {
    boolean existsByUserNameAndPassword(String userName,String password);
}
