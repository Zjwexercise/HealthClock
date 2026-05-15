package com.health.clock.mapper;

import com.health.clock.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User login(@Param("username") String username, @Param("password") String password);
    User findByUsername(@Param("username") String username);
    int insert(User user);
    int deleteById(@Param("id") Long id);
    int update(User user);
}