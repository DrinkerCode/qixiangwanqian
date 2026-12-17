package cn.meteorological_bigdata.security;

import cn.meteorological_bigdata.enums.AppendTableType;

import java.io.Serializable;
import java.util.List;

public interface IDataSet extends Serializable {
    void add(IDataTable var1);

    int size();

    boolean contains(IDataTable var1);

    boolean contains(String var1);

    IDataTable get(String var1);

    void appendTable(IDataTable var1, AppendTableType var2);

    List<IDataTable> getTables();

    String getDataSetName();

}
