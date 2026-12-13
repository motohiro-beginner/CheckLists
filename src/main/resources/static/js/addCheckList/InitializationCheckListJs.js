//@ts-check
import { element } from "./helperJs.js";
import {itemFontSize} from "./addItemJs";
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