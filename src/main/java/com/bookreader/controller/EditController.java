package com.bookreader.controller;

import cn.hutool.core.io.FileUtil;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/10
 * @description
 */
@Controller
@RequestMapping("/edit")
@Slf4j
public class EditController {

    @Value("${init.systemName}")
    private String systemName;
    @Resource
    private SysMenuService sysMenuService;

    @Value("${resource.systempath}")
    private String systempath;



    @GetMapping("/{system}/{id}")
    public String edit(@PathVariable String system,@PathVariable String id, Model model,HttpServletRequest request){
        request.getSession().setAttribute("systemName", systemName);
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/edit/"+system+"/"+id);
            return "login";
        }
        List<SysMenu> menuList = sysMenuService.getMenuTree(system);

        Long activeId = null;
        SysMenu activeMenu = null;

        String title = "";

        if (menuList != null && menuList.size() > 0 && StringUtils.isNotEmpty(id)) {
            for(SysMenu menu : menuList){
                for(SysMenu sMenu: menu.getSubMenus()){
                    if (sMenu.getMenuId().intValue() == Integer.parseInt(id)){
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
        model.addAttribute("system", system);
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());
        return "edit";
    }





    @PostMapping("/saveOrEdit")
    @ResponseBody
    public R saveOrEdit(String system,String menuId,String content,HttpServletRequest request){
        String path = systempath + system + "/"+menuId+".md";
        FileUtil.writeUtf8String(content, path);
        return R.ok("文件保存成功");
    }



}
