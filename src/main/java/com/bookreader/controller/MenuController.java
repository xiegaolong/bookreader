package com.bookreader.controller;

import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/5
 * @description
 */
@Controller
@RequestMapping("/")
public class MenuController {

    @Resource
    private SysMenuService sysMenuService;


    @RequestMapping("/")
    public String index(Model model){
        //获取菜单列表
        List<SysMenu> menuList = sysMenuService.getMenuList();

        //设置第一个子菜单为默认选中
        Long activeMenuId = 0L ;
        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                if (menu.getParentId() != 0){
                    menu.setActive(true);
                    activeMenuId = menu.getMenuId();
                    break;
                }
            }
        }
        SysMenu sysMenu = sysMenuService.findById(activeMenuId);
        model.addAttribute("menuList", menuList);
        model.addAttribute("content", sysMenu.getContent());


        return "index";
    }



    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id,Model model){
        //获取菜单列表
        List<SysMenu> menuList = sysMenuService.getMenuList();

        //设置第一个子菜单为默认选中
        Long activeMenuId = 0L ;
        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                if (menu.getParentId() != 0 && menu.getMenuId() == id){
                    menu.setActive(true);
                    activeMenuId = menu.getMenuId();
                    break;
                }
            }
        }
        SysMenu sysMenu = sysMenuService.findById(activeMenuId);
        model.addAttribute("menuList", menuList);
        model.addAttribute("content", sysMenu.getContent());


        return "index";
    }
}
