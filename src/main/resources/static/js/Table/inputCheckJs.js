//@ts-check
/**inputCheckは検索されたときに入力された情報に問題がないかをチェックする関数である。 */
/**
 * @param {string} searchName
 * @param {string} yearSearch
 * @param {string} monthSearch
 * @param {string} daySearch
 */
export function inputCheck(searchName,yearSearch,monthSearch,daySearch){
    let caution = [];
    let problem = false;
    //searchName,yearSearch,monthSearch,daySearchは空白を許すので、空白かどうかのチェックはしていない。
    if(searchName.length > 50){
        caution.push("チェックリスト名は50文字以内と決まっています。");
        problem = true;
    }
    const regex = /^[0-9]+$/;
    const yearRegex = /^[1-9]\d{3}$/;
    const monthRegex = /^(0[1-9]|1[0-2])$/;
    const dayRegex = /^(0[1-9]|1[0-9]|2[0-9]|3[0-1])$/;
    //値が無い検索欄に対してはチェックを行わないので、値がない検索欄をnameNull,yearNull,monthNull,dayNullを使って判断している。
    let nameNull = true;
    let yearNull = true;
    let monthNull = true;
    let dayNull = true;
    if(searchName.trim() === null){
        nameNull = false;
    }
    if(yearSearch.trim() === null){
        yearNull = false;
    }
    if(monthSearch.trim() === null){
        monthNull = false;
    }
    if(daySearch.trim() === null){
        dayNull = false;
    }
    if(!regex.test(yearSearch) && yearNull){
        caution.push("年の情報を半角数字で入力してください。");
        problem = true;
    }else{
        if(!yearRegex.test(yearSearch) && yearNull){
            caution.push("年の情報は4桁の数字で入力してください。");
            problem = true;
        }
    }
    if(!regex.test(monthSearch) && monthNull){
        caution.push("月の情報を半角数字で入力してください。");
        problem = true;
    }else{
        if(!monthRegex.test(monthSearch) && monthNull){
            caution.push("月の情報は01~12(一桁の場合は前に0をつける)を入力してください。");
            problem = true;
        }
    }
    if(!regex.test(daySearch) && dayNull){
        caution.push("日の情報を半角数字で入力してください。");
        problem = true;
    }else{
        if(!dayRegex.test(daySearch) && dayNull){
            caution.push("日の情報は01~31の情報(一桁の場合は前に0をつける)を入力してください。");
            problem = true;
        }
    }
    if(yearRegex.test(yearSearch) && monthRegex.test(monthSearch) && dayRegex.test(daySearch)){
        const yearNum = Number(yearSearch);
        const monthNum = Number(monthSearch);
        const dayNum = Number(daySearch);
        const checkDate = new Date(yearNum,monthNum-1,dayNum);
        if(
            !(checkDate.getFullYear() === yearNum) ||
            !(checkDate.getMonth() === monthNum-1) ||
            !(checkDate.getDate() === dayNum)
        ){
            caution.push("実在しない日付が入力されています。");
            problem = true;
        }
    }else if(monthRegex.test(monthSearch) && dayRegex.test(daySearch)){
        const monthNum = Number(monthSearch);
        const dayNum = Number(daySearch);
        if(
        (monthNum === 2 && dayNum > 29)||
        (monthNum === 4 && dayNum > 30)||
        (monthNum === 6 && dayNum > 30)||
        (monthNum === 9 && dayNum > 30)||
        (monthNum === 11 && dayNum > 30)
        ){
            caution.push("実在しない日付が入力されています。");
            problem = true;
        }
    }
    //入力された日付が過去の日付かどうかをチェックする。
    const now = new Date();
    if(yearRegex.test(yearSearch) && monthRegex.test(monthSearch) && dayRegex.test(daySearch)){
        const yearNum = Number(yearSearch);
        const monthNum = Number(monthSearch);
        const dayNum = Number(daySearch);
        if(
        (now.getFullYear() > Number(yearNum)) ||
        ((now.getFullYear() === Number(yearNum)) && (now.getMonth() + 1 > Number(monthNum))) ||
        ((now.getFullYear() === Number(yearNum)) && (now.getMonth() + 1 === Number(monthNum)) && (now.getDate() > Number(dayNum)))
        ){
            caution.push("チェックリストに入力する日付に過去の日付を入力しないでください。");
            problem = true;
        }
    }else if(regex.test(yearSearch) && regex.test(monthSearch)){
        const yearNum = Number(yearSearch);
        const monthNum = Number(monthSearch);
        if(
        (now.getFullYear() > Number(yearNum)) ||
        (now.getFullYear() === Number(yearNum) && (now.getMonth() + 1 > Number(monthNum)))
        ){
            caution.push("チェックリストに入力する日付に過去の日付を入力しないでください。");
            problem = true;
        }
    }else if(regex.test(yearSearch)){
        const yearNum = Number(yearSearch);
        if(now.getFullYear() > Number(yearNum)){
            caution.push("チェックリストに入力する日付に過去の日付を入力しないでください。");
            problem = true;
        }
    }
    return {
        caution: caution,
        problem: problem
    };
}