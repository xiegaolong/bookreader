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
 * @date 2025/11/5
 * @description
 */
@Controller
@RequestMapping("/menu")
@Slf4j
public class MenuController {

    @Resource
    private SysMenuService sysMenuService;

    @GetMapping("/list")
    public String editMode(Model model){
        List<SysMenu> menuList = sysMenuService.getMenuList();

        model.addAttribute("menuList", menuList);
        return "menu";
    }

    @RequestMapping("/saveOrEdit")
    @ResponseBody
    public R saveOrEdit(@RequestBody List<SysMenu> menuList){
        log.info("保存或修改菜单：{}", JSON.toJSONString(menuList));
        return sysMenuService.saveOrEdit(menuList);
    }
}
