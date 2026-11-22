//@ts-check
import { LoginFakeFetch } from "../../test/LoginHandlers.js";
const userNameText =
/** @type {HTMLInputElement} */
(document.querySelector("#userNameText"));
const passwordText =
/** @type {HTMLInputElement} */
(document.querySelector("#passwordText"));
const btn =
/** @type {HTMLButtonElement} */
(document.querySelector("#btn"));
const newRegistrationBtn =
/**@type {HTMLButtonElement} */
(document.querySelector("#newRegistrationBtn"));
//@type {HTMLInputElement}は値がHTMLInputElementであると宣言している。javaでいうキャストに近い。
if(!(userNameText instanceof HTMLInputElement)){
    throw new Error("userNameTextが見つかりません。");
}
if(!(passwordText instanceof HTMLInputElement)){
    throw new Error("passwordTextが見つかりません。");
}
if(!(btn instanceof HTMLButtonElement)){
    throw new Error("btnが見つかりません。");
}
if(!(newRegistrationBtn instanceof HTMLButtonElement)){
    throw new Error("newRegistrationBtnが見つかりません。");
}
//userNameText,passwordText,btnそれぞれnullでないことを確かめている。
function checkInput() {
    const userName = userNameText.value;
    const password = passwordText.value;
    if(userName.trim() !== "" && password.trim() !== ""){
        btn.disabled = false;
    }else{
        btn.disabled = true;
    }
}
//ユーザー名欄とパスワード欄がそれぞれ入力されていたらボタンを押せるようにする。
userNameText.addEventListener("input",checkInput);
passwordText.addEventListener("input",checkInput);
async function login() {
    const userName = userNameText.value;
    const password = passwordText.value;
    const LoginResult = await fetch("/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            userName,
            password
        })
    });//userNameとpasswordをPost送信で送ってログインできるか否かを確かめる。
    //下のコードはテストのために使ったコード
    //const LoginResult = await LoginFakeFetch(userName,password);
    if(LoginResult.ok){
        window.location.href = "/homeTransition";
        //window.location.href = "/screenTest";
    }else{
        const result = await LoginResult.json();
        alert(result.join("\n"));
    }
}
btn.addEventListener("click",login);
//ボタンが押されたら、ログインを試みる。
async function newRegistrationTransition() {
    window.location.href= "/newRegistrationTransition";
    //window.location.href = "/screenTest";
}
newRegistrationBtn.addEventListener("click",newRegistrationTransition);