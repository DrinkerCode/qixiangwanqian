package cn.meteorological_bigdata.entity.untilEntity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @program:easyExcel
 * @description:excel导入工具实体类
 * @author:郑迁炜
 * @create:2024/3/1 20:01
 */
@Data
@EqualsAndHashCode
public class easyExcel implements Serializable {

    @JSONField(ordinal = 1, name = "district_station")
    @JsonProperty(value = "district_station")
    @TableField(value = "district_station")
    @ApiModelProperty("区站号")
    public String district_station;

    @JSONField(ordinal = 2, name = "observation_date")
    @JsonProperty(value = "observation_date")
    @TableField(value = "observation_date")
    @ApiModelProperty("观测时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    public LocalDateTime observation_date;

    @JSONField(ordinal = 3, name = "observation_year")
    @JsonProperty(value = "observation_year")
    @TableField(value = "observation_year")
    @ApiModelProperty("观测年")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    public int observation_year;

    @JSONField(ordinal = 4, name = "observation_month")
    @JsonProperty(value = "observation_month")
    @TableField(value = "observation_month")
    @ApiModelProperty("观测月")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    public int observation_month;

    @JSONField(ordinal = 5, name = "observation_day")
    @JsonProperty(value = "observation_day")
    @TableField(value = "observation_day")
    @ApiModelProperty("观测日")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    public int observation_day;

    @JSONField(ordinal = 6, name = "observation_hour")
    @JsonProperty(value = "observation_hour")
    @TableField(value = "observation_hour")
    @ApiModelProperty("观测小时")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    public int observation_hour;

    @JSONField(ordinal = 7, name = "spatial_temperature")
    @JsonProperty(value = "spatial_temperature")
    @TableField(value = "spatial_temperature")
    @ApiModelProperty("空间温度（单位：摄氏度）")
    public String spatial_temperature;

    @JSONField(ordinal = 8, name = "dewpoint_temperature")
    @JsonProperty(value = "dewpoint_temperature")
    @TableField(value = "dewpoint_temperature")
    @ApiModelProperty("露点温度（单位：摄氏度）")
    public String dewpoint_temperature;

    @JSONField(ordinal = 9, name = "sea_level_pressure")
    @JsonProperty(value = "sea_level_pressure")
    @TableField(value = "sea_level_pressure")
    @ApiModelProperty("海平面压力（单位：百帕斯卡）")
    public String sea_level_pressure;

    @JSONField(ordinal = 10, name = "wind_direction")
    @JsonProperty(value = "wind_direction")
    @TableField(value = "wind_direction")
    @ApiModelProperty("风向（单位：角度）")
    public String wind_direction;

    @JSONField(ordinal = 11, name = "wind_speed")
    @JsonProperty(value = "wind_speed")
    @TableField(value = "wind_speed")
    @ApiModelProperty("风速（单位：米每秒）")
    public String wind_speed;

    @JSONField(ordinal = 12, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
    @TableField(value = "sky_condition_code")
    @ApiModelProperty("天空条件总覆盖范围代码")
    public String sky_condition_code;

    @JSONField(ordinal = 13, name = "liquid_precipitation_one_hour")
    @JsonProperty(value = "liquid_precipitation_one_hour")
    @TableField(value = "liquid_precipitation_one_hour")
    @ApiModelProperty("液体沉淀深度尺寸-一小时持续时间（单位：毫米）")
    public String liquid_precipitation_one_hour;

    @JSONField(ordinal = 14, name = "liquid_precipitation_six_hour")
    @JsonProperty(value = "liquid_precipitation_six_hour")
    @TableField(value = "liquid_precipitation_six_hour")
    @ApiModelProperty("液体沉淀深度尺寸-六小时持续时间（单位：毫米）")
    public String liquid_precipitation_six_hour;

}
