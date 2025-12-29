package com.bookreader.service;

import com.bookreader.entity.SystemItem;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
public interface SystemService {

    List<SystemItem> getSystems();


    void saveOrEdit(List<SystemItem> systems);
}
