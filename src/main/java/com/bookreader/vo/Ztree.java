package com.bookreader.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author gaolong.xie
 * @date 2026/1/9
 * @description
 */
@Data
public class Ztree implements Serializable {

    private Long id;
    private Long pId;

    private String name;
    private boolean open = false;

    public Ztree() {
    }

    public Ztree(Long id, Long pId, String name, boolean open) {
        this.id = id;
        this.pId = pId;
        this.name = name;
        this.open = open;
    }
}
