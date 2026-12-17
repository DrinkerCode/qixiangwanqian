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

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("tb_Like")
@ApiModel(value = "点赞")
public class Like implements Serializable {
    @JSONField(ordinal = 1, name = "likeid")
    @JsonProperty(value = "likeid")
    @TableId(value = "likeid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("点赞id")
    private String likeid;

    @JSONField(ordinal = 2, name = "postid")
    @JsonProperty(value = "postid")
    @TableField(value = "postid")
    @ApiModelProperty("点赞所属帖子")
    private String postid;

    @JSONField(ordinal = 3, name = "uid")
    @JsonProperty(value = "uid")
    @TableField(value = "uid")
    @ApiModelProperty("点赞所属用户")
    private String uid;

    @JSONField(ordinal = 4, name = "adddata")
    @JsonProperty(value = "adddata")
    @TableField(value = "adddata")
    @ApiModelProperty("新增时间")
    private LocalDateTime adddata;

    @JSONField(ordinal = 5, name = "updatedate")
    @JsonProperty(value = "updatedate")
    @TableField(value = "updatedate")
    @ApiModelProperty("更新时间")
    private LocalDateTime updatedate;
}
