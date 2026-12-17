package cn.meteorological_bigdata.security;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public interface IDataTable extends Serializable {
    void setOrdinal(int var1, IDataColumn var2);

    int getRowSize();

    IDataRow getRow(int var1);

    IDataRow addRow(IDataRow var1);

    void setRows(List<IDataRow> var1);

    void removeRow(IDataRow var1);

    void removeRow(int var1);

    void removeRowAll();

    void removeRowAll(List<IDataRow> var1);

    void clearRows();

    IDataRow newRow();

    String getTableName();

    void setTableName(String var1);

    void setTableName(String var1, String var2);

    String getParentTableName();

    void setParentTableName(String var1);

    List<IDataRow> getRows();

    IDataColumn addColumn(String var1);

    IDataColumn addColumn(String var1, String var2);

    IDataColumn addColumn(String var1, Class<?> var2);

    IDataColumn addColumn(String var1, Class<?> var2, Object var3);

    IDataTable cloneTable();

    void clear();

    List<IDataColumn> getColumns();

    int getColumnSize();

    IDataColumn getColumn(String var1);

    IDataColumn getColumn(int var1);

    List<String> getColumnNames();

    List<String> getColumnCaptions();

    void setColumns(List<IDataColumn> var1);

    boolean exists(String var1);

    boolean contains(String var1);

    boolean removeColumn(IDataColumn var1);

    boolean removeColumn(String var1);

    void removeColumnAll();

    void removeColumnAll(List<String> var1);

    void clearColumns();

    IDataRow addRow(Object[] var1);

    IDataRow addRow(List<?> var1);

    String toJSON();

    String toJSON(boolean var1);

    List<Map<String, Object>> toMaps();
}
