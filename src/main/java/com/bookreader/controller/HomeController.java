package com.bookreader.controller;

import com.bookreader.entity.SysMenu;
import com.bookreader.entity.SystemItem;
import com.bookreader.service.SystemService;
import com.bookreader.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
@Controller
@RequestMapping("/")
@Slf4j
public class HomeController {
    @Value("${init.systemName}")
    private String systemName;
    @Value("${init.username}")
    private String dbusername;

    @Value("${init.password}")
    private String dbpassword;

    @Resource
    private SystemService systemService;



    @GetMapping("/")
    public String index(Model model, HttpServletRequest request){

        request.getSession().setAttribute("systemName", systemName);

        List<SystemItem> systems = systemService.getSystems();
        model.addAttribute("systems", systems);

        return "home";
    }


    @PostMapping("/login")
    @ResponseBody
    public R login(String username, String password, HttpServletRequest request){
        if (dbusername.equals(username) && dbpassword.equals(password)){
            request.getSession().setAttribute("username", username);
            String url = (String) request.getSession().getAttribute("url");
            return R.ok().put("url",url);
        }
        return R.error("账号或密码错误");
    }
}
