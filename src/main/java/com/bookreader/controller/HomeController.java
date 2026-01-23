package com.bookreader.controller;

import com.bookreader.entity.SystemItem;
import com.bookreader.utils.JarPathUtils;
import com.bookreader.utils.R;
import com.bookreader.utils.SystemConfig;
import lombok.extern.slf4j.Slf4j;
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

    @Resource
    private SystemConfig systemConfig;



    @GetMapping("/")
    public String index(Model model, HttpServletRequest request){


        systemConfig.initTitle();

        System.out.println("sessionColor:"+request.getSession().getAttribute("theme"));

        List<SystemItem> systems = systemConfig.getSystemItems();
        model.addAttribute("systems", systems);

        return "home";
    }

    @GetMapping("/logout")
    public String logout(Model model, HttpServletRequest request){

        request.getSession().invalidate();

        return "redirect:/";
    }




    @PostMapping("/login")
    @ResponseBody
    public R login(String username, String password, HttpServletRequest request){
        if (systemConfig.getConfig().get("username").equals(username) && systemConfig.getConfig().get("password").equals(password)){
            request.getSession().setAttribute("username", username);
            String url = (String) request.getSession().getAttribute("url");
            return R.ok().put("url",url);
        }
        return R.error("账号或密码错误");
    }
}
