package cn.meteorological_bigdata.entity.untilEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import cn.meteorological_bigdata.entity.untilEntity.QxParameter;
import com.alibaba.fastjson2.annotation.JSONField;

public class QxSection implements Serializable {
    @JSONField(
            ordinal = 0
    )
    public String name;
    @JSONField(
            ordinal = 1
    )
    public String comment;
    @JSONField(
            ordinal = 2
    )
    public List<QxParameter> parameters = new ArrayList();

    public QxSection() {
    }
}
