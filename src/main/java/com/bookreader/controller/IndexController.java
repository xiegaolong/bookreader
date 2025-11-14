package com.bookreader.controller;

import com.alibaba.fastjson.JSON;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/10
 * @description
 */
@Controller
@RequestMapping("/")
@Slf4j
public class IndexController {


    @Resource
    private SysMenuService sysMenuService;


    @RequestMapping("/")
    public String index(Model model){
        //获取菜单列表
        //menuList 中不包含content属性
        List<SysMenu> menuList = sysMenuService.getMenuList();

        //设置第一个子菜单为默认选中
        Long activeId = null;
        SysMenu activeMenu = null;

        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                if (menu.getParentId() == 0L && menu.getSubMenus() != null && menu.getSubMenus().size() > 0){
                    menu.setActive(true);
                    menu.getSubMenus().get(0).setActive(true);
                    activeId = menu.getSubMenus().get(0).getMenuId();
                    break;
                }
            }
        }
        if (activeId != null){
            activeMenu = sysMenuService.findById(activeId);
        }
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());


        return "view";
    }



    @GetMapping("/view/{id}.md")
    public String view(@PathVariable Long id, Model model){
        //获取菜单列表
        //menuList 中不包含content属性
        List<SysMenu> menuList = sysMenuService.getMenuList();

        Long activeId = null;
        SysMenu activeMenu = null;

        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                for(SysMenu sMenu: menu.getSubMenus()){
                    if (sMenu.getMenuId().intValue() == id.intValue()){
                        menu.setActive(true);
                        sMenu.setActive(true);
                        activeId = sMenu.getMenuId();
                        break;
                    }
                }
            }
        }
        if (activeId != null){
            activeMenu = sysMenuService.findById(activeId);
        }
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());
        return "view";
    }


    @GetMapping("/edit/{id}.md")
    public String edit(@PathVariable Long id,Model model){
        view(id,model);
        return "edit";
    }

    @GetMapping("/editMode/")
    public String editMode(Model model){
        index(model);
        return "edit";
    }

    @PostMapping("/saveOrEdit")
    @ResponseBody
    public R saveOrEdit(SysMenu menu){
        log.info("保存或修改菜单：{}", JSON.toJSONString(menu));
        return sysMenuService.saveOrUpdate(menu) ? R.ok() : R.error();
    }
}
