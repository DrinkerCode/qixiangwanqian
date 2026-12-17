package cn.meteorological_bigdata.entity.untilEntity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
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

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "导入ExcelDao中间过渡层")
public class Import_Excel implements Serializable {

    @JSONField(ordinal = 1, name = "observation_date")
    @JsonProperty(value = "observation_date")
    @ApiModelProperty("观测时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public LocalDateTime observation_date;

    @JSONField(ordinal = 2, name = "observation_year")
    @JsonProperty(value = "observation_year")
    @ApiModelProperty("观测年")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public int observation_year;

    @JSONField(ordinal = 3, name = "observation_month")
    @JsonProperty(value = "observation_month")
    @ApiModelProperty("观测月")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public int observation_month;

    @JSONField(ordinal = 4, name = "observation_day")
    @JsonProperty(value = "observation_day")
    @ApiModelProperty("观测日")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public int observation_day;

    @JSONField(ordinal = 5, name = "observation_hour")
    @JsonProperty(value = "observation_hour")
    @ApiModelProperty("观测小时")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public int observation_hour;

    @JSONField(ordinal = 6, name = "spatial_temperature")
    @JsonProperty(value = "spatial_temperature")
    @ApiModelProperty("空间温度（单位：摄氏度）")
    public String spatial_temperature;

    @JSONField(ordinal = 7, name = "dewpoint_temperature")
    @JsonProperty(value = "dewpoint_temperature")
    @ApiModelProperty("露点温度（单位：摄氏度）")
    public String dewpoint_temperature;

    @JSONField(ordinal = 8, name = "sea_level_pressure")
    @JsonProperty(value = "sea_level_pressure")
    @ApiModelProperty("海平面压力（单位：百帕斯卡）")
    public String sea_level_pressure;

    @JSONField(ordinal = 9, name = "wind_direction")
    @JsonProperty(value = "wind_direction")
    @ApiModelProperty("风向（单位：角度）")
    private String wind_direction;

    @JSONField(ordinal = 10, name = "wind_speed")
    @JsonProperty(value = "wind_speed")
    @ApiModelProperty("风速（单位：米每秒）")
    private String wind_speed;

    @JSONField(ordinal = 11, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
    @ApiModelProperty("天空条件总覆盖范围代码")
    private String sky_condition_code;


    @JSONField(ordinal = 12, name = "liquid_precipitation_one_hour")
    @JsonProperty(value = "liquid_precipitation_one_hour")
    @ApiModelProperty("液体沉淀深度尺寸-一小时持续时间（单位：毫米）")
    private String liquid_precipitation_one_hour;

    @JSONField(ordinal = 13, name = "liquid_precipitation_six_hour")
    @JsonProperty(value = "liquid_precipitation_six_hour")
    @ApiModelProperty("液体沉淀深度尺寸-六小时持续时间（单位：毫米）")
    private String liquid_precipitation_six_hour;

}
