package com.example.demo.Service;

import com.example.demo.DTO.HomeCheckListsDTO;
import com.example.demo.DTO.HomeCheckListsViewDTO;
import com.example.demo.DTO.HomeItemsViewDTO;
import com.example.demo.Repository.HomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class HomeCheckListsService {
    private HomeRepository repository;
    public HomeCheckListsService(HomeRepository repository){
        this.repository = repository;
    }
    /*HomeCheckListsDTOの中にある変数は
    private final String checkListName;
    private final String itemName;
    private final boolean isChecked;
    private final LocalDateTime createdAt;
    である。
    HomeCheckListsViewDTOの中にある変数は
    private final String checkListName;
    private final List<String> itemName;
    private final List<Boolean> isChecked;
    private final String createdAt;
    である。*/
    //existsByUserNameAndCreatedAtは該当するユーザー名及び日付のチェックリストが存在するかどうかを確かめるメソッドである。
    public boolean existsByUserNameAndCreatedAt(String userName){
        LocalDate nowDate = LocalDate.now();
        if(repository.existsByUserNameAndCreatedAt(userName,nowDate)>0){
            return true;
        }else{
            return false;
        }
    }
    /*
    findAllCheckListsはList<HomeCheckListsDTO>からList<HomeCheckListViewDTO>に変換するメソッドである。
    なお、HomeCheckListsDTOはDBの行の値が格納されているのに対して、HomeCheckListViewDTOは
    各CheckListsごとの値が格納されている。*/
    public List<HomeCheckListsViewDTO> findAllCheckLists(String userName){
        LocalDate nowDate = LocalDate.now();
        List<HomeCheckListsDTO> checkLists = repository.findAllCheckLists(userName,nowDate);
        List<HomeCheckListsViewDTO> viewCheckLists = new ArrayList<>();
        List<HomeItemsViewDTO> items = new ArrayList<>();
        String checkListName = "";
        String createdAtView = "";
        //checkListId及びitemIdはJavaScriptにFetch通信で値を送る都合上、String型に変換する。
        String checkListId = null;
        //checkListName,items,createdAtViewはHomeCheckListsViewDTOに該当する値を格納するために用意する変数である。
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String prev = null;
        for(HomeCheckListsDTO dto:checkLists){
            if(prev == null){
                //もし最初の行の部分ならこの部分を実行する。
                checkListName = dto.getCheckListName();
                checkListId = dto.getCheckListId().toString();
                createdAtView = dto.getCreatedAt().format(formatter);
            }else if(!(dto.getCheckListName().equals(prev))){
                viewCheckLists.add(new HomeCheckListsViewDTO(checkListId,checkListName,items,createdAtView));
                items = new ArrayList<>();
                checkListId = dto.getCheckListId().toString();
                checkListName = dto.getCheckListName();
                createdAtView = dto.getCreatedAt().format(formatter);
                /*checkLists名が切り替わったら別のチェックリストの行に変わったと判断し、viewCheckListsに
                * checkListName,itemName,isChecked,createdAtViewを格納し、次のチェックリスト用に初期化する。*/
            }
                items.add(new HomeItemsViewDTO(dto.getItemId().toString(), dto.getItemName(), dto.getIsChecked()));
                prev = dto.getCheckListName();
        }
        viewCheckLists.add(new HomeCheckListsViewDTO(checkListId,checkListName,items,createdAtView));
        //最後のチェックリストをviewCheckListsに格納する。
        return viewCheckLists;
    }
}
