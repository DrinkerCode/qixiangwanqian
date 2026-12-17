package cn.meteorological_bigdata.dbservice.mapper;

import cn.meteorological_bigdata.entity.Comment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface Comment_mapper extends BaseMapper<Comment> {
    @Select("SELECT * FROM Comment WHERE postid = #{postid}")
    List<Comment> selectByPostId(@Param("postid") String postid);
}
