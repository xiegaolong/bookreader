package com.bookreader.entity;

import lombok.Data;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@Data
public class SysMenu {

    private Long menuId;

    private String menuName;

    private Long parentId;

    private int sortNum;

    private String content;

    private boolean active;

    private List<SysMenu> subMenus;
}
