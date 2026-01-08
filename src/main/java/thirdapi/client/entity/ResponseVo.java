package thirdapi.client.entity;

import lombok.Data;

/**
 * @author zr
 * @version 0.0.1
 * @ClassName ResponseVo.java
 * @Description Response Message Class
 */
@Data
public class ResponseVo {

    private Integer code;

    private String msg ;

    private Object data;

    public static ResponseVo getFailResult(int code, String msg) {
        ResponseVo result = new ResponseVo();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}
