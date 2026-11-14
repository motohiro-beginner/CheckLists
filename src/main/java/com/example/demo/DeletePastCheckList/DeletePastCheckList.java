package com.example.demo.DeletePastCheckList;

import com.example.demo.Service.DeletePastCheckListService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DeletePastCheckList {
    DeletePastCheckListService service;
    public DeletePastCheckList(DeletePastCheckListService service){
        this.service = service;
    }
    @Scheduled(cron = "0 0 0 * * *")
    public void deletePastCheckList(){

    }
}
