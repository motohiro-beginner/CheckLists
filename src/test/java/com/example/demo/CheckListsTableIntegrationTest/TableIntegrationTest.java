package com.example.demo.CheckListsTableIntegrationTest;

import com.example.demo.Entity.TableCheckListsEntity;
import com.example.demo.Entity.TableCheckListsItemsEntity;
import com.example.demo.Entity.TableUserEntity;
import com.example.demo.Repository.TableCheckListsRepository;
import com.example.demo.Repository.TableItemsRepository;
import com.example.demo.Repository.TableRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class TableIntegrationTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    private TableRepository uRepository;
    @Autowired
    private TableCheckListsRepository cRepository;
    @Autowired
    private TableItemsRepository iRepository;
    @Autowired
    private EntityManager entityManager;
    @Test
    void 問題なく実行できた場合() throws Exception{

    }
    //テスト用DBに値を入れるためのメソッド テストそれぞれで毎回書くのが面倒なのでここでメソッドにしている。
    private List<Integer> setRepository(){
        //チェックリストIdと項目Idが必要になるため、someIdにidを入れて戻り値として返す。
        List<Integer> someId = new ArrayList<>();
        TableUserEntity user = new TableUserEntity();
        user.setUserName("abcdefg");
        user.setPassword("qwerty");
        uRepository.save(user);
        TableCheckListsEntity checkList = new TableCheckListsEntity();
        checkList.setCheckListsName("買い物");
        checkList.setCreatedAt(LocalDate.of(2026,11,1));
        checkList.setUserEntity(user);
        TableCheckListsEntity savedCheckList = cRepository.save(checkList);
        TableCheckListsItemsEntity item = new TableCheckListsItemsEntity();
        item.setItemName("りんご");
        item.setIsChecked(true);
        item.setCheckListsEntity(checkList);
        TableCheckListsItemsEntity item2 = iRepository.save(item);
    }
}
