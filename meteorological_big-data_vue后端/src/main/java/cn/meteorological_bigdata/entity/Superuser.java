package cn.meteorological_bigdata.entity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
@ApiModel(value = "超级管理员")
public class Superuser implements Serializable {
    @JSONField(ordinal = 1, name = "adminnstratorid")
    @JsonProperty(value = "adminnstratorid")
//    @TableField(value = "adminnstratorid")
    @TableId(value = "adminnstratorid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("超级管理员id")
    private String adminnstratorid;

    @JSONField(ordinal = 2, name = "username")
    @JsonProperty(value = "username")
    @TableField(value = "username")
    @ApiModelProperty("超级管理员账号")
    private String username;

    @JSONField(ordinal = 3, name = "password")
    @JsonProperty(value = "password")
    @TableField(value = "password")
    @ApiModelProperty("超级管理员密码")
    private String password;

    @JSONField(ordinal = 4, name = "name")
    @JsonProperty(value = "name")
    @TableField(value = "name")
    @ApiModelProperty("超级管理员名称")
    private String name;

    @JSONField(ordinal = 5, name = "uid")
    @JsonProperty(value = "uid")
    @TableField(exist = false)
    @ApiModelProperty("用户id")
    private String uid;

    @JSONField(ordinal = 6, name = "weatherdataid")
    @JsonProperty(value = "weatherdataid")
    @TableField(exist = false)
    @ApiModelProperty("气象数据总体概括表id")
    private String weatherdataid;

    @JSONField(ordinal = 7, name = "kjwdid")
    @JsonProperty(value = "kjwdid")
    @TableField(exist = false)
    @ApiModelProperty("空间温度id")
    private String kjwdid;

    @JSONField(ordinal = 8, name = "ldwdid")
    @JsonProperty(value = "ldwdid")
    @TableField(exist = false)
    @ApiModelProperty("露点温度id")
    private String ldwdid;

    @JSONField(ordinal = 9, name = "hpmylid")
    @JsonProperty(value = "hpmylid")
    @TableField(exist = false)
    @ApiModelProperty("海平面压力id")
    private String hpmylid;

    @JSONField(ordinal = 10, name = "fxid")
    @JsonProperty(value = "fxid")
    @TableField(exist = false)
    @ApiModelProperty("风向id")
    private String fxid;

    @JSONField(ordinal = 11, name = "fsid")
    @JsonProperty(value = "fsid")
    @TableField(exist = false)
    @ApiModelProperty("风速id")
    private String fsid;

    @JSONField(ordinal = 12, name = "tktjzfgfwdmid")
    @JsonProperty(value = "tktjzfgfwdmid")
    @TableField(exist = false)
    @ApiModelProperty("天空条件总覆盖范围代码id")
    private String tktjzfgfwdmid;

    @JSONField(ordinal = 13, name = "sky_condition_code")
    @JsonProperty(value = "sky_condition_code")
    @TableField(exist = false)
    @ApiModelProperty("天空条件总覆盖范围代码注释id")
    private String sky_condition_code;

    @JSONField(ordinal = 14, name = "ytcdxdcconehourid")
    @JsonProperty(value = "ytcdxdcconehourid")
    @TableField(exist = false)
    @ApiModelProperty("液体沉淀深度尺寸-一小时持续时间id")
    private String ytcdxdcconehourid;

    @JSONField(ordinal = 15, name = "ytcdxdccsixhourid")
    @JsonProperty(value = "ytcdxdccsixhourid")
    @TableField(exist = false)
    @ApiModelProperty("液体沉淀深度尺寸-六小时持续时间id")
    private String ytcdxdccsixhourid;

    @JSONField(ordinal = 16, name = "district_station")
    @JsonProperty(value = "district_station")
    @TableField(exist = false)
    @ApiModelProperty("观测站点id")
    private String district_station;

    @JSONField(ordinal = 17, name = "stationid")
    @JsonProperty(value = "stationid")
    @TableField(exist = false)
    @ApiModelProperty("站点ID和站点名、经纬度的对应关系id")
    private String stationid;
}
