import axios from "axios";

export async function getCodeImg(data: {}){
    var response=  await axios.post("http://127.0.0.1:8082/Qx/captcha/getCaptcha",data);
    // console.log(response.data.result.result);
    return response.data.result;
}
