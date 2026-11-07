package com.example.demo.Integration;

import com.example.demo.DTO.HomeCheckListsDTO;
import com.example.demo.Entity.HomeCheckListsEntity;
import com.example.demo.Entity.HomeCheckListsItemsEntity;
import com.example.demo.Entity.HomeUserEntity;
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
import java.util.ArrayList;
import java.util.List;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;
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
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                [
                    {
                        "checkListsId": "%s",
                        "checkListsName": "勉強",
                        "items": [
                            {
                            "itemId": "%s",
                            "itemNames": "国語",
                            "isChecked": true
                            },
                            {
                            "itemId": "%s",
                            "itemNames": "数学",
                            "isChecked": false
                            }
                        ],
                        "createdAt": "2026/11/07"
                    }
                ]
                """.formatted(
                        someId.get(1),
                        someId.get(4),
                        someId.get(5)
                ),
                response,
                JSONCompareMode.STRICT
        );
    }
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
        List<HomeUserEntity> u = repository.findAll();
        List<HomeCheckListsEntity> c = cRepository.findAll();
        List<HomeCheckListsItemsEntity> i = iRepository.findAll();
        assertTrue(u.isEmpty());
        assertTrue(c.isEmpty());
        assertTrue(i.isEmpty());
    }
    //テスト用DBに値を入れるためのメソッド テストそれぞれで毎回書くのが面倒なのでここでメソッドにしている。
    private List<Integer> setRepository(){
        List<Integer> someId = new ArrayList<>();

        HomeUserEntity user = new HomeUserEntity();
        user.setUserName("abcdefg");
        user.setPassword("qwerty");
        repository.save(user);

        HomeCheckListsEntity checkList = new HomeCheckListsEntity();
        checkList.setCheckListsName("買い物");
        checkList.setCreatedAt(LocalDate.of(2026,12,1));
        checkList.setUserId(user);
        HomeCheckListsEntity savedCheckList = cRepository.save(checkList);

        HomeCheckListsEntity checkList2 = new HomeCheckListsEntity();
        checkList2.setCheckListsName("勉強");
        checkList2.setCreatedAt(LocalDate.of(2026,12,1));
        checkList2.setUserId(user);
        HomeCheckListsEntity savedCheckList2 = cRepository.save(checkList2);

        HomeCheckListsItemsEntity item = new HomeCheckListsItemsEntity();
        item.setItemName("りんご");
        item.setIsChecked(true);
        item.setCheckList(checkList);
        HomeCheckListsItemsEntity savedItem = iRepository.save(item);

        HomeCheckListsItemsEntity item2 = new HomeCheckListsItemsEntity();
        item2.setItemName("いちご");
        item2.setIsChecked(false);
        item2.setCheckList(checkList);
        HomeCheckListsItemsEntity savedItem2 = iRepository.save(item2);

        HomeCheckListsItemsEntity item3 = new HomeCheckListsItemsEntity();
        item3.setItemName("国語");
        item3.setIsChecked(true);
        item3.setCheckList(checkList2);
        HomeCheckListsItemsEntity savedItem3 = iRepository.save(item3);

        HomeCheckListsItemsEntity item4 = new HomeCheckListsItemsEntity();
        item4.setItemName("数学");
        item4.setIsChecked(false);
        item4.setCheckList(checkList2);
        HomeCheckListsItemsEntity savedItem4 = iRepository.save(item4);

        someId.add(savedCheckList.getCheckListsId());
        someId.add(savedCheckList2.getCheckListsId());
        someId.add(savedItem.getItemId());
        someId.add(savedItem2.getItemId());
        someId.add(savedItem3.getItemId());
        someId.add(savedItem4.getItemId());
        return someId;
    }
}
