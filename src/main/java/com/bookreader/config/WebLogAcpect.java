package com.bookreader.config;

import com.alibaba.fastjson2.JSON;
import com.bookreader.utils.HttpContextUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * @author: xiegaolong
 * @date: 2019-11-21 14:50
 */
@Aspect
@Component
@Slf4j
public class WebLogAcpect {


    @Pointcut("execution(public * com.bookreader..*.controller..*.*(..))")
    public void webLog(){
        // document why this method is empty
    }



    @Before("webLog() ")
    public void doBefore(JoinPoint joinPoint) throws Exception{
        String method = HttpContextUtils.getHttpServletRequest().getMethod();
        if ("GET".equalsIgnoreCase(method) || "POST".equalsIgnoreCase(method)){
            log.info("Request URL = {} ,params = {}",  HttpContextUtils.getHttpServletRequest().getServletPath(), JSON.toJSONString(getRequestParam()));
        }

    }



    private Map<String,String> getRequestParam(){
        HttpServletRequest request = HttpContextUtils.getHttpServletRequest();
        Map<String,String> params = new HashMap<>(16);
        Map<String, String[]> parameterMap = request.getParameterMap();
        for(Map.Entry<String,String[]> entry : parameterMap.entrySet()){
            String key = entry.getKey();
            if (StringUtils.isNotEmpty(parameterMap.get(key)[0])){
                params.put(key,parameterMap.get(key)[0]);
            }
        }
        return params;
    }

}
