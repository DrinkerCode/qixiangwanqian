package cn.meteorological_bigdata.security;

import java.util.List;

public interface IDataRow {
    Object getTag();

    void setTag(Object var1);

    IDataTable getTable();

    <T> T getValue(String var1);

    Object getValue(IDataColumn var1);

    List<Object> getValues();

    void setValue(String var1, Object var2);

    void setValue(IDataColumn var1, Object var2);

    void setValues(Object[] var1);
}
