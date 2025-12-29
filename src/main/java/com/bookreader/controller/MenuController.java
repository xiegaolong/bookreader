package com.bookreader.controller;

import com.alibaba.fastjson.JSON;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/5
 * @description
 */
@Controller
@RequestMapping("/menu")
@Slf4j
public class MenuController {
    @Value("${init.systemName}")
    private String systemName;
    @Resource
    private SysMenuService sysMenuService;

    @GetMapping("/{system}")
    public String list(@PathVariable String system,Model model, HttpServletRequest request){
        request.getSession().setAttribute("systemName", systemName);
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
}
