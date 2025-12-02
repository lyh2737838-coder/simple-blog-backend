package com.blog.simpleblogbackend.service.serviceimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.simpleblogbackend.entity.Tag;
import com.blog.simpleblogbackend.mapper.TagMapper;
import com.blog.simpleblogbackend.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {

    private final TagMapper tagMapper;

    @Override
    public List<Tag> getAllTags() {
        return tagMapper.selectAllTags();
    }

    @Override
    public boolean addTag(Tag tag) {
        // 仅校验 name 重复，无需处理时间
        Tag existingTag = tagMapper.selectTagByName(tag.getName());
        if (existingTag != null) {
            return false;
        }
        return save(tag); // 直接保存，无时间字段
    }

    @Override
    public boolean deleteTag(Integer id) {
        return removeById(id);
    }

    @Override
    public Tag getTagById(Integer id) {
        return getById(id);
    }
    @Override
    public List<String> getNamesByIds(List<Integer> tagIds) {
        List<Tag> tagList = tagMapper.selectList(new LambdaQueryWrapper<Tag>().in(Tag::getId, tagIds));
        return tagList.stream()
                .map(Tag::getName)
                .collect(Collectors.toList());
    }
}