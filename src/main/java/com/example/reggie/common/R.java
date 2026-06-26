package com.example.reggie.common;

import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 通用返回结果，服务端响应的数据最终都会封成此对象
 * @param <T>
 */
@Data
public class R<T> implements Serializable {
    private Integer code;//编码：200:成功  其他失败

    private String msg;//错误信息

    private T data;//数据

    private Map map = new HashMap();//动态数据

    //成功返回
    public static <T> R<T> success(T object) {
        R<T> r = new R<T>();
        r.data = object;
        r.code = 1;
        return r;
    }
    //失败返回
    public static <T> R<T> error(String msg) {
        R<T> r = new R<T>();
        r.msg = msg;
        r.code = 0;
        return r;
    }

    //添加数据
    public R<T> add(String key, Object value) {
        this.map.put(key,value);
        return this;
    }

}
