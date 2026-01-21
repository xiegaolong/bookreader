package com.bookreader.controller;

import com.bookreader.dto.ShareDto;
import com.bookreader.entity.SysMenu;
import com.bookreader.service.SysMenuService;
import com.bookreader.utils.CacheUtils;
import com.bookreader.utils.SystemConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
@Controller
@RequestMapping("/share")
@Slf4j
public class ShareController {

    @Resource
    private SysMenuService sysMenuService;
    @Resource
    private SystemConfig systemConfig;

    @ResponseBody
    @GetMapping("/getShareUrl")
    public String getShareUrl(String system, String id,Model model, HttpServletRequest request){
        String key = CacheUtils.generateKey();
        System.out.println(key);
        CacheUtils.put(key,new ShareDto(system,id));
        // 构建完整URL
        String scheme = request.getScheme(); // http
        String serverName = request.getServerName(); // localhost or IP
        int serverPort = request.getServerPort(); // 8080
        String contextPath = request.getContextPath(); // /bookreader or empty

        String fullUrl = scheme + "://" + serverName + ":" + serverPort + contextPath + "/share/" + key;
        return fullUrl;
    }

    @GetMapping("/{key}")
    public String view(@PathVariable String key, Model model, HttpServletRequest request){
        boolean flag = CacheUtils.containsKey(key);
        if (!flag){
            return "noauth";
        }
        ShareDto dto = CacheUtils.get(key);
        String system = dto.getSystem();
        String id = dto.getId();
        systemConfig.initTitle();
        //获取菜单列表
        //menuList 中不包含content属性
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
        model.addAttribute("content", activeMenu == null ? "" : activeMenu.getContent());
        return "share";
    }
}
