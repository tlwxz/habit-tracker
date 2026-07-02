package com.habittracker.mapper;

import com.habittracker.entity.Admin;
import org.apache.ibatis.annotations.*;

@Mapper
public interface AdminMapper {

    @Insert("INSERT INTO admins(username, password, role, created_at) " +
            "VALUES(#{username}, #{password}, #{role}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Admin admin);

 //   @Select("SELECT * FROM admins WHERE username = #{username}")
    Admin findByUsername(String username);

    @Select("SELECT * FROM admins WHERE id = #{id}")
    Admin findById(Long id);
}