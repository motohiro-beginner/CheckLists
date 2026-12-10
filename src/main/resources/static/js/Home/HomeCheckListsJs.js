//@ts-check
import { addCheckLists } from "./HomeAddCheckListsJs.js";
import { notFoundFakeFetch } from "../test/HomeFakeFetch.js";
/**
 * @typedef {Object} HomeCheckListsViewDTO
 * @property {string} checkListId,
 * @property {string} checkListName,
 * @property {HomeItemsViewDTO[]} items,
 * @property {string} createdAt
 */
/**
 * @typedef {Object} HomeItemsViewDTO
 * @property {string} itemId,
 * @property {string} itemName,
 * @property {boolean} isChecked
 */
const container = 
/**@type {HTMLDivElement} */
(document.querySelector(".cardContainer"));
if(!(container instanceof HTMLDivElement)){
    throw new Error("containerが見つかりません。");
}
async function HomeCheckLists(){
    //console.log("HomeCheckLists開始");
    container.classList.remove("notFoundText");
    container.classList.remove("notFoundText");
    const response = await fetch("/home", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({})
    });
    //console.log("notFoundFakeFetch開始");
    let checkLists = null;
    if(response.status === 400){
        /**@type {string[]}*/
        checkLists = await response.json();
        alert(checkLists.join("\n"));
        window.location.href ="/loginTransition";
        //セッション情報がなかった場合,badRequestが送られてくる。
        // もしセッション情報がなかった場合、Login画面に遷移する。
    }else if(response.status === 204){
        responseNotFound();
    }else if(response.ok){
        /**@type {HomeCheckListsViewDTO[]} */
        checkLists = await response.json();
        addCheckLists(checkLists);
    }else{
        throw new Error("responseの応答に異常があります。");
    }
    /**checkListsオブジェクトに含まれるデータの例
     * const checkLists = [
     * {
     *  checkListName: "買い物",
     *  items: [
     *   {
     *    itemName: "リンゴ",
     *    isChecked: true
     *   },
     *   {
     *    itemName: "みかん",
     *    isChecked: true
     *   },
     *   {
     *    itemName: "イチゴ",
     *    isChecked: false
     *   }
     *   ],
     *  createdAt: "2025/6/20"
     * }
     * {
     *  checkListName: "勉強",
     *  items: [
     *   {
     *    itemName: "国語",
     *    isChecked: true
     *   },
     *   {
     *    itemName: "数学",
     *    isChecked: true
     *   },
     *   {
     *    itemName: "英語",
     *    isChecked: false
     *   }
     *   ],
     *  createdAt: "2025/6/20"
     * }
     * ]
     */
}
HomeCheckLists();
//responseNotFoundはチェックリストがなかったときに画面に
// "今日のチェックリストは作成されていません。"
//と表示するための関数である。
function responseNotFound(){
    //console.log("responseNotFound開始");
    container.replaceChildren();
    container.classList.add("notFoundText");
    const notFoundMessage = document.createElement("div");
    notFoundMessage.classList.add("notFoundMessage");
    notFoundMessage.textContent = "今日のチェックリストはありません。";
    container.appendChild(notFoundMessage);
}
/*テスト用
function cardContainerTest(){
    const checkLists = [
     {
       checkListName: "買い物",
       items: [
        {
         itemName: "リンゴ",
         isChecked: true
        },
        {
         itemName: "みかん",
         isChecked: true
        },
        {
         itemName: "イチゴ",
         isChecked: false
        }
        ],
       createdAt: "2025/6/20"
      },
      {
      checkListName: "勉強",
       items: [
        {
         itemName: "国語",
         isChecked: true
        },
        {
         itemName: "数学",
         isChecked: true
        },
        {
        itemName: "英語",
         isChecked: false
        }
        ],
       createdAt: "2025/6/20"
     }
     ]
     //上に書いたcheckListsオブジェクトはテスト用に書いたデータである、後で消す。
    addCheckLists(checkLists);
}
cardContainerTest();
*/
//cardContainerTestはテスト用に用意した関数,後で消す。