package com.bookreader.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bookreader.entity.SysMenu;
import com.bookreader.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author gaolong.xie
 * @date 2025/11/6
 * @description
 */
@Mapper
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> getMenuList();
}
