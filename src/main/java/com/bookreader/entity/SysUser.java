package com.bookreader.entity;

import lombok.Data;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@Data
public class SysUser {

    private Long userId;

    private String username;

    private String userPwd;
}
