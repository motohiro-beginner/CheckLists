package com.example.demo.Repository;

import com.example.demo.Entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OneCheckListUserRepository extends JpaRepository<UsersEntity,Integer> {
    //該当するcheckListIdかつ該当するuserNameの列を取り出すためのメソッド
    @Query("""
    SELECT COUNT(*)
    FROM UsersEntity u
    JOIN u.checkLists c
    WHERE c.checkListId = :checkListId
    AND u.userName = :userName
""")
    Integer existsByCheckListIdAndUserName(@Param("checkListId") Integer checkListId,@Param("userName") String userName);
    UsersEntity findByUserName(String userName);
}
