package com.bookreader.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bookreader.entity.SysMenu;
import com.bookreader.mapper.SysMenuMapper;
import com.bookreader.service.SysMenuService;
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
}
