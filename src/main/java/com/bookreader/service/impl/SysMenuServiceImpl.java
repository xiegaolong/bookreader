package com.bookreader.service.impl;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author gaolong.xie
 * @date 2025/11/9
 * @description
 */
@Service
public class SysMenuServiceImpl implements SysMenuService {

    @Value("${resource.systempath}")
    private String systempath;


    private String getMenuPath(String system) {

        return systempath + "data/"+ system + "/menu.json";
    }

    private String getMdPath(String system, Long menuId){


        return  systempath  + "data/"+ system + "/" + menuId + ".md";
    }


    private List<SysMenu> myList(String system) {
        String path = getMenuPath(system);
        if (FileUtil.exist(path)) {
            String json = FileUtil.readUtf8String(path);

            List<SysMenu> menuList = JSON.parseArray(json, SysMenu.class);
            for(SysMenu menu : menuList){
                menu.setActive(false);
            }
            return menuList;
        }
        return new ArrayList<>();

    }

    @Override
    public List<SysMenu> getMenuTree(String system) {
        List<SysMenu> menuList = myList(system);
        if (menuList == null || menuList.size() == 0) {
            return menuList;
        }
        List<SysMenu> resultList = new ArrayList<>();
        List<SysMenu> parentList = menuList.stream().filter(s -> s.getParentId() == 0).collect(Collectors.toList());
        for (SysMenu parent : parentList) {
            List<SysMenu> childList = menuList.stream().filter(s -> s.getParentId().equals(parent.getMenuId())).collect(Collectors.toList());
            parent.setSubMenus(childList);
            resultList.add(parent);
        }

        return resultList;
    }

    @Override
    public List<SysMenu> getMenuList(String system) {
        List<SysMenu> menuList = myList(system);
        if (menuList == null || menuList.size() == 0) {
            return menuList;
        }
        List<SysMenu> resultList = new ArrayList<>();
        List<SysMenu> parentList = menuList.stream().filter(s -> s.getParentId() == 0).collect(Collectors.toList());
        for (SysMenu parent : parentList) {
            List<SysMenu> childList = menuList.stream().filter(s -> s.getParentId().equals(parent.getMenuId())).collect(Collectors.toList());
            // parent.setSubMenus(childList);
            resultList.add(parent);
            resultList.addAll(childList);
        }

        return resultList;
    }

    @Override
    public SysMenu findById(String system, Long id) {
        String path = getMdPath(system, id);
        if (!FileUtil.exist(path)) {
            return new SysMenu();
        }
        String content = FileUtil.readUtf8String(path);
        SysMenu sysMenu = new SysMenu();
        sysMenu.setContent(content);
        sysMenu.setMenuId(id);
        return sysMenu;
    }

    @Override
    public R saveOrEdit(String system, List<SysMenu> menuList) {


        String json = JSON.toJSONString(menuList);
        String path = getMenuPath(system);
        FileUtil.writeUtf8String(json, path);

        return R.ok("保存成功");
    }


    @Override
    public R writeContent(String system, Long menuId, String content) {

        //写入文件
        String path = getMdPath(system, menuId);
        FileUtil.writeUtf8String(content, path);
        return R.ok("保存成功");
    }


    @Override
    public void deleteById(String system, Long id) {

    }
}
