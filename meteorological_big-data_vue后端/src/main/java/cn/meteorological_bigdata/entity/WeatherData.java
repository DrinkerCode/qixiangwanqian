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
@ApiModel(value = "气象数据总体概括")
public class WeatherData implements Serializable {
    @JSONField(ordinal = 1, name = "weatherdataid")
    @JsonProperty(value = "weatherdataid")
//    @TableField(value = "weatherdataid")
    @TableId(value = "weatherdataid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("气象数据总体概括id")
    private String weatherdataid;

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

    @JSONField(ordinal = 7, name = "kjwdid")
    @JsonProperty(value = "kjwdid")
    @TableField(value = "kjwdid")
    @ApiModelProperty("空间温度id")
    private String kjwdid;

    @JSONField(ordinal = 8, name = "ldwdid")
    @JsonProperty(value = "ldwdid")
    @TableField(value = "ldwdid")
    @ApiModelProperty("露点温度id")
    private String ldwdid;

    @JSONField(ordinal = 9, name = "hpmylid")
    @JsonProperty(value = "hpmylid")
    @TableField(value = "hpmylid")
    @ApiModelProperty("海平面压力id")
    private String hpmylid;

    @JSONField(ordinal = 10, name = "fxid")
    @JsonProperty(value = "fxid")
    @TableField(value = "fxid")
    @ApiModelProperty("风向id")
    private String fxid;

    @JSONField(ordinal = 11, name = "fsid")
    @JsonProperty(value = "fsid")
    @TableField(value = "fsid")
    @ApiModelProperty("风速id")
    private String fsid;

    @JSONField(ordinal = 12, name = "tktjzfgfwdmid")
    @JsonProperty(value = "tktjzfgfwdmid")
    @TableField(value = "tktjzfgfwdmid")
    @ApiModelProperty("天空条件总覆盖范围代码id")
    private String tktjzfgfwdmid;

    @JSONField(ordinal = 13, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
    @TableField(value = "sky_condition_code")
    @ApiModelProperty("天空条件总覆盖范围代码注释id")
    private String sky_condition_code;

    @JSONField(ordinal = 14, name = "ytcdxdcconehourid")
    @JsonProperty(value = "ytcdxdcconehourid")
    @TableField(value = "ytcdxdcconehourid")
    @ApiModelProperty("液体沉淀深度尺寸-一小时持续时间id")
    private String ytcdxdcconehourid;

    @JSONField(ordinal = 15, name = "ytcdxdccsixhourid")
    @JsonProperty(value = "ytcdxdccsixhourid")
    @TableField(value = "ytcdxdccsixhourid")
    @ApiModelProperty("液体沉淀深度尺寸-六小时持续时间id")
    private String ytcdxdccsixhourid;

    @JSONField(ordinal = 16, name = "district_station")
    @JsonProperty(value = "district_station")
    @TableField(value = "district_station")
    @ApiModelProperty("观测站点id")
    private String district_station;

    @JSONField(ordinal = 17, name = "stationid")
    @JsonProperty(value = "stationid")
    @TableField(value = "stationid")
    @ApiModelProperty("站点ID和站点名、经纬度的对应关系id")
    private String stationid;
}
