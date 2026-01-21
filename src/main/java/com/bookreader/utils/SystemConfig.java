package com.bookreader.utils;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.bookreader.entity.SystemItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.*;

import static cn.hutool.http.ContentType.JSON;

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



    private String configName = "system.config";

    private String getConfigPath() {
        String systempath = JarPathUtils.getJarDirectory()+"/";
        return systempath + configName;
    }

    public  void initConfig(){
        String configPath = getConfigPath();
        if (!new File(configPath).exists()){
            log.info("system.config 配置文件不存在!");
            log.info("===========初始化syste.config============");
            JSONObject jsonObject = new JSONObject();

            Map<String,String> map = new TreeMap<>();
            map.put("title","我的知识库");
            map.put("username","admin");
            map.put("password","admin123456");
            log.info("title:{}",map.get("title"));
            log.info("username:{}",map.get("username"));
            log.info("password:{}",map.get("password"));
            jsonObject.put("init",map);
            String jsonStr = FastjsonFormatter.formatJson(jsonObject.toString());

            FileUtil.writeUtf8String(jsonStr,configPath);
            log.info("=====如需修改标题，账号和密码，请在{}文件中修改",configPath);
        }
            String content = FileUtil.readUtf8String(configPath);
            JSONObject jsonObject = JSONObject.parseObject(content);
            String title = jsonObject.getJSONObject("init").getString("title");
            String username = jsonObject.getJSONObject("init").getString("username");
            String password = jsonObject.getJSONObject("init").getString("password");
            config.put("title",title);
            config.put("username",username);
            config.put("password",password);

            JSONArray systemArray = jsonObject.getJSONArray("system");
            if (systemArray != null && !systemArray.isEmpty()){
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
