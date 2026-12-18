//@ts-check
/**
 * @typedef {Object} items
 * @property {string} itemId,
 * @property {string} itemName,
 * @property {boolean} isChecked
 */
/**
 * @typedef {Object} newItems
 * @property {string} itemName,
 * @property {boolean} isChecked
 */
//inputCheckは入力されたチェックリスト名、日付、項目に関するデータに問題がないかをチェックするための関数である。
export function inputCheck(/**@type {string}*/checkListName,/**@type {string} */year,/**@type {string}*/month,/**@type {string}*/day,/**@type {items[]} */items,/**@type {newItems[]} */newItems){
    let caution = [];
    let problem = false;
    //チェックリストの名前が記入されているかを確かめる。
    if(checkListName.trim() === ""){
        caution.push("チェックリスト名を入力してください。");
        problem = true;
    }
    if(checkListName.length > 50){
        caution.push("チェックリスト名は50文字以内にしてください。");
        problem = true;
    }
    const now = new Date();
    const yearRegex = /^[1-9]\d{3}$/;
    const monthRegex = /^(0?[1-9]|1[0-2])$/;
    const dayRegex = /^(0?[1-9]|1[0-9]|2[0-9]|3[0-1])$/;
    const regex = /^[0-9]+$/;
    //下３つの変数はyear,month,dayそれぞれが空白のときに「半角数字で入力してください。」、「実在しない日付が入力されています。」などが
    //表示されないようにするための変数である。
    let nonYearNull = true;
    let nonMonthNull = true;
    let nonDayNull = true;
    if(year.trim() === ""){
        nonYearNull = false;
    }
    if(month.trim() === ""){
        nonMonthNull = false;
    }
    if(day.trim() === ""){
        nonDayNull = false;
    }
    if(!(nonYearNull && nonMonthNull && nonDayNull)){
        caution.push("年月日は全て入力してください。");
        problem = true;
    }
    if((!(regex.test(year)) && nonYearNull) || (!(regex.test(month)) && nonMonthNull) || (!(regex.test(day)) && nonDayNull)){
        caution.push("半角数字で入力してください。");
        problem = true;
    }else{
        //入力された日付がyyyy/MM/ddという形式になっているかを確かめる。
        if((!yearRegex.test(year) && nonYearNull) || (!monthRegex.test(month) && nonMonthNull) || (!dayRegex.test(day) && nonDayNull)){
            caution.push("2026/01/01 このように日付を入力してください。");
            problem = true;
        }
        const yearNum = Number(year);
        const monthNum = Number(month);
        const dayNum = Number(day);
        //入力された日付が実在する日付かどうかを確かめる。
        const checkDate = new Date(yearNum,monthNum-1,dayNum);
        if(
            (nonYearNull && nonMonthNull && nonDayNull) &&
            (
                !(checkDate.getFullYear() === yearNum) ||
                !(checkDate.getMonth() === monthNum-1) ||
                !(checkDate.getDate() === dayNum)
            )
        ){
            caution.push("実在しない日付が入力されています。");
            problem = true;
        }
        //入力された日付が現在よりも過去の時刻でないかをチェックしている。
        if(
            (nonYearNull && nonMonthNull && nonDayNull) &&
            (
                (now.getFullYear()>Number(year)) || 
                (now.getFullYear() === Number(year) && now.getMonth() + 1>Number(month)) || 
                ((now.getFullYear() === Number(year)) && (now.getMonth() === Number(month)) && (now.getDate()>Number(day)))
            )
        ){
            caution.push("チェックリストに入力する日付に過去の日付を入力しないでください。");
            problem = true;
        }
    }
    if((items != null && items.length === 0) && (newItems != null && newItems.length === 0)){
        caution.push("更新後のチェックリストに項目がありません。");
        problem = true;
    }
    for(const item of items){
        if(item.itemName.trim() === ""){
        caution.push("入力されていない項目があります。");
        problem = true;
        break;
        }
    }
    for(const item of items) {
        if (item.itemName.length > 50) {
            caution.push("項目名は50文字以内にしてください。");
            problem = true;
            break;
        }
    }
    for(const item of newItems){
        if(item.itemName.trim() === ""){
            caution.push("入力されていない項目があります。");
            problem = true;
            break;
        }
    }
    return {
        caution: caution,
        problem: problem
    };
}