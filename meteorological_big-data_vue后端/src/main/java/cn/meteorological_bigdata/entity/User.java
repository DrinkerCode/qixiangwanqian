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
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("User")
@ApiModel(value = "用户")
public class User implements Serializable {
    @JSONField(ordinal = 1, name = "uid")
    @JsonProperty(value = "uid")
//    @TableField(value = "uid")
    @TableId(value = "uid", type = IdType.ASSIGN_UUID)
    @ApiModelProperty("用户id")
    private String uid;

    @JSONField(ordinal = 2, name = "username")
    @JsonProperty(value = "username")
    @TableField(value = "username")
    @ApiModelProperty("用户账户")
    private String username;

    @JSONField(ordinal = 3, name = "password")
    @JsonProperty(value = "password")
    @TableField(value = "password")
    @ApiModelProperty("用户密码")
    private String password;

    @JSONField(ordinal = 4, name = "name")
    @JsonProperty(value = "name")
    @TableField(value = "name")
    @ApiModelProperty("用户姓名")
    private String name;

    @JSONField(ordinal = 5, name = "phone")
    @JsonProperty(value = "phone")
    @TableField(value = "phone")
    @ApiModelProperty("手机号码")
    private String phone;

    @JSONField(ordinal = 6, name = "address")
    @JsonProperty(value = "address")
    @TableField(value = "address")
    @ApiModelProperty("联系住址")
    private String address;

    @JSONField(ordinal = 7, name = "email")
    @JsonProperty(value = "email")
    @TableField(value = "email")
    @ApiModelProperty("邮箱")
    private String email;

    @JSONField(ordinal = 8, name = "power")
    @JsonProperty(value = "power")
    @TableField(value = "power")
    @ApiModelProperty("权限控制")
    private String power;

    @JSONField(ordinal = 9, name = "loginDate")
    @JsonProperty(value = "loginDate")
    @TableField(value = "loginDate")
    @ApiModelProperty("登录时间")
    private LocalDateTime loginDate;

    @JSONField(ordinal = 10, name = "loginIp")
    @JsonProperty(value = "loginIp")
    @TableField(value = "loginIp")
    @ApiModelProperty("登录IP")
    private String loginIp;

    @JSONField(ordinal = 12, name = "loginGuid")
    @JsonProperty(value = "loginGuid")
    @TableField(value = "loginGuid")
    @ApiModelProperty("登录Gu状态")
    private String loginGuid;

    @JSONField(ordinal = 13, name = "loginCount")
    @JsonProperty(value = "loginCount")
    @TableField(value = "loginCount")
    @ApiModelProperty("登录次数")
    private Integer loginCount;
}
