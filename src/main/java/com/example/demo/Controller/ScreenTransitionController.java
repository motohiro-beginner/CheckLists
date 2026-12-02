package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class ScreenTransitionController {
    //test.htmlはテストをする際に仮の画面遷移先として用意したhtmlファイル
    @GetMapping("screenTest")
    public String screenTest(){
        return "test";
    }
    //home画面に遷移
    @GetMapping("/homeTransition")
    public String homeTransition(){
        return "home";
    }
    //login画面に遷移
    @GetMapping("/loginTransition")
    public String loginTransition() {
        return "Login";
    }
    //セッション情報がなくなったときにログイン画面に戻るためのメソッド
    @PostMapping("/logOut")
    public ResponseEntity<?> logOut(HttpSession session){
        session.invalidate();
        return ResponseEntity.ok().build();
    }
    //newRegistration画面に遷移
    @GetMapping("/newRegistrationTransition")
    public String newRegistrationTransition() {
        return "newRegistration";
    }
    //table画面に遷移
    @GetMapping("/tableTransition")
    public String tableTransition() {
        return "table";
    }
    //changeCheckList画面に遷移,idを受け取って特定のチェックリストを表示するために{id}がある。
    @GetMapping("/changeCheckList/{id}")
    public String changeCheckList(){
        return "changeCheckList";
    }
    //addCheckList画面に遷移
    @GetMapping("/addCheckList")
    public String addCheckList(){
        return "addCheckList";
    }
}
