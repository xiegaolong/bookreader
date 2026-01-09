package com.bookreader.utils;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bookreader.entity.SystemItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author gaolong.xie
 * @date 2026/1/9
 * @description
 */
@Component
@Slf4j
public class SystemConfig {

    private Map<String,String> config = new HashMap<>();

    private List<SystemItem> systemItems = new ArrayList<>();

    @Value("${resource.systempath}")
    private String systempath;

    private String configName = "system.config";

    private String getConfigPath() {
        return systempath + configName;
    }

    public  void initConfig(){
        String configPath = getConfigPath();
        if (!new File(configPath).exists()){
            log.info("system.config 配置文件不存在!");
        }else{
            String content = FileUtil.readUtf8String(configPath);
            JSONObject jsonObject = JSONObject.parseObject(content);
            String title = jsonObject.getJSONObject("init").getString("title");
            String username = jsonObject.getJSONObject("init").getString("username");
            String password = jsonObject.getJSONObject("init").getString("password");
            config.put("title",title);
            config.put("username",username);
            config.put("password",password);

            JSONArray systemArray = jsonObject.getJSONArray("system");
            systemItems = JSONArray.parseArray(systemArray.toJSONString(), SystemItem.class);
        }
    }

    public Map<String, String> getConfig() {
        return config;
    }

    public List<SystemItem> getSystemItems() {
        return systemItems;
    }

    public void initTitle(){
        HttpContextUtils.getSession().setAttribute("systemName",config.get("title"));
    }
}
