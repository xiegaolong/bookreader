package com.bookreader.service;

import com.bookreader.entity.SysMenu;
import com.bookreader.utils.R;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/9
 * @description
 */
public interface SysMenuService {

    List<SysMenu> getMenuTree(String system);
    /**
     * 获取菜单列表，去除内容信息
     * @return
     */
    List<SysMenu> getMenuList(String system);


    SysMenu findById(String system,Long id);
    void deleteById(String system,Long id);


    R saveOrEdit(String system,List<SysMenu> menuList);


    R writeContent(String system,Long menuId, String content);
}
