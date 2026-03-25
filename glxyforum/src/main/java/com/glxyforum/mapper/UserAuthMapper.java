package com.glxyforum.mapper;

import com.glxyforum.pojo.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserAuthMapper {

    @Insert("insert into user(username,password,email,avatar_url,signature,create_time,update_time,status) values(#{username},#{password},#{email},#{avatarUrl},#{signature},#{createTime},#{updateTime},#{status})")
    @Options(useGeneratedKeys = true, keyProperty = "userId") // 新增：获取自增主键并赋值到user的userId字段
    void register(User user);

    @Select("select * from user where email = #{email}")
    User selectByEmail(String email);

    // 新增：注册前校验邮箱是否存在
    @Select("select count(1) from user where email = #{email}")
    int countByEmail(String email);
}
