package com.example.demo.Service;

import com.example.demo.Repository.DeletePastCheckListRepository;
import com.example.demo.Repository.DeletePastItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DeletePastCheckListService {
    private DeletePastCheckListRepository cRepository;
    private DeletePastItemRepository iRepository;
    public DeletePastCheckListService(DeletePastCheckListRepository cRepository, DeletePastItemRepository iRepository){
        this.cRepository = cRepository;
        this.iRepository = iRepository;
    }
    //このメソッドは毎日の午前0時に過去の日付のチェックリスト及びその項目を削除するメソッドである。
    //DeletePastCheckListからこのメソッドが呼び出される。
    @Transactional
    public void DeletePastCheckList(){
        LocalDate now = LocalDate.now();
        //下の２つのコードはデータベースの列にロックをかけることが目的
        cRepository.findCheckListByCreatedAt(now);
        iRepository.findItemsByCreatedAt(now);

    }
}
