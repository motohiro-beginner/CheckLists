package com.example.demo.Controller;

import com.example.demo.DTO.TableSearchDTO;
import com.example.demo.DTO.TableViewDTO;
import com.example.demo.Service.SearchService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SearchController {
    private final SearchService service;
    public SearchController(SearchService service){
        this.service = service;
    }
    @PostMapping("/search")
    public ResponseEntity<?> search(
            @Valid @RequestBody TableSearchDTO dto,
            HttpSession session
    ){
        try {
            if ((session != null) && (session.getAttribute("userName") != null)) {
                if (service.existsBySearchedCheckLists((String) session.getAttribute("userName"), dto)) {
                    List<TableViewDTO> checkList = service.findSearchedCheckLists((String) session.getAttribute("userName"), dto);
                    return ResponseEntity.ok().body(checkList);
                } else {
                    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
                }
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("ユーザー名が消失したためログイン画面に戻りました。");
            }
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
