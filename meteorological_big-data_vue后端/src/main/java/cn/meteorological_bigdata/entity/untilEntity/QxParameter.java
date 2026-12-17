package cn.meteorological_bigdata.entity.untilEntity;

import com.alibaba.fastjson2.annotation.JSONField;

import java.io.Serializable;

public class QxParameter implements Serializable {
    @JSONField(
            ordinal = 0
    )
    public String name;
    @JSONField(
            ordinal = 1
    )
    public String value;
    @JSONField(
            ordinal = 2
    )
    public String comment;

    public QxParameter() {
    }
}
