package com.example.demo.CheckListsTableIntegrationTest;

import com.example.demo.Entity.CheckListsEntity;
import com.example.demo.Entity.ItemsEntity;
import com.example.demo.Entity.UsersEntity;
import com.example.demo.Repository.TableCheckListsRepository;
import com.example.demo.Repository.TableItemsRepository;
import com.example.demo.Repository.TableRepository;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class SearchIntegrationTest {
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
    void 検索のときにチェックリスト名日付を指定していなかった場合() throws Exception{
        List<Integer> someId = setRepository();
        MvcResult result = mvc.perform(post("/search")
                .sessionAttr("userName","abcdefg")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                        "searchName": "",
                        "yearSearch": "",
                        "monthSearch": "",
                        "daySearch": ""
                        }
                        """
                ))
                .andExpect(status().isOk())
                .andReturn();
        entityManager.flush();
        entityManager.clear();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                [
                    {
                        "checkListId": "%s",
                        "checkListName": "勉強",
                        "items": [
                            {
                            "itemId": "%s",
                            "itemName": "国語",
                            "isChecked": true
                            },
                            {
                            "itemId": "%s",
                            "itemName": "数学",
                            "isChecked": false
                            }
                        ],
                        "createdAt": "2026/12/02"
                    },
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
                        "createdAt": "2026/12/01"
                    }
                ]
                """.formatted(
                        someId.get(1),
                        someId.get(4),
                        someId.get(5),
                        someId.get(0),
                        someId.get(2),
                        someId.get(3)
                ),
                response,
                JSONCompareMode.STRICT
        );
    }
    @Test
    void チェックリスト名のみを指定していた場合() throws Exception{
        List<Integer> someId = setRepository();
        MvcResult result = mvc.perform(post("/search")
                        .sessionAttr("userName","abcdefg")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "searchName": "買い物",
                                "yearSearch": "",
                                "monthSearch": "",
                                "daySearch": ""
                                }
                                """
                        ))
                .andExpect(status().isOk())
                .andReturn();
        entityManager.flush();
        entityManager.clear();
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
                        "createdAt": "2026/12/01"
                    }
                ]
                """.formatted(
                        someId.get(0),
                        someId.get(2),
                        someId.get(3)
                ),
                response,
                JSONCompareMode.STRICT
        );
    }
    @Test
    void 日付のみを指定していた場合() throws Exception{
        List<Integer> someId = setRepository();
        MvcResult result = mvc.perform(post("/search")
                        .sessionAttr("userName","abcdefg")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "searchName": "",
                                "yearSearch": "2026",
                                "monthSearch": "12",
                                "daySearch": "02"
                                }
                                """
                        ))
                .andExpect(status().isOk())
                .andReturn();
        entityManager.flush();
        entityManager.clear();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                [
                    {
                        "checkListId": "%s",
                        "checkListName": "勉強",
                        "items": [
                            {
                            "itemId": "%s",
                            "itemName": "国語",
                            "isChecked": true
                            },
                            {
                            "itemId": "%s",
                            "itemName": "数学",
                            "isChecked": false
                            }
                        ],
                        "createdAt": "2026/12/02"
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
    void セッション情報がなかった場合() throws Exception{
        List<Integer> someId = setRepository();
        mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "searchName": "",
                                "yearSearch": "",
                                "monthSearch": "",
                                "daySearch": ""
                                }
                                """
                        ))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("ユーザー名が消失したためログイン画面に戻りました。"));
        entityManager.flush();
        entityManager.clear();
    }
    @Test
    void 実在しない日付が入力されていた場合() throws Exception{
        List<Integer> someId = setRepository();
        mvc.perform(post("/search")
                        .sessionAttr("userName","abcdefg")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "searchName": "",
                                "yearSearch": "2026",
                                "monthSearch": "11",
                                "daySearch": "31"
                                }
                                """
                        ))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("実在しない日付が入力されています。"));
        entityManager.flush();
        entityManager.clear();
    }
    @Test
    void 過去の日付が入力されていた場合() throws Exception{
        List<Integer> someId = setRepository();
        mvc.perform(post("/search")
                        .sessionAttr("userName","abcdefg")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "searchName": "",
                                "yearSearch": "2026",
                                "monthSearch": "01",
                                "daySearch": "01"
                                }
                                """
                        ))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("チェックリストに入力する日付に過去の日付を入力しないでください。"));
        entityManager.flush();
        entityManager.clear();
    }
    //テスト用DBに値を入れるためのメソッド テストそれぞれで毎回書くのが面倒なのでここでメソッドにしている。
    private List<Integer> setRepository(){
        //チェックリストIdと項目Idが必要になるため、someIdにidを入れて戻り値として返す。
        List<Integer> someId = new ArrayList<>();
        UsersEntity user = new UsersEntity();

        user.setUserName("abcdefg");
        user.setPassword("qwerty");
        uRepository.save(user);

        CheckListsEntity checkList = new CheckListsEntity();
        checkList.setCheckListName("買い物");
        checkList.setCreatedAt(LocalDate.of(2026,12,1));
        checkList.setUserEntity(user);
        CheckListsEntity savedCheckList = cRepository.save(checkList);

        CheckListsEntity checkList2 = new CheckListsEntity();
        checkList2.setCheckListName("勉強");
        checkList2.setCreatedAt(LocalDate.of(2026,12,2));
        checkList2.setUserEntity(user);
        CheckListsEntity savedCheckList2 = cRepository.save(checkList2);

        ItemsEntity item = new ItemsEntity();
        item.setItemName("りんご");
        item.setIsChecked(true);
        item.setCheckListsEntity(checkList);
        ItemsEntity savedItem = iRepository.save(item);

        ItemsEntity item2 = new ItemsEntity();
        item2.setItemName("いちご");
        item2.setIsChecked(false);
        item2.setCheckListsEntity(checkList);
        ItemsEntity savedItem2 = iRepository.save(item2);

        ItemsEntity item3 = new ItemsEntity();
        item3.setItemName("国語");
        item3.setIsChecked(true);
        item3.setCheckListsEntity(checkList2);
        ItemsEntity savedItem3 = iRepository.save(item3);

        ItemsEntity item4 = new ItemsEntity();
        item4.setItemName("数学");
        item4.setIsChecked(false);
        item4.setCheckListsEntity(checkList2);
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
