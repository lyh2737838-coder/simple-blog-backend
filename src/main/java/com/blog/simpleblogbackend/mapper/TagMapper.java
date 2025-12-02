package com.blog.simpleblogbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.simpleblogbackend.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    // 基础CRUD已实现
    @Select("SELECT id, name FROM tags ORDER BY id DESC")
    List<Tag> selectAllTags();

    @Select("SELECT id, name FROM tags WHERE name = #{name}")
    Tag selectTagByName(@Param("name") String name);
}