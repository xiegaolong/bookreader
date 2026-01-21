package com.bookreader.listener;

import com.bookreader.utils.JarPathUtils;
import com.bookreader.utils.SystemConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * 系统初始化监听类，清除Token
 * 只有生产环境才生效
 * @author xiegaolong
 * @date 2020/11/26
 */
@Component
@Slf4j
public class ApplicationEventListener implements ApplicationListener<ApplicationEvent> {

    @Autowired
    private SystemConfig systemConfig;

    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        try {

            if (event instanceof ApplicationReadyEvent){
                systemConfig.initConfig();

                log.info("系统初始化成功");
                log.info("当前系统目录:{}", JarPathUtils.getJarDirectory());
            }

        } catch (Exception e) {
            e.printStackTrace();
            log.error("初始化系统失败");
        }
    }
}
