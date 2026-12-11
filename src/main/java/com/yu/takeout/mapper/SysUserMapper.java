package com.yu.takeout.mapper;

import com.mybatisflex.core.BaseMapper;
import com.yu.takeout.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 用户信息 Mapper
 * @author Yu
 * @since 1.0.0
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    @Select("""
            SELECT * FROM sys_user
            WHERE user_name = #{userName}
              AND is_deleted = 0
            LIMIT 1
            """)
    SysUser findByUserName(@Param("userName") String userName);
}