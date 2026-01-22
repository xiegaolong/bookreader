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
            map.put("sysColor","#31b0d5");
            log.info("title:{}",map.get("title"));
            log.info("username:{}",map.get("username"));
            log.info("password:{}",map.get("password"));
            log.info("sysColor:{}",map.get("sysColor"));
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
            String sysColor = jsonObject.getJSONObject("init").getString("sysColor");
            config.put("title",title);
            config.put("username",username);
            config.put("password",password);
            config.put("sysColor",sysColor != null ? sysColor : "#31b0d5");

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
        initSysColor();
    }

    public void initSysColor(){
        String s = config.get("sysColor");
        System.out.println("color:"+s);
        HttpContextUtils.getSession().setAttribute("sysColor",config.get("sysColor"));
    }

    /**
     * 修改标题
     */
    public void updateTitle(String title) {
        config.put("title", title);
        saveConfig();
        initTitle();
    }

    /**
     * 修改密码
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 是否修改成功
     */
    public boolean updatePassword(String oldPassword, String newPassword) {
        if (!config.get("password").equals(oldPassword)) {
            return false;
        }
        config.put("password", newPassword);
        saveConfig();
        return true;
    }

    /**
     * 修改系统配色
     */
    public void updateSysColor(String sysColor) {
        config.put("sysColor", sysColor);
        saveConfig();
        initSysColor();
    }

    /**
     * 添加知识库
     */
    public void addSystemItem(SystemItem item) {
        systemItems.add(item);
        saveConfig();
    }

    /**
     * 更新知识库
     */
    public void updateSystemItem(int index, SystemItem item) {
        if (index >= 0 && index < systemItems.size()) {
            systemItems.set(index, item);
            saveConfig();
        }
    }

    /**
     * 删除知识库
     */
    public void deleteSystemItem(int index) {
        if (index >= 0 && index < systemItems.size()) {
            systemItems.remove(index);
            saveConfig();
        }
    }

    /**
     * 保存配置到文件
     */
    public void saveConfig() {
        String configPath = getConfigPath();
        JSONObject jsonObject = new JSONObject();

        // 保存init配置
        Map<String, String> initMap = new TreeMap<>();
        initMap.put("title", config.get("title"));
        initMap.put("username", config.get("username"));
        initMap.put("password", config.get("password"));
        initMap.put("sysColor", config.get("sysColor"));
        jsonObject.put("init", initMap);

        // 保存system配置
        jsonObject.put("system", systemItems);

        // 格式化并写入文件
        String jsonStr = FastjsonFormatter.formatJson(jsonObject.toString());
        FileUtil.writeUtf8String(jsonStr, configPath);
        log.info("配置已保存到: {}", configPath);
    }
}
