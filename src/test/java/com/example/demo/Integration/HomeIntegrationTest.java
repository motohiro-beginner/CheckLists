package com.example.demo.Integration;

import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import com.example.demo.Entity.UsersEntity;
import com.example.demo.Repository.HomeCheckListsRepository;
import com.example.demo.Repository.HomeItemsRepository;
import com.example.demo.Repository.HomeRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class HomeIntegrationTest {
    @Autowired
    MockMvc MockMvc;
    @Autowired
    HomeRepository repository;
    @Autowired
    HomeCheckListsRepository cRepository;
    @Autowired
    HomeItemsRepository iRepository;
    @Autowired
    EntityManager entityManager;
    @Test
    void 問題なく実行できた場合() throws Exception{
        List<Integer> someId = setRepository();
        MvcResult result = MockMvc.perform(post("/home")
                .sessionAttr("userName","abcdefg")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        entityManager.flush();
        entityManager.clear();
        LocalDate nowDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String formattedDate = nowDate.format(formatter);
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                [
                    {
                        "checkListId": "%s",
                        "checkListName": "買い物",
                        "items": [
                            {
                            "itemId": "%s",
                            "itemName": "りんご",
                            "isChecked": true
                            },
                            {
                            "itemId": "%s",
                            "itemName": "いちご",
                            "isChecked": false
                            }
                        ],
                        "createdAt": "%s"
                    }
                ]
                """.formatted(
                        someId.get(0),
                        someId.get(2),
                        someId.get(3),
                        formattedDate
                ),
                response,
                JSONCompareMode.STRICT
        );
    }
    /*
    @Test
    void 該当するチェックリストがなかった場合() throws Exception{
        List<Integer> someId = setRepository();
        MockMvc.perform(post("/home")
                .sessionAttr("userName","abcdefg")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
        entityManager.flush();
        entityManager.clear();
    }
    @Test
    void ユーザー名が消失した場合() throws Exception{
        List<Integer> someId = setRepository();
        MockMvc.perform(post("/home")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
        entityManager.flush();
        entityManager.clear();
    }
    @Test
    void テストDBの中を確認(){
        List<UsersEntity> u = repository.findAll();
        List<CheckListsEntity> c = cRepository.findAll();
        List<ItemsEntity> i = iRepository.findAll();
        assertTrue(u.isEmpty());
        assertTrue(c.isEmpty());
        assertTrue(i.isEmpty());
    }
     */
    //テスト用DBに値を入れるためのメソッド テストそれぞれで毎回書くのが面倒なのでここでメソッドにしている。
    private List<Integer> setRepository(){
        List<Integer> someId = new ArrayList<>();

        UsersEntity user = new UsersEntity();
        user.setUserName("abcdefg");
        user.setPassword("qwerty");
        repository.save(user);

        CheckListsEntity checkList = new CheckListsEntity();
        checkList.setCheckListName("買い物");
        LocalDate nowDate = LocalDate.now();
        //LocalDate nowDate = LocalDate.of(2030,1,1);
        checkList.setCreatedAt(nowDate);
        checkList.setUser(user);
        CheckListsEntity savedCheckList = cRepository.save(checkList);

        CheckListsEntity checkList2 = new CheckListsEntity();
        checkList2.setCheckListName("勉強");
        checkList2.setCreatedAt(LocalDate.of(2030,1,1));
        checkList2.setUser(user);
        CheckListsEntity savedCheckList2 = cRepository.save(checkList2);

        ItemsEntity item = new ItemsEntity();
        item.setItemName("りんご");
        item.setIsChecked(true);
        item.setCheckList(checkList);
        ItemsEntity savedItem = iRepository.save(item);

        ItemsEntity item2 = new ItemsEntity();
        item2.setItemName("いちご");
        item2.setIsChecked(false);
        item2.setCheckList(checkList);
        ItemsEntity savedItem2 = iRepository.save(item2);

        ItemsEntity item3 = new ItemsEntity();
        item3.setItemName("国語");
        item3.setIsChecked(true);
        item3.setCheckList(checkList2);
        ItemsEntity savedItem3 = iRepository.save(item3);

        ItemsEntity item4 = new ItemsEntity();
        item4.setItemName("数学");
        item4.setIsChecked(false);
        item4.setCheckList(checkList2);
        ItemsEntity savedItem4 = iRepository.save(item4);

        someId.add(savedCheckList.getCheckListId());
        someId.add(savedCheckList2.getCheckListId());
        someId.add(savedItem.getItemId());
        someId.add(savedItem2.getItemId());
        someId.add(savedItem3.getItemId());
        someId.add(savedItem4.getItemId());
        return someId;
    }
}
