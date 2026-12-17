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
@TableName("Observation_Station")
@ApiModel(value = "观测站点")
public class Observation_Station implements Serializable {
    @JSONField(ordinal = 1, name = "district_station")
    @JsonProperty(value = "district_station")
//    @TableField(value = "district_station")
    @TableId(value = "district_station", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("区站号")
    private String district_station;

    @JSONField(ordinal = 2, name = "province")
    @JsonProperty(value = "province")
    @TableField(value = "province")
    @ApiModelProperty("观测点位于省份")
    private String province;

    @JSONField(ordinal = 3, name = "station_name")
    @JsonProperty(value = "station_name")
    @TableField(value = "station_name")
    @ApiModelProperty("观测站点名称")
    private String station_name;

    @JSONField(ordinal = 4, name = "lat")
    @JsonProperty(value = "lat")
    @TableField(value = "lat")
    @ApiModelProperty("观测站点所处纬度（度分）")
    private String lat;

    @JSONField(ordinal = 5, name = "lon")
    @JsonProperty(value = "lon")
    @TableField(value = "lon")
    @ApiModelProperty("观测站点所处经度（度分）")
    private String lon;

    @JSONField(ordinal = 6, name = "pressure_sensor_sea_level")
    @JsonProperty(value = "pressure_sensor_sea_level")
    @TableField(value = "pressure_sensor_sea_level")
    @ApiModelProperty("气压传感器拔海高度（米）")
    private String pressure_sensor_sea_level;

    @JSONField(ordinal = 7, name = "observation_site_elevation")
    @JsonProperty(value = "observation_site_elevation")
    @TableField(value = "observation_site_elevation")
    @ApiModelProperty("观测场拔海高度（米）")
    private String observation_site_elevation;

}
