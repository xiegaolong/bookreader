package com.bookreader.service.impl;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bookreader.entity.SysMenu;
import com.bookreader.mapper.SysMenuMapper;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {

    @Value("${resource.menupath}")
    private String menupath;

    @Value("${resource.mdpath}")
    private String mdpath;

    @Override
    public List<SysMenu> getMenuTree() {
        List<SysMenu> menuList = getBaseMapper().getMenuList();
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
    public List<SysMenu> getMenuList() {
        List<SysMenu> menuList = getBaseMapper().getMenuList();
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
    public SysMenu findById(Long id) {
        return getBaseMapper().selectById(id);
    }

    @Override
    public R saveOrEdit(List<SysMenu> menuList) {
        saveOrUpdateBatch(menuList);

        String json = JSON.toJSONString(menuList);
        String path = menupath + "menu.json";
        FileUtil.writeUtf8String(json, path);

        return R.ok("保存成功");
    }


    @Override
    public R writeContent(Long menuId, String content) {
        SysMenu menu = new SysMenu();
        menu.setMenuId(menuId);
        menu.setContent(content);
        updateById(menu);

        //写入文件
        String path = mdpath + menuId + ".md";
        FileUtil.writeUtf8String(content, path);
        return R.ok("保存成功");
    }
}
