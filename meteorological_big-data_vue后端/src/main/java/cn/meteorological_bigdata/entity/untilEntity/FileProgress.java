package cn.meteorological_bigdata.entity.untilEntity;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@ApiModel(value = "文件上传会话")
@AllArgsConstructor
public class FileProgress implements Serializable {

    @JSONField(ordinal = 1, name = "fileName")
    @JsonProperty(value = "fileName")
    @ApiModelProperty("文件名")
    private String fileName;

    @JSONField(ordinal = 2, name = "progress")
    @JsonProperty(value = "progress")
    @ApiModelProperty("文件进度")
    private double progress;

}
