package com.bookreader.controller;

import cn.hutool.core.io.FileUtil;
import com.bookreader.utils.JarPathUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * @author gaolong.xie
 * @date 2025/11/14
 * @description
 */
@RestController
@RequestMapping("/resource")
@Slf4j
public class ResourceController {

    private static final String CHARACTER_ENCODING = "UTF-8";
    private static final String CONTENT_TYPE = "application/json; charset=utf-8";
    private static final String SHOWPATH = "/resource/show/";




    @RequestMapping("/upload/{system}")
    public Map<String,Object> upload(@RequestParam("editormd-image-file") MultipartFile file,@PathVariable String system) {
        String savepath = JarPathUtils.getJarDirectory()+"/data/"+system+"/resource/";
        Map<String,Object> map = new HashMap<>();
        try {
            if (!file.isEmpty()) {
                log.info("上传文件：{}", file.getOriginalFilename());
                String filename = file.getOriginalFilename();
                //获取文件后缀
                String suffix = filename.substring(filename.lastIndexOf("."));
                filename = System.currentTimeMillis() + suffix;
                FileUtil.writeBytes(file.getBytes(), savepath + filename);
                String url =  SHOWPATH + system+"/" + filename;

                map.put("success", 1);
                map.put("message", "上传成功");
                map.put("url",   url);
            }
        } catch (IOException e) {
            map.put("success", 0);
            map.put("message", "上传失败："+e.getMessage());
        }

        return map;
    }



    @RequestMapping("/show/{system}/{filename}")
    public void show(@PathVariable String system,@PathVariable String filename, HttpServletResponse response) {
        String savepath = JarPathUtils.getJarDirectory()+"/data/"+system+"/resource/";
        Path path = Paths.get(savepath, filename);
        File tmpFile = path.toFile();

        try (FileInputStream inputStream = new FileInputStream(tmpFile);
             ServletOutputStream outputStream = response.getOutputStream()) {
            filename = new String(filename.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
            response.setHeader("Content-Disposition", "attachment;filename=" + filename);
            IOUtils.copy(inputStream, outputStream);
            outputStream.flush();
        } catch (Exception e) {
            e.printStackTrace();
            setText(response,"文件不存在");
        }
    }


    public static void setText(HttpServletResponse response, String data){
        try {
            response.setCharacterEncoding(CHARACTER_ENCODING);
            response.setContentType(CONTENT_TYPE);
            Writer writer= new BufferedWriter(new OutputStreamWriter(response.getOutputStream()));
            writer.write(data);
            writer.flush();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
