package com.example.demo.Integration;

import com.example.demo.Entity.UsersEntity;
import com.example.demo.Repository.LoginRepository;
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
import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class LoginIntegrationTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    private LoginRepository repository;
    @Autowired
    private EntityManager entityManager;
    @Test
    void 問題なく実行できた場合() throws Exception{
        setRepository();
        mvc.perform(post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "userName": "abcdefg",
                        "password": "qwerty"
                        }
                        """))
                .andExpect(status().isOk());
        entityManager.flush();
        entityManager.clear();
    }
    @Test
    void ユーザー名とパスワードが空白だった場合() throws Exception{
        setRepository();
        MvcResult result = mvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                        "userName": "",
                        "password": ""
                        }
                        """))
                .andExpect(status().isBadRequest())
                .andReturn();
        entityManager.flush();
        entityManager.clear();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                    [
                        "ユーザーIDを入力してください。",
                        "パスワードを入力してください。"
                    ]
                """,
                response,
                JSONCompareMode.STRICT
        );

    }
    @Test
    void ログイン名またはパスワードが違った場合() throws Exception{
        setRepository();
        MvcResult result = mvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                        "userName": "aaaaaa",
                        "password": "bbbbbb"
                        }
                        """))
                .andExpect(status().isBadRequest())
                        .andReturn();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                    [
                        "ユーザー名またはパスワードが違います。"
                    ]
                """,
                response,
                JSONCompareMode.STRICT
        );
        entityManager.flush();
        entityManager.clear();
    }
    private void setRepository(){
        UsersEntity user = new UsersEntity();
        user.setUserName("abcdefg");
        user.setPassword("qwerty");
        repository.save(user);
    }
}
