package com.bookreader.utils;

import com.bookreader.entity.SysMenu;
import com.bookreader.vo.Ztree;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单工具类
 */
public class MenuUtils {

    /**
     * 将 SysMenu 列表转换为 Ztree 列表
     * @param menuList 菜单列表（树形结构）
     * @return Ztree 列表（扁平结构）
     */
    public static List<Ztree> convertToZtree(List<SysMenu> menuList) {
        List<Ztree> ztreeList = new ArrayList<>();
        if (menuList == null || menuList.isEmpty()) {
            return ztreeList;
        }
        for (SysMenu menu : menuList) {
            convertMenuToZtree(menu, ztreeList);
        }
        return ztreeList;
    }

    /**
     * 递归转换菜单为 Ztree
     * @param menu 菜单对象
     * @param ztreeList Ztree 列表
     */
    private static void convertMenuToZtree(SysMenu menu, List<Ztree> ztreeList) {
        if (menu == null) {
            return;
        }

        Ztree ztree = new Ztree();
        ztree.setId(menu.getMenuId());
        ztree.setPId(menu.getParentId());
        ztree.setName(menu.getMenuName());
        ztree.setOpen(menu.isActive());

        ztreeList.add(ztree);

        // 递归处理子菜单
        List<SysMenu> subMenus = menu.getSubMenus();
        if (subMenus != null && !subMenus.isEmpty()) {
            for (SysMenu subMenu : subMenus) {
                convertMenuToZtree(subMenu, ztreeList);
            }
        }
    }
}
