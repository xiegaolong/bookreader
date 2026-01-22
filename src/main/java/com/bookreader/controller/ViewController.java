package com.bookreader.controller;

import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.SystemConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
@Controller
@RequestMapping("/view")
@Slf4j
public class ViewController {

    @Resource
    private SysMenuService sysMenuService;
    @Resource
    private SystemConfig systemConfig;

    @GetMapping("/{system}")
    public String view(@PathVariable String system, Model model, HttpServletRequest request){
        List<SysMenu> menuList = sysMenuService.getMenuTree(system);

        //设置第一个子菜单为默认选中
        Long activeId = 0L;
        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                if (menu.getParentId() == 0L && menu.getSubMenus() != null && menu.getSubMenus().size() > 0){
                    activeId = menu.getSubMenus().get(0).getMenuId();
                    break;
                }
            }
        }
        return "redirect:/view/"+system+"/"+activeId+".md";
    }

    @GetMapping("/{system}/{id}.md")
    public String view(@PathVariable String system,@PathVariable String id, Model model, HttpServletRequest request){
        systemConfig.initTitle();
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/view/"+system+"/"+id+".md");
            return "login";
        }
        //获取菜单列表
        //menuList 中不包含content属性
        List<SysMenu> menuList = sysMenuService.getMenuTree(system);

        Long activeId = null;
        SysMenu activeMenu = null;

        String title = "";

        if (menuList != null && menuList.size() > 0 && StringUtils.isNotEmpty(id)) {
            for(SysMenu menu : menuList){
                for(SysMenu sMenu: menu.getSubMenus()){
                    if (StringUtils.isNotEmpty(id) && !id.equalsIgnoreCase("null") && sMenu.getMenuId().intValue() == Integer.parseInt(id)){
                        menu.setActive(true);
                        sMenu.setActive(true);
                        title = sMenu.getMenuName();
                        activeId = sMenu.getMenuId();
                        break;
                    }
                }
            }
        }
        if (activeId != null){
            activeMenu = sysMenuService.findById(system,activeId);
        }
        request.getSession().setAttribute("title", title);
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());
        return "view";
    }
}
