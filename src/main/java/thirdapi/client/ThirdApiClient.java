package thirdapi.client;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import thirdapi.client.entity.ResponseVo;
import thirdapi.client.util.JsMessageDigestUtil;

import java.io.IOException;
import java.util.*;

@Slf4j
public class ThirdApiClient {

    private String appId;

    private String saltKey;

    private static OkHttpClient client = new OkHttpClient();

    public ThirdApiClient(String appId,String saltKey){
        this.appId = appId;
        this.saltKey = saltKey;
    }

    /**
     * POST request
     * @param url  Request URL
     * @param treeMap Request Parameters
     * @return
     */
    public  ResponseVo post(String url , TreeMap treeMap) throws Exception  {
        treeMap.put("_flowNo", UUID.randomUUID().toString().replace("-",""));
        treeMap.put("_bizTime",System.currentTimeMillis());
        treeMap.put("appId",appId);
        String paramStr = JSON.toJSONString(treeMap);
        String param = Base64.getEncoder().encodeToString(paramStr.getBytes());
        String sign = JsMessageDigestUtil.SHA256(param + saltKey);
        String stype = "s256";
        Map map = new HashMap();

        map.put("param",param);
        map.put("sign",sign);
        map.put("sType",stype);
        Request.Builder requestBuilder = new Request.Builder();
        RequestBody body = RequestBody.create(MediaType.parse("application/json"), JSON.toJSON(map).toString());
        requestBuilder.url(url).post(body);
        Request request = requestBuilder.build();
        return execute(request);
    }

    /**
     * GET request
     * @param url  Request URL
     * @param treeMap Request Parameters
     * @return
     */
    public ResponseVo get(String url , TreeMap treeMap) throws IOException {
        treeMap.put("_flowNo", UUID.randomUUID().toString().replace("-",""));
        treeMap.put("_bizTime",System.currentTimeMillis());
        treeMap.put("appId",appId);
        String paramStr = JSON.toJSONString(treeMap);
        String param = Base64.getEncoder().encodeToString(paramStr.getBytes());

        String sign = JsMessageDigestUtil.SHA256(param + saltKey);
        String stype = "s256";
        String newUrl =url + "?param=" + param + "&sign=" + sign + "&sType=" + stype;
        Request.Builder builder = new  Request.Builder();
        Request request = builder.url(newUrl).build();
        return execute(request);
    }

    private Response executeReturnResp(Request request) throws IOException {
        Response response = client.newCall(request).execute();
        return response;
    }

    private ResponseVo execute(Request request) throws IOException {
        Response response = executeReturnResp(request);
        if(response.code() == 200) {
            String content = response.body().string();
            log.info(String.format("ThreadId:%s,Request URL:%s,code=%s,Result:%s",
                    Thread.currentThread().getId(),request.url().toString(),response.code(),content));
            return JSON.parseObject(content,ResponseVo.class);
        }
        String content = response.body().string();
        log.error(String.format("ThreadId:%s,Request URL:%s,code=%s,Result:%s",
                Thread.currentThread().getId(),request.url().toString(),response.code(),content));
        return ResponseVo.getFailResult(response.code(),response.code()+","+content);
    }

}
