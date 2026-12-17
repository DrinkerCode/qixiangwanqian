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

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("Sky_Condition_Code_Detail")
@ApiModel(value = "天空条件总覆盖范围代码注释")
public class Sky_Condition_Code_Detail implements Serializable {
    @JSONField(ordinal = 1, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
//    @TableField(value = "sky_condition_code")
    @TableId(value = "sky_condition_code")
    @ApiModelProperty("天空条件总覆盖范围代码id")
    private String sky_condition_code;

    @JSONField(ordinal = 2, name = "sky_condition_code_detail")
    @JsonProperty(value = "sky_condition_code_detail")
    @TableField(value = "sky_condition_code_detail")
    @ApiModelProperty("天空条件总覆盖范围代码注释内容")
    private String sky_condition_code_detail;
}
