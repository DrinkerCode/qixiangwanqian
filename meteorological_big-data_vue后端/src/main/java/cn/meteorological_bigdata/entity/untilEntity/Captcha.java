package cn.meteorological_bigdata.entity.untilEntity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@ApiModel(value = "行为验证码")
public class Captcha implements Serializable {
    @JSONField(ordinal = 1, name = "nonceStr")
    @JsonProperty(value = "nonceStr")
    @ApiModelProperty("随机字符串")
    private String nonceStr;

    @JSONField(ordinal = 2, name = "value")
    @JsonProperty(value = "value")
    @ApiModelProperty("验证值")
    private String value;

    @JSONField(ordinal = 3, name = "canvasStr")
    @JsonProperty(value = "canvasStr")
    @ApiModelProperty("生成画布的base64")
    private String canvasStr;

    @JSONField(ordinal = 4, name = "canvasWidth")
    @JsonProperty(value = "canvasWidth")
    @ApiModelProperty("画布宽度")
    private Integer canvasWidth;

    @JSONField(ordinal = 5, name = "canvasHeight")
    @JsonProperty(value = "canvasHeight")
    @ApiModelProperty("画布宽度")
    private Integer canvasHeight;

    @JSONField(ordinal = 6, name = "blockSrc")
    @JsonProperty(value = "blockSrc")
    @ApiModelProperty("画布宽度")
    private String blockSrc;

    @JSONField(ordinal = 7, name = "blockWidth")
    @JsonProperty(value = "blockWidth")
    @ApiModelProperty("阻塞块宽度")
    private Integer blockWidth;

    @JSONField(ordinal = 8, name = "blockHeight")
    @JsonProperty(value = "blockHeight")
    @ApiModelProperty("阻塞块高度")
    private Integer blockHeight;

    @JSONField(ordinal = 9, name = "blockRadius")
    @JsonProperty(value = "blockRadius")
    @ApiModelProperty("阻塞块凸凹半径")
    private Integer blockRadius;

    @JSONField(ordinal = 10, name = "blockX")
    @JsonProperty(value = "blockX")
    @ApiModelProperty("阻塞块的横轴坐标")
    private Integer blockX;

    @JSONField(ordinal = 11, name = "blockY")
    @JsonProperty(value = "blockY")
    @ApiModelProperty("阻塞块的纵轴坐标")
    private Integer blockY;

    @JSONField(ordinal = 12, name = "place")
    @JsonProperty(value = "place")
    @ApiModelProperty("图片获取位置")
    private Integer place;
}
