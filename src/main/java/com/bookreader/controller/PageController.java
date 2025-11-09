package com.bookreader.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author gaolong.xie
 * @date 2025/11/5
 * @description
 */
@Controller
public class PageController {

    @GetMapping("/md")
    public String mdPage() {
        return "md";   // 返回模板
    }
}
