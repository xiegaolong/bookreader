package com.bookreader.service.impl;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.bookreader.entity.SystemItem;
import com.bookreader.service.SystemService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
@Service
public class SystemServiceImpl implements SystemService {

    @Value("${resource.systempath}")
    private String systempath;

    @Override
    public List<SystemItem> getSystems() {
        String path = systempath + "system.json";
        String json = FileUtil.readUtf8String(path);

        List<SystemItem> systemList = JSON.parseArray(json, SystemItem.class);
        return systemList;
    }

    @Override
    public void saveOrEdit(List<SystemItem> systems) {
        String json = JSON.toJSONString(systems);
        String path = systempath + "system.json";
        FileUtil.writeUtf8String(json, path);

    }
}
