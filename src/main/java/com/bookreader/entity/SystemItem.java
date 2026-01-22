package com.bookreader.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author gaolong.xie
 * @date 2025/12/29
 * @description
 */
@Data
public class SystemItem implements Serializable {

    private int index;

    private String name;

    private String icon;

    private String color;

    private String path;
}
