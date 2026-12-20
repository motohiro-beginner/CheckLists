//@ts-check
import { tableTransition } from "./displayCheckListJs.js";
//deleteCheckListは削除ボタンを押されたときにチェックリストの情報を削除するために用意した関数である。
export async function deleteCheckList(/**@type {HTMLDivElement} */card){
    const checkListId = card.dataset.checkListId;
    const response = await fetch("/deleteCheckList",{
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            checkListId
        })
    });
    if(response.ok) {
        tableTransition();
    }else if(response.status === 401){
        const result = await response.text();
        alert(result);
        window.location.href = "/loginTransition";
    }else{
        const result = await response.text();
        alert(result);
    }
}