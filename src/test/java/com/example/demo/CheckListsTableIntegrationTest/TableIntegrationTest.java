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
import org.skyscreamer.jsonassert.JSONAssert;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
    void チェックリスト名年月日が指定されていた場合() throws Exception{
        List<Integer> someId = setRepository();
        MvcResult result = mvc.perform(post("/Table")
                .sessionAttr("userName","abcdefg")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""))
                .andExpect(status().isOk())
                .andReturn();
        entityManager.flush();
        entityManager.flush();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                        """
        );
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

        TableCheckListsEntity checkList2 = new TableCheckListsEntity();
        checkList.setCheckListsName("勉強");
        checkList.setCreatedAt(LocalDate.of(2026,11,2));
        checkList.setUserEntity(user);
        TableCheckListsEntity savedCheckList2 = cRepository.save(checkList2);

        TableCheckListsItemsEntity item = new TableCheckListsItemsEntity();
        item.setItemName("りんご");
        item.setIsChecked(true);
        item.setCheckListsEntity(checkList);
        TableCheckListsItemsEntity savedItem = iRepository.save(item);

        TableCheckListsItemsEntity item2 = new TableCheckListsItemsEntity();
        item2.setItemName("いちご");
        item2.setIsChecked(false);
        item2.setCheckListsEntity(checkList);
        TableCheckListsItemsEntity savedItem2 = iRepository.save(item2);

        TableCheckListsItemsEntity item3 = iRepository.save(item);
        item3.setItemName("国語");
        item3.setIsChecked(true);
        item3.setCheckListsEntity(checkList2);
        TableCheckListsItemsEntity savedItem3 = iRepository.save(item3);

        TableCheckListsItemsEntity item4 = iRepository.save(item);
        item4.setItemName("数学");
        item4.setIsChecked(false);
        item4.setCheckListsEntity(checkList2);
        TableCheckListsItemsEntity savedItem4 = iRepository.save(item4);

        someId.add(savedCheckList.getCheckListsId());
        someId.add(savedCheckList2.getCheckListsId());
        someId.add(savedItem.getItemId());
        someId.add(savedItem2.getItemId());
        someId.add(savedItem3.getItemId());
        someId.add(savedItem4.getItemId());
        return someId;
    }
}
