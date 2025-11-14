package com.bookreader.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@TableName("sys_menu")
@Data
public class SysMenu {

    @TableId
    private Long menuId;

    private String menuName;

    private Long parentId;

    private int sortNum;

    private String content;

    @TableField(exist = false)
    private boolean active;

    @TableField(exist = false)
    private List<SysMenu> subMenus;
}
