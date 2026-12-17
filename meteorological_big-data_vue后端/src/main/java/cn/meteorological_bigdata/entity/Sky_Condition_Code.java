package cn.meteorological_bigdata.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName(value = "Sky_Condition_Code")
@ApiModel(value = "天空条件总覆盖范围代码")
public class Sky_Condition_Code implements Serializable {
    @JSONField(ordinal = 1, name = "tktjzfgfwdmid")
    @JsonProperty(value = "tktjzfgfwdmid")
//    @TableField(value = "tktjzfgfwdmid")
    @TableId(value = "tktjzfgfwdmid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("天空条件总覆盖范围代码id")
    private String tktjzfgfwdmid;

    @JSONField(ordinal = 2, name = "adddate")
    @JsonProperty(value = "adddate")
    @TableField(value = "adddate")
    @ApiModelProperty("添加入数据库时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private LocalDateTime adddate;

    @JSONField(ordinal = 3, name = "updatedate")
    @JsonProperty(value = "updatedate")
    @TableField(value = "updatedate")
    @ApiModelProperty("更新数据库时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private LocalDateTime updatedate;

    @JSONField(ordinal = 4, name = "observation_date")
    @JsonProperty(value = "observation_date")
    @TableField(value = "observation_date")
    @ApiModelProperty("观测时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private LocalDateTime observation_date;

    @JSONField(ordinal = 5, name = "observation_year")
    @JsonProperty(value = "observation_year")
    @TableField(value = "observation_year")
    @ApiModelProperty("观测年")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private int observation_year;

    @JSONField(ordinal = 6, name = "observation_month")
    @JsonProperty(value = "observation_month")
    @TableField(value = "observation_month")
    @ApiModelProperty("观测月")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private int observation_month;

    @JSONField(ordinal = 7, name = "observation_day")
    @JsonProperty(value = "observation_day")
    @TableField(value = "observation_day")
    @ApiModelProperty("观测日")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private int observation_day;

    @JSONField(ordinal = 8, name = "observation_hour")
    @JsonProperty(value = "observation_hour")
    @TableField(value = "observation_hour")
    @ApiModelProperty("观测小时")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private int observation_hour;

    @JSONField(ordinal = 9, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
    @TableField(value = "sky_condition_code")
    @ApiModelProperty("天空条件总覆盖范围代码")
    private String sky_condition_code;

    @JSONField(ordinal = 10, name = "district_station")
    @JsonProperty(value = "district_station")
    @TableField(value = "district_station")
    @ApiModelProperty("区站号")
    private String district_station;
}
