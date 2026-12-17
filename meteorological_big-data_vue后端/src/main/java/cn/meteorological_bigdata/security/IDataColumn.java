package cn.meteorological_bigdata.security;

import java.util.List;
import com.alibaba.fastjson2.annotation.JSONField;

public interface IDataColumn {
    @JSONField(
            serialize = false
    )
    List<Object> getValues();

    Object getTag();

    void setTag(Object var1);

    boolean getAllowNull();

    void setAllowNull(boolean var1);

    Object getDefaultValue();

    void setDefaultValue(Object var1);

    String getCaptionName();

    void setCaptionName(String var1);

    int getOrdinal();

    String getColumnName();

    void setColumnName(String var1);

    Class<?> getDataType();

    void setDataType(Class<?> var1);

    boolean getReadOnly();

    void setReadOnly(boolean var1);
}
