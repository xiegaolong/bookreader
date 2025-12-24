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
 * @date 2025/11/10
 * @description
 */
@Controller
@RequestMapping("/")
@Slf4j
public class IndexController {


    @Resource
    private SysMenuService sysMenuService;

    @Value("${init.systemName}")
    private String systemName;
    @Value("${init.username}")
    private String dbusername;

    @Value("${init.password}")
    private String dbpassword;


    @RequestMapping("/")
    public String index(Model model, HttpServletRequest request){

        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/");
            return "login";
        }
        //获取菜单列表
        //menuList 中不包含content属性
        List<SysMenu> menuList = sysMenuService.getMenuTree();

        //设置第一个子菜单为默认选中
        Long activeId = null;
        SysMenu activeMenu = null;
        String title = "";
        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                if (menu.getParentId() == 0L && menu.getSubMenus() != null && menu.getSubMenus().size() > 0){
                    menu.setActive(true);
                    menu.getSubMenus().get(0).setActive(true);
                    activeId = menu.getSubMenus().get(0).getMenuId();
                    title = menu.getSubMenus().get(0).getMenuName();
                    break;
                }
            }
        }
        if (activeId != null){
            activeMenu = sysMenuService.findById(activeId);
        }
        request.getSession().setAttribute("title", title);
        request.getSession().setAttribute("systemName", systemName);
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());


        return "view";
    }



    @GetMapping("/view/{id}.md")
    public String view(@PathVariable Long id, Model model,HttpServletRequest request){

        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/view/"+id+".md");
            return "login";
        }
        //获取菜单列表
        //menuList 中不包含content属性
        List<SysMenu> menuList = sysMenuService.getMenuTree();

        Long activeId = null;
        SysMenu activeMenu = null;

        String title = "";

        if (menuList != null && menuList.size() > 0) {
            for(SysMenu menu : menuList){
                for(SysMenu sMenu: menu.getSubMenus()){
                    if (sMenu.getMenuId().intValue() == id.intValue()){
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
            activeMenu = sysMenuService.findById(activeId);
        }
        request.getSession().setAttribute("title", title);
        request.getSession().setAttribute("systemName", systemName);
        model.addAttribute("menuList", menuList);
        model.addAttribute("activeId", activeId);
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());
        return "view";
    }


    @GetMapping("/edit/{id}.md")
    public String edit(@PathVariable Long id,Model model, HttpServletRequest request){
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/edit/"+id+".md");
            return "login";
        }
        view(id,model,request);
        return "edit";
    }

    @GetMapping("/editMode/")
    public String editMode(Model model, HttpServletRequest request){
        Object username = request.getSession().getAttribute("username");
        if (username == null){
            request.getSession().setAttribute("url", "/editMode");
            return "login";
        }
        index(model,request);
        return "edit";
    }



    @PostMapping("/saveOrEdit")
    @ResponseBody
    public R saveOrEdit(SysMenu menu){

        log.info("保存或修改菜单：{}", JSON.toJSONString(menu));


        return sysMenuService.writeContent(menu.getMenuId(), menu.getContent());
    }


    @PostMapping("/login")
    @ResponseBody
    public R login(String username, String password,HttpServletRequest request){
        if (dbusername.equals(username) && dbpassword.equals(password)){
            request.getSession().setAttribute("username", username);
            String url = (String) request.getSession().getAttribute("url");
            return R.ok().put("url",url);
        }
        return R.error("账号或密码错误");
    }
}
