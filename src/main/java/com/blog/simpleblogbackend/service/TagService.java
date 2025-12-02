package com.blog.simpleblogbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.simpleblogbackend.entity.Tag;
import java.util.List;

// 继承 IService，获得 save/removeById 等增强方法
public interface TagService extends IService<Tag> {
    List<Tag> getAllTags();       // 查询所有标签（调用 mapper.selectAllTags）
    boolean addTag(Tag tag);      // 添加标签（含去重校验）
    boolean deleteTag(Integer id); // 删除标签（校验是否存在）
    Tag getTagById(Integer id);
    List<String> getNamesByIds(List<Integer> tagIds);// 根据 ID 查询标签
}