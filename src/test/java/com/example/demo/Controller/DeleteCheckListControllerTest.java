package com.example.demo.Controller;

import com.example.demo.Service.DeleteCheckListService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DeleteCheckListController.class)
public class DeleteCheckListControllerTest {
    @Autowired
    MockMvc mvc;
    @MockBean
    DeleteCheckListService service;
    @Test
    void 問題なく実行できた場合() throws Exception{
        mvc.perform(post("/deleteCheckList")
                .sessionAttr("userName","abcdefg")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "checkListsId": "1"
                        }
                        """))
                .andExpect(status().isOk());
        verify(service).deleteCheckList("1","abcdefg");
    }
    @Test
    void ユーザー名が消失した場合() throws Exception{
        mvc.perform(post("/deleteCheckList")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                        "checkListsId": "1"
                        }
                        """))
                .andExpect(status().isUnauthorized());
    }
    @Test
    void 例外が発生した場合() throws Exception{
        doThrow(new RuntimeException("削除処理に失敗しました。"){})
                .when(service).deleteCheckList("1","abcdefg");
        mvc.perform(post("/deleteCheckList")
                        .sessionAttr("userName","abcdefg")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                        "checkListsId": "1"
                        }
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("削除処理に失敗しました。"));
    }
}
