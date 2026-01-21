package com.bookreader.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author gaolong.xie
 * @date 2026/1/21
 * @description
 */
@Data
public class ShareDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String system;

    private String id;

    public ShareDto() {
    }

    public ShareDto(String system, String id) {
        this.system = system;
        this.id = id;
    }
}
