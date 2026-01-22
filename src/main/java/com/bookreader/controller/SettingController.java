package com.bookreader.controller;

import cn.hutool.core.io.FileUtil;
import com.bookreader.entity.SystemItem;
import com.bookreader.utils.JarPathUtils;
import com.bookreader.utils.R;
import com.bookreader.utils.SystemConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author gaolong.xie
 * @date 2026/1/21
 * @description 系统设置控制器
 */
@Controller
@RequestMapping("/setting")
@Slf4j
public class SettingController {

    @Resource
    private SystemConfig systemConfig;

    /**
     * 获取知识库数据目录路径
     */
    private String getSystemDataPath(String system) {
        return JarPathUtils.getJarDirectory() + "/data/" + system;
    }

    /**
     * 设置页面
     */
    @GetMapping
    public String setting(Model model, HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return "login";
        }
        // 初始化配置
        systemConfig.initConfig();
        systemConfig.initTitle();

        // 获取标题
        String title = systemConfig.getConfig().get("title");
        String username = systemConfig.getConfig().get("username");

        // 获取知识库列表
        List<SystemItem> systems = systemConfig.getSystemItems();

        model.addAttribute("title", title);
        model.addAttribute("username", username);
        model.addAttribute("systems", systems);

        return "settings";
    }

    /**
     * 获取设置数据
     */
    @GetMapping("/data")
    @ResponseBody
    public R getSettingData(HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }
        systemConfig.initConfig();

        Map<String, Object> data = new HashMap<>();
        data.put("title", systemConfig.getConfig().get("title"));
        data.put("sysColor", systemConfig.getConfig().get("sysColor"));
        data.put("systems", systemConfig.getSystemItems());

        return R.ok(data);
    }

    /**
     * 修改标题
     */
    @PostMapping("/updateTitle")
    @ResponseBody
    public R updateTitle(@RequestParam String title,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }
        if (title == null || title.trim().isEmpty()) {
            return R.error("标题不能为空");
        }
        systemConfig.updateTitle(title.trim());
        return R.ok("标题修改成功");
    }

    /**
     * 修改系统配色
     */
    @PostMapping("/updateSysColor")
    @ResponseBody
    public R updateSysColor(@RequestParam String sysColor,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }
        if (sysColor == null || sysColor.trim().isEmpty()) {
            return R.error("系统配色不能为空");
        }
        // 验证十六进制颜色格式
        if (!sysColor.matches("^#[0-9a-fA-F]{6}$")) {
            return R.error("颜色格式不正确，请使用十六进制格式，如 #31b0d5");
        }
        systemConfig.updateSysColor(sysColor.trim());
        return R.ok("系统配色修改成功");
    }

    /**
     * 修改密码
     */
    @PostMapping("/updatePassword")
    @ResponseBody
    public R updatePassword(@RequestParam String oldPassword, @RequestParam String newPassword,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }

        if (oldPassword == null || newPassword == null || oldPassword.trim().isEmpty() || newPassword.trim().isEmpty()) {
            return R.error("密码不能为空");
        }
        String dbPassword = systemConfig.getConfig().get("password");
        if (!oldPassword.equals(dbPassword)) {
            return R.error("原始密码错误");
        }
        boolean success = systemConfig.updatePassword(oldPassword, newPassword);
        if (success) {
            return R.ok("密码修改成功");
        } else {
            return R.error("旧密码错误");
        }
    }

    /**
     * 添加知识库
     */
    @PostMapping("/addSystem")
    @ResponseBody
    public R addSystem(@RequestBody SystemItem systemItem,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }
        if (systemItem.getName() == null || systemItem.getName().trim().isEmpty()) {
            return R.error("知识库名称不能为空");
        }
        if (systemItem.getPath() == null || systemItem.getPath().trim().isEmpty()) {
            return R.error("知识库路径不能为空");
        }
        if (systemItem.getIcon() == null || systemItem.getIcon().trim().isEmpty()) {
            return R.error("请选择图标");
        }
        if (systemItem.getColor() == null || systemItem.getColor().trim().isEmpty()) {
            return R.error("请选择颜色");
        }

        // 创建知识库数据目录
        String dataPath = getSystemDataPath(systemItem.getPath());
        if (!FileUtil.exist(dataPath)) {
            FileUtil.mkdir(dataPath);
            log.info("创建知识库数据目录: {}", dataPath);
        }

        systemConfig.addSystemItem(systemItem);

        // 重新加载配置以获取最新列表
        systemConfig.initConfig();

        Map<String, Object> data = new HashMap<>();
        data.put("systems", systemConfig.getSystemItems());
        return R.ok(data).put("msg", "知识库添加成功");
    }

    /**
     * 更新知识库
     */
    @PostMapping("/updateSystem")
    @ResponseBody
    public R updateSystem(@RequestBody SystemItem systemItem,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }

        int index = systemItem.getIndex();

        if (systemItem == null) {
            return R.error("知识库数据不能为空");
        }
        if (systemItem.getName() == null || systemItem.getName().trim().isEmpty()) {
            return R.error("知识库名称不能为空");
        }
        if (systemItem.getPath() == null || systemItem.getPath().trim().isEmpty()) {
            return R.error("知识库路径不能为空");
        }
        if (systemItem.getIcon() == null || systemItem.getIcon().trim().isEmpty()) {
            return R.error("请选择图标");
        }
        if (systemItem.getColor() == null || systemItem.getColor().trim().isEmpty()) {
            return R.error("请选择颜色");
        }

        // 获取原始知识库
        List<SystemItem> systems = systemConfig.getSystemItems();
        if (index < 0 || index >= systems.size()) {
            return R.error("知识库不存在");
        }
        SystemItem oldSystem = systems.get(index);

        // 如果path改变了，重命名数据目录
        if (!oldSystem.getPath().equals(systemItem.getPath())) {
            String oldPath = getSystemDataPath(oldSystem.getPath());
            String newPath = getSystemDataPath(systemItem.getPath());

            File oldDir = new File(oldPath);
            File newDir = new File(newPath);

            if (oldDir.exists()) {
                if (newDir.exists()) {
                    return R.error("目标路径已存在，无法重命名");
                }
                boolean renamed = oldDir.renameTo(newDir);
                if (renamed) {
                    log.info("重命名知识库数据目录: {} -> {}", oldPath, newPath);
                } else {
                    return R.error("重命名数据目录失败");
                }
            } else {
                // 旧目录不存在，创建新目录
                FileUtil.mkdir(newPath);
                log.info("创建新知识库数据目录: {}", newPath);
            }
        }

        systemConfig.updateSystemItem(index, systemItem);

        // 重新加载配置以获取最新列表
        systemConfig.initConfig();

        Map<String, Object> data = new HashMap<>();
        data.put("systems", systemConfig.getSystemItems());
        return R.ok(data).put("msg", "知识库更新成功");
    }

    /**
     * 删除知识库
     */
    @PostMapping("/deleteSystem")
    @ResponseBody
    public R deleteSystem(@RequestParam String path,HttpServletRequest request) {
        Object loginName = request.getSession().getAttribute("username");
        if (loginName == null){
            request.getSession().setAttribute("url", "/setting");
            return R.error("请先登录");
        }
        if (path == null || path.trim().isEmpty()) {
            return R.error("路径不能为空");
        }

        // 删除整个数据目录
        String dataPath = getSystemDataPath(path);
        File dataDir = new File(dataPath);

        if (dataDir.exists()) {
            boolean deleted = FileUtil.del(dataDir);
            if (deleted) {
                log.info("删除知识库数据目录: {}", dataPath);
            } else {
                return R.error("删除数据目录失败");
            }
        }

        // 从配置中删除
        List<SystemItem> systems = systemConfig.getSystemItems();
        systems.removeIf(item -> item.getPath().equals(path));
        systemConfig.saveConfig();
        systemConfig.initConfig();

        Map<String, Object> data = new HashMap<>();
        data.put("systems", systemConfig.getSystemItems());
        return R.ok(data).put("msg", "知识库删除成功");
    }
}
