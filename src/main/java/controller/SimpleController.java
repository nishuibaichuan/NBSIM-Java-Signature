package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import thirdapi.client.ThirdApiClient;
import thirdapi.client.entity.ResponseVo;

import java.io.IOException;
import java.util.TreeMap;
import java.util.UUID;

@RestController
public class SimpleController {

    /************************************************/
    /**************** Two Invocation Methods ********************/
    /************************************************/

    @Autowired
    private ThirdApiClient thirdApiClient;

    /**
     * First Invocation Method: ThirdApiConfig needs to be configured
     * @param simNo SIM Card Number
     * @return
     * @throws IOException
     */
    @GetMapping("/getConfig/{simNo}")
    public ResponseVo getConfig(@PathVariable String simNo) throws IOException {
        // Request Parameters
        TreeMap treeMap = new TreeMap();
        treeMap.put("simNo",simNo);

        // API Request Address
        String url = "https://www.xxx.com/plat/cmp/openApi/xx";
        ResponseVo responseVo = thirdApiClient.get(url, treeMap);

        return responseVo;
    }

    /**
     * Second Invocation Method: Instantiation Call
     * @param simNo SIM Card Number
     * @return
     * @throws IOException
     */
    @GetMapping("/get/{simNo}")
    public ResponseVo get(@PathVariable String simNo) throws IOException {
        // API Account Information
        String appId = "2dd34dc3xxxx112";
        String saltKey = "adc0axxxx35141";
        ThirdApiClient thirdApiClient_ = new ThirdApiClient(appId,saltKey);

        // Request Parameters
        TreeMap treeMap = new TreeMap();
        treeMap.put("simNo",simNo);

        // API Request Address
        String url = "https://www.xxx.com/plat/cmp/openApi/xx";
        ResponseVo responseVo = thirdApiClient_.get(url, treeMap);

        return responseVo;
    }

    public static void main(String[] args) throws Exception {
        // API Account Information
        String appId = "17677800000000001";
        String saltKey = "98dd2e5f0496b521bdc484b6a1";
        ThirdApiClient thirdApiClient_ = new ThirdApiClient(appId,saltKey);

        TreeMap treeMap = new TreeMap();
        String simNoList = "99869924000002121,99869924000002122";
        treeMap.put("simNoList",simNoList);

        String url = "https://api.nbsim.com/plat/cmp/openApi/integratedCard/querySimInfoBatch";
        ResponseVo responseVo = thirdApiClient_.post(url, treeMap);

        System.out.println(responseVo);

        treeMap = new TreeMap();
        String csidList = "99869924000002121,99869924000002122";
        treeMap.put("csidList",csidList);
        treeMap.put("startDate",20260101);
        treeMap.put("endDate",20260112);

        url = "https://api.nbsim.com/plat/cmp/openApi/integratedCard/queryUsageBatch";
        responseVo = thirdApiClient_.post(url, treeMap);

        System.out.println(responseVo);
    }

}
