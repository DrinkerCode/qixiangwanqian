package cn.meteorological_bigdata.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Transient;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("Post")
@ApiModel(value = "帖子")
public class Post implements Serializable {
    @JSONField(ordinal = 1, name = "postid")
    @JsonProperty(value = "postid")
    @TableId(value = "postid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("帖子id")
    public String postid;

    @JSONField(ordinal = 2, name = "title")
    @JsonProperty(value = "title")
    @TableField(value = "title")
    @ApiModelProperty("帖子题目")
    public String title;

    @JSONField(ordinal = 3, name = "content")
    @JsonProperty(value = "content")
    @TableField(value = "content")
    @ApiModelProperty("帖子内容")
    public String content;

    @JSONField(ordinal = 4, name = "uid")
    @JsonProperty(value = "uid")
    @TableField(value = "uid")
    @ApiModelProperty("帖子所属用户")
    public String uid;

    @JSONField(ordinal = 5, name = "islike")
    @JsonProperty(value = "islike")
    @TableField(value = "islike")
    @ApiModelProperty("当前用户是否已经点赞")
    public int islike;

    @JSONField(ordinal = 6, name = "likecount")
    @JsonProperty(value = "likecount")
    @TableField(value = "likecount")
    @ApiModelProperty("点赞数")
    public int likecount;

    @JSONField(ordinal = 7, name = "commentcount")
    @JsonProperty(value = "commentcount")
    @TableField(value = "commentcount")
    @ApiModelProperty("评论数")
    public int commentcount;

    @JSONField(ordinal = 8, name = "isCurrentUserPost")
    @JsonProperty(value = "isCurrentUserPost")
    @TableField(value = "isCurrentUserPost")
    @ApiModelProperty("该帖子是否属于该用户")
    public String isCurrentUserPost;

    @JSONField(ordinal = 9, name = "adddate")
    @JsonProperty(value = "adddate")
    @TableField(value = "adddate")
    @ApiModelProperty("新增日期")
    public LocalDateTime adddate;

    @JSONField(ordinal = 10, name = "updatedate")
    @JsonProperty(value = "updatedate")
    @TableField(value = "updatedate")
    @ApiModelProperty("更新日期")
    public LocalDateTime updatedate;
}
