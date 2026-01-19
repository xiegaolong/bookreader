package com.bookreader.utils;

import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

/**
 * @author gaolong.xie
 * @date 2026/1/19
 * @description
 */
public class JarPathUtils {




    /**
     * 获取当前JAR文件所在目录（最可靠的方法）
     * @return JAR文件所在目录的绝对路径
     */
    public static String getJarDirectory() {
        try {
            // 获取当前类的ClassLoader
            ClassLoader classLoader = JarPathUtils.class.getClassLoader();
            if (classLoader == null) {
                classLoader = ClassLoader.getSystemClassLoader();
            }

            URL url = classLoader.getResource("");
            if (url == null) {
                // 尝试通过保护域获取
                url = JarPathUtils.class.getProtectionDomain().getCodeSource().getLocation();
            }

            if (url == null) {
                throw new IllegalStateException("无法获取JAR文件位置");
            }

            String protocol = url.getProtocol();

            if ("file".equals(protocol)) {
                // 开发环境：IDE中运行
                File file = new File(url.toURI());
                if (file.isDirectory()) {
                    // 返回classes目录的上级目录（项目根目录）
                    return file.getParentFile().getParentFile().getAbsolutePath();
                } else {
                    // JAR包运行
                    return file.getParentFile().getAbsolutePath();
                }
            } else if ("jar".equals(protocol)) {
                // JAR包中运行
                String path = url.getPath();
                int exclamation = path.indexOf('!');
                if (exclamation != -1) {
                    path = path.substring(0, exclamation);
                }
                if (path.startsWith("file:")) {
                    path = path.substring(5);
                }
                File jarFile = new File(path);
                return jarFile.getParentFile().getAbsolutePath();
            }

            throw new IllegalStateException("不支持的协议: " + protocol);

        } catch (URISyntaxException e) {
            throw new RuntimeException("获取JAR目录失败", e);
        }
    }

    /**
     * 判断当前是否在JAR包中运行
     */
    public static boolean isRunningInJar() {
        URL url = JarPathUtils.class.getResource("");
        return url != null && "jar".equals(url.getProtocol());
    }

    /**
     * 获取资源文件的绝对路径（无论是在JAR内还是文件系统中）
     */
    public static String getResourcePath(String resourcePath) {
        try {
            ClassPathResource resource = new ClassPathResource(resourcePath);
            return resource.getURL().getPath();
        } catch (Exception e) {
            return Paths.get(getJarDirectory(), resourcePath).toString();
        }
    }
}
