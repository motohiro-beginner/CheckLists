package com.example.demo.Repository;

import com.example.demo.DTO.DeletePastItemDTO;
import com.example.demo.Entity.DeletePastItemEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeletePastItemRepository extends JpaRepository<DeletePastItemEntity,Integer> {
    //このメソッドは日付が過去となっているチェックリストの項目の列にロックをかけるメソッドである。
    //createdAtは現在の日付である。
    //@Lockで削除処理中にユーザーが更新、削除、追加をしないようにしている。
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT i
        FROM DeletePastItemEntity i
        JOIN i.DeletePastCheckListEntity c
        WHERE c.createdAt < :createdAt
    """)
    Optional<List<DeletePastItemEntity>> findItemsByCreatedAt(@Param("createdAt") LocalDate createdAt);
    @Query("""
        DELETE FROM DeletePastItemEntity i
        WHERE i.createdAt = :i.createdAt
    """)
    Integer deleteCheckListByCreatedAt(@Param("createdAt") LocalDate createdAt);
}
