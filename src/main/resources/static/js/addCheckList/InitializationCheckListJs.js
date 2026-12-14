//@ts-check
import { element } from "./helperJs.js";
import {addItem, itemFontSize} from "./addItemJs.js";
import {deleteItem} from "./deleteItemJs.js";
/**initializationは保存が終わった後、チェックリスト作成画面を初期状態に戻す関数である。*/
export function initialization(){
    //ここから次の空行のところまでは項目欄のところを初期化する
    const itemColumns = element(document,".itemColumns",HTMLDivElement);
    itemColumns.replaceChildren();
    const cardRow = document.createElement("div");
    cardRow.classList.add("cardRow");
    const itemName = document.createElement("input");
    itemName.classList.add("itemName");
    itemName.type = "text";
    itemName.addEventListener("input",() =>{
        itemFontSize(itemName);
    });
    cardRow.appendChild(itemName);
    itemColumns.appendChild(cardRow);
    const addAndDelete = document.createElement("div");
    addAndDelete.classList.add("addAndDelete");
    itemColumns.appendChild(addAndDelete);
    const addBtn = document.createElement("button");
    addBtn.classList.add("addBtn");
    addBtn.addEventListener("click",() => {
        addItem(itemColumns);
    });
    addAndDelete.appendChild(addBtn);
    const addIcon = document.createElement("span");
    addIcon.textContent = "add";
    addIcon.classList.add("material-symbols-outlined");
    addBtn.appendChild(addIcon);
    const deleteBtn = document.createElement("button");
    deleteBtn.classList.add("deleteBtn");
    deleteBtn.addEventListener("click",() => {
        deleteItem(itemColumns);
    })
    addAndDelete.appendChild(deleteBtn);
    const deleteIcon = document.createElement("span");
    deleteIcon.textContent = "remove";
    deleteIcon.classList.add("material-symbols-outlined");
    deleteBtn.appendChild(deleteIcon);

    //チェックリスト名,年月日を初期化する
    const checkListName = element(document,".checkListName",HTMLInputElement);
    checkListName.value = "";
    const year = element(document,".year",HTMLInputElement);
    year.value = "";
    const month = element(document,".month",HTMLInputElement);
    month.value = "";
    const day = element(document,".day",HTMLInputElement);
    day.value = "";
}