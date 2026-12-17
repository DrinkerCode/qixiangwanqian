package cn.meteorological_bigdata.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Transient;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("Comment")
@ApiModel(value = "评论")
public class Comment implements Serializable {
    @JSONField(ordinal = 1, name = "cid")
    @JsonProperty(value = "cid")
    @TableId(value = "cid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("评论id")
    public String cid;

    @JSONField(ordinal = 2, name = "content")
    @JsonProperty(value = "content")
    @TableField(value = "content")
    @ApiModelProperty("评论内容")
    public String content;

    @JSONField(ordinal = 3, name = "postid")
    @JsonProperty(value = "postid")
    @TableField(value = "postid")
    @ApiModelProperty("评论所属帖子id")
    public String postid;

    @JSONField(ordinal = 4, name = "uid")
    @JsonProperty(value = "uid")
    @TableField(value = "uid")
    @ApiModelProperty("评论所属用户id")
    public String uid;

    @JSONField(ordinal = 5, name = "username")
    @JsonProperty(value = "username")
    @TableField(value = "username")
    @ApiModelProperty("评论所属用户姓名")
    public String username;

    @JSONField(ordinal = 6, name = "parentcommentid")
    @JsonProperty(value = "parentcommentid")
    @TableField(value = "parentcommentid")
    @ApiModelProperty("父级评论id，若无父级则为null")
    public String parentcommentid;

    @JSONField(ordinal = 7, name = "isCurrentUserComment")
    @JsonProperty(value = "isCurrentUserComment")
    @TableField(value = "isCurrentUserComment")
    @ApiModelProperty("该评论是否为该用户")
    public String isCurrentUserComment;

    @JSONField(ordinal = 8, name = "islike")
    @JsonProperty(value = "islike")
    @ApiModelProperty("当前用户是否已经点赞")
    @Transient
    public int islike;

    @JSONField(ordinal = 9, name = "commentlikecount")
    @JsonProperty(value = "commentlikecount")
    @ApiModelProperty("评论中点赞数")
    @Transient
    public int commentlikecount;

    @JSONField(ordinal = 10, name = "adddate")
    @JsonProperty(value = "adddate")
    @TableField(value = "adddate")
    @ApiModelProperty("新增日期")
    public LocalDateTime adddate;

    @JSONField(ordinal = 11, name = "updatedate")
    @JsonProperty(value = "updatedate")
    @TableField(value = "updatedate")
    @ApiModelProperty("更新日期")
    public LocalDateTime updatedate;

//    @JsonIgnore
    @JSONField(ordinal = 12, name = "children")
    @JsonProperty(value = "children")
    @ApiModelProperty("评论的子集")
    @Transient
    @TableField(exist = false)
    public List<Comment> children;
}
