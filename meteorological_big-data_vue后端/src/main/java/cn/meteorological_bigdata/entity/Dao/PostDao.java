package cn.meteorological_bigdata.entity.Dao;

import cn.meteorological_bigdata.entity.Post;
import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "帖子Dao层")
public class PostDao {
    @JSONField(ordinal = 1, name = "post")
    @JsonProperty(value = "post")
    @ApiModelProperty("帖子实体")
    private Post post;

    @JSONField(ordinal = 2, name = "username")
    @JsonProperty(value = "username")
    @ApiModelProperty("用户名称")
    private String username;

}
