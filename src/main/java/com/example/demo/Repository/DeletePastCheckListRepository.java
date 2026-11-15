package com.example.demo.Repository;

import com.example.demo.Entity.DeletePastCheckListEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeletePastCheckListRepository extends JpaRepository<DeletePastCheckListEntity,Integer> {
    //このメソッドは日付が過去となっているチェックリストの列にロックを掛けるメソッドである。
    //createdAtは現在の日付である。
    //@Lockで削除処理中にユーザーが更新、削除をしないようにしている。
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT c
        FROM DeletePastCheckListEntity c
        WHERE c.createdAt < :createdAt
    """)
    List<Optional<DeletePastCheckListEntity>> findCheckListByCreatedAt(@Param("createdAt") LocalDate createdAt);
    //このメソッドで実際に削除する
    @Query("""
        DELETE FROM DeletePastCheckListEntity c
        WHERE c.createdAt = :c.createdAt
    """)
    Integer deleteCheckListByCreatedAt(@Param("createdAt") LocalDate createdAt);
}
