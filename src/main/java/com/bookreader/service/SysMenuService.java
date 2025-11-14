package com.bookreader.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bookreader.entity.SysMenu;
import com.bookreader.utils.R;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/9
 * @description
 */
public interface SysMenuService  extends IService<SysMenu> {

    List<SysMenu> getMenuTree();
    /**
     * 获取菜单列表，去除内容信息
     * @return
     */
    List<SysMenu> getMenuList();


    SysMenu findById(Long id);


    R saveOrEdit(List<SysMenu> menuList);


    R writeContent(Long menuId, String content);
}
