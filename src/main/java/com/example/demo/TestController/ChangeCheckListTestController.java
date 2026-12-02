package com.example.demo.TestController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChangeCheckListTestController {
    //テストのため、特定の画面に遷移するためのメソッドを作成していた。同じurlのメソッドがTestLoginControllerにあるため、コメントアウトしている。
    /*
    @GetMapping("/test")
    public String oneCheckListTest(){
        return "oneCheckList";
    }
     */
}
