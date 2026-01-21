package com.bookreader.utils;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.JSONReader;
/**
 * @author gaolong.xie
 * @date 2026/1/20
 * @description
 */
public class FastjsonFormatter {

    /**
     * 格式化 JSON 字符串
     */
    public static String formatJson(String jsonString) {
        Object obj = JSON.parse(jsonString);
        return JSON.toJSONString(obj, JSONWriter.Feature.PrettyFormat);
    }

    /**
     * 对象转格式化 JSON
     */
    public static String toPrettyJson(Object obj) {
        return JSON.toJSONString(obj, JSONWriter.Feature.PrettyFormat);
    }

    /**
     * 压缩 JSON（无格式化）
     */
    public static String compressJson(Object obj) {
        return JSON.toJSONString(obj);
    }

    /**
     * 格式化，带特定特性
     */
    public static String formatJsonWithFeatures(String jsonString) {
        Object obj = JSON.parse(jsonString);
        return JSON.toJSONString(obj,
                JSONWriter.Feature.PrettyFormat,  // 美化
                JSONWriter.Feature.WriteMapNullValue  // 输出 null 值
        );
    }


}


