package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.Post_mapper;
import cn.meteorological_bigdata.entity.Dao.PostDao;
import cn.meteorological_bigdata.entity.Post;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.WebService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Post_DbService extends ServiceImpl<Post_mapper, Post> {
}
