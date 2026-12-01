package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class ScreenTransitionController {
    @GetMapping("/homeTransition")
    public String homeTransition(){
        return "home";
    }
    @GetMapping("/loginTransition")
    public String loginTransition() {
        return "Login";
    }
    @PostMapping("/logOut")
    public ResponseEntity<?> logOut(HttpSession session){
        session.invalidate();
        return ResponseEntity.ok().build();
    }
    @GetMapping("/newRegistrationTransition")
    public String newRegistrationTransition() {
        return "newRegistration";
    }
    @GetMapping("/tableTransition")
    public String tableTransition() {
        return "table";
    }
}
