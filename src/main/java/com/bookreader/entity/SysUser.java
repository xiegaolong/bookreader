package com.bookreader.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@Data
@TableName("sys_user")
public class SysUser {

    @TableId
    private Long userId;

    private String username;

    private String userPwd;
}
