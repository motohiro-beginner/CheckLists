package com.example.demo.Integration;

import com.example.demo.Entity.NewRegistrationEntity;
import com.example.demo.Repository.NewRegistrationRepository;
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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class NewRegistrationTest {
    @Autowired
    private NewRegistrationRepository repository;
    @Autowired
    MockMvc mvc;
    @Autowired
    private EntityManager entityManager;
    @Test
    void 問題なく実行できた場合() throws Exception{
        setRepository();
        mvc.perform(post("/newRegistration")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                        "userName": "aaaaaa",
                        "password": "zxcvbn123"
                        }
                        """
                ))
                .andExpect(status().isOk());
        List<NewRegistrationEntity> entity = repository.findAll();
        assertTrue(
                entity.stream()
                        .anyMatch(e -> e.getUserName().equals("aaaaaa"))
        );
    }
    @Test
    void ユーザー名が既に使われていた場合() throws Exception{
        setRepository();
        MvcResult result = mvc.perform(post("/newRegistration")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "userName": "abcdefg",
                                "password": "zxcvbn123"
                                }
                                """
                        ))
                .andExpect(status().isBadRequest())
                .andReturn();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                        [
                        "ユーザー名は既に他の人に使われています。"
                        ]
                        """
                ,response
                , JSONCompareMode.STRICT
        );
    }
    @Test
    void ユーザー名及びパスワードが登録できないものだった場合() throws Exception{
        setRepository();
        MvcResult result = mvc.perform(post("/newRegistration")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                {
                                "userName": "あ",
                                "password": "z"
                                }
                                """
                        ))
                .andExpect(status().isBadRequest())
                .andReturn();
        String response = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        JSONAssert.assertEquals(
                """
                        [
                        "ユーザーIDは半角英数字のみです。",
                        "パスワードは8～20文字の半角英数字で、英字と数字をそれぞれ１文字以上含んでください。"
                        ]
                        """
                ,response
                , JSONCompareMode.STRICT
        );
    }
    private void setRepository(){
        NewRegistrationEntity user = new NewRegistrationEntity();
        user.setPassword("qwerty123");
        user.setUserName("abcdefg");
        repository.save(user);
    }
}
