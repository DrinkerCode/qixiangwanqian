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
@TableName(value = "Station_Id_Mapping")
@ApiModel(value = "站点ID和站点名、经纬度的对应关系")
public class Station_Id_Mapping implements Serializable {
    @JSONField(ordinal = 1, name = "stationid")
    @JsonProperty(value = "stationid")
//    @TableField(value = "stationid")
    @TableId(value = "stationid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("站点ID和站点名、经纬度的对应关系id")
    private String stationid;

    @JSONField(ordinal = 2, name = "district_station")
    @JsonProperty(value = "district_station")
    @TableField(value = "district_station")
    @ApiModelProperty("区站号")
    private String district_station;

    @JSONField(ordinal = 3, name = "WBAN")
    @JsonProperty(value = "WBAN")
    @TableField(value = "WBAN")
    @ApiModelProperty("NCDC WBAN编号")
    private String WBAN;

    @JSONField(ordinal = 4, name = "station_name")
    @JsonProperty(value = "station_name")
    @TableField(value = "station_name")
    @ApiModelProperty("观测站点名称")
    private String station_name;

    @JSONField(ordinal = 5, name = "CTRY")
    @JsonProperty(value = "CTRY")
    @TableField(value = "CTRY")
    @ApiModelProperty("各国家简称id")
    private String CTRY;

    @JSONField(ordinal = 6, name = "ICAO")
    @JsonProperty(value = "ICAO")
    @TableField(value = "ICAO")
    @ApiModelProperty("国际民航组织ID")
    private String ICAO;

    @JSONField(ordinal = 7, name = "lat")
    @JsonProperty(value = "lat")
    @TableField(value = "lat")
    @ApiModelProperty("观测站点所处纬度（度分）")
    private String lat;

    @JSONField(ordinal = 8, name = "lon")
    @JsonProperty(value = "lon")
    @TableField(value = "lon")
    @ApiModelProperty("观测站点所处经度（度分）")
    private String lon;

    @JSONField(ordinal = 9, name = "elev")
    @JsonProperty(value = "elev")
    @TableField(value = "elev")
    @ApiModelProperty("海拔（米）")
    private String elev;

    @JSONField(ordinal = 10, name = "starttime")
    @JsonProperty(value = "starttime")
    @TableField(value = "starttime")
    @ApiModelProperty("开始记录时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private LocalDateTime starttime;

    @JSONField(ordinal = 11, name = "endtime")
    @JsonProperty(value = "endtime")
    @TableField(value = "endtime")
    @ApiModelProperty("结束记录时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
    private LocalDateTime endtime;

//    @JSONField(ordinal = 12, name = "adddate")
//    @JsonProperty(value = "adddate")
//    @TableField(value = "adddate")
//    @ApiModelProperty("添加入数据库时间")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
//    private LocalDateTime adddate;
//
//    @JSONField(ordinal = 13, name = "updatedate")
//    @JsonProperty(value = "updatedate")
//    @TableField(value = "updatedate")
//    @ApiModelProperty("更新数据库时间")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8" )
//    private LocalDateTime updatedate;
}
