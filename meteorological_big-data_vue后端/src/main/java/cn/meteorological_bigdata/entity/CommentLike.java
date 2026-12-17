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

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("CommentLike")
@ApiModel(value = "评论的点赞")
public class CommentLike {

    @JSONField(ordinal = 1, name = "clid")
    @JsonProperty(value = "clid")
    @TableId(value = "clid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("评论中点赞id")
    private String clid;

    @JSONField(ordinal = 2, name = "commentid")
    @JsonProperty(value = "commentid")
    @TableField(value = "commentid")
    @ApiModelProperty("评论中所属点赞id")
    private String commentid;


    @JSONField(ordinal = 4, name = "uid")
    @JsonProperty(value = "uid")
    @TableField(value = "uid")
    @ApiModelProperty("评论中所属用户id")
    private String uid;

    @JSONField(ordinal = 5, name = "adddate")
    @JsonProperty(value = "adddate")
    @TableField(value = "adddate")
    @ApiModelProperty("新增时间")
    private LocalDateTime adddate;

    @JSONField(ordinal = 6, name = "updatedate")
    @JsonProperty(value = "updatedate")
    @TableField(value = "updatedate")
    @ApiModelProperty("更新时间")
    private LocalDateTime updatedate;


}
