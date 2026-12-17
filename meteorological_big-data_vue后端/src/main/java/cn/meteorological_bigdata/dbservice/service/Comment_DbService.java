package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.Comment_mapper;
import cn.meteorological_bigdata.entity.Comment;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Comment_DbService extends ServiceImpl<Comment_mapper, Comment> {
    public List<Comment> selectByPostId(String postid) {
        return baseMapper.selectByPostId(postid);
    }
}
