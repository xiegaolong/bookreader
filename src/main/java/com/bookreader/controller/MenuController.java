package com.bookreader.controller;

import com.alibaba.fastjson.JSON;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.MenuUtils;
import com.bookreader.utils.R;
import com.bookreader.utils.SystemConfig;
import com.bookreader.vo.Ztree;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author gaolong.xie
 * @date 2025/11/5
 * @description
 */
@Controller
@RequestMapping("/menu")
@Slf4j
public class MenuController {

    @Resource
    private SysMenuService sysMenuService;

    @Resource
    private SystemConfig systemConfig;

    @GetMapping("/{system}")
    public String list(@PathVariable String system,Model model, HttpServletRequest request){
        systemConfig.initTitle();
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/menu/"+system);
            return "login";
        }
        List<SysMenu> menuList = sysMenuService.getMenuList(system);

        model.addAttribute("menuList", menuList);
        model.addAttribute("system", system);
        return "menu";
    }

    @RequestMapping("/saveOrEdit")
    @ResponseBody
    public R saveOrEdit(String system,@RequestBody List<SysMenu> menuList, HttpServletRequest request){
        log.info("保存或修改菜单：{}", JSON.toJSONString(menuList));
        return sysMenuService.saveOrEdit(system,menuList);
    }


    @GetMapping("getTree/{system}")
    @ResponseBody
    public List<Map<String, Object>> getTree(@PathVariable String system, String menuId){
        List<SysMenu> menuList = sysMenuService.getMenuTree(system);
        if (menuList != null && menuList.size() > 0 && StringUtils.isNotEmpty(menuId) && StringUtils.isNotEmpty(menuId)) {
            for(SysMenu menu : menuList){
                for(SysMenu sMenu: menu.getSubMenus()){
                    if (sMenu.getMenuId().intValue() == Integer.parseInt(menuId)){
                        menu.setActive(true);
                        sMenu.setActive(true);
                        break;
                    }
                }
            }
        }

        List<Ztree> ztrees = MenuUtils.convertToZtree(menuList);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Ztree menu : ztrees) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", menu.getId());
            map.put("name", menu.getName());
            map.put("open", menu.isOpen());
            map.put("pId", menu.getPId());  // 保持 pId 不变
            map.put("isParent", menu.getPId() == 0L);
            result.add(map);
        }
        return result;
    }


    @GetMapping("/delete/{system}/{menuId}.md")
    public String delete(@PathVariable String system,@PathVariable String menuId,Model model, HttpServletRequest request){
        systemConfig.initTitle();
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/menu/"+system);
            return "login";
        }
        List<SysMenu> menuList = sysMenuService.getMenuList(system);

        model.addAttribute("menuList", menuList);
        model.addAttribute("system", system);
        return "menu";
    }
}
