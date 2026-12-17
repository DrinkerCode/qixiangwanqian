package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.IDataColumn;
import cn.meteorological_bigdata.security.IDataRow;
import cn.meteorological_bigdata.security.IDataTable;
import cn.meteorological_bigdata.security.QxDataTableSerializer;
import com.alibaba.fastjson2.JSON;
import com.bestvike.linq.Linq;

import java.util.*;
import com.alibaba.fastjson2.annotation.JSONField;

public class QxDataTable implements IDataTable {

    @JSONField(
            ordinal = 0
    )
    protected String tableName;
    @JSONField(
            ordinal = 0
    )
    protected String parentTableName;
    @JSONField(
            ordinal = 1,
            deserializeUsing = QxDataTableSerializer.class
    )
    public List<IDataColumn> columns;
    @JSONField(
            ordinal = 2,
            deserializeUsing = QxDataTableSerializer.class
    )
    public List<IDataRow> rows;

    public QxDataTable() {
        this.init(StringUntil.getUUID(), (String)null);
    }

    public QxDataTable(String tableName) {
        this.init(StringUntil.toString(tableName).trim(), (String)null);
    }

    public QxDataTable(String tableName, String parentTableName) {
        this.init(StringUntil.toString(tableName).trim(), parentTableName);
    }

    private void init(String name, String parentTableName) {
        this.tableName = name;
        this.parentTableName = parentTableName;
        this.columns = new ArrayList();
        this.rows = new ArrayList();
    }

    public String getTableName() {
        return this.tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public void setTableName(String tableName, String parentTableName) {
        this.tableName = tableName;
        this.parentTableName = parentTableName;
    }

    public String getParentTableName() {
        return this.parentTableName;
    }

    public void setParentTableName(String parentTableName) {
        this.parentTableName = parentTableName;
    }

    public String toJSON() {
        return StringUntil.toJsonString(this);
    }

    public String toJSON(boolean isPrettyFormat) {
        return StringUntil.toJsonString(this, true);
    }

    public List<Map<String, Object>> toMaps() {
        ArrayList<Map<String, Object>> list = new ArrayList();
        Iterator var2 = this.rows.iterator();

        while(var2.hasNext()) {
            IDataRow item = (IDataRow)var2.next();
            LinkedHashMap<String, Object> map = new LinkedHashMap();
            map.put("_rowTag", item.getTag());
            Iterator var5 = this.columns.iterator();

            while(var5.hasNext()) {
                IDataColumn col = (IDataColumn)var5.next();
                map.put(col.getColumnName(), item.getValue(col.getColumnName()));
            }

            list.add(map);
        }

        return list;
    }

    public IDataRow newRow() {
        return new QxDataRow(this, new Object[0]);
    }

    public List<IDataRow> getRows() {
        return this.rows;
    }

    public IDataTable cloneTable() {
        return (IDataTable) JSON.parseObject(this.toJSON(), QxDataTable.class);
    }

    public void clear() {
        this.rows.clear();
        this.columns.clear();
    }

    @JSONField(
            serialize = false
    )
    public List<String> getColumnNames() {
        return Linq.of(this.columns).select((g) -> {
            return g.getColumnName();
        }).toLinkedList();
    }

    @JSONField(
            serialize = false
    )
    public List<String> getColumnCaptions() {
        return Linq.of(this.columns).select((g) -> {
            return g.getCaptionName();
        }).toLinkedList();
    }

    public List<IDataColumn> getColumns() {
        return this.columns;
    }

    @JSONField(
            serialize = false
    )
    public int getColumnSize() {
        return this.columns.size();
    }

    public IDataColumn getColumn(String columnName) {
        return columnName == null ? null : (IDataColumn)Linq.of(this.columns).where((g) -> {
            return g.getColumnName() != null;
        }).where((g) -> {
            return g.getColumnName().equals(columnName);
        }).firstOrDefault();
    }

    public IDataColumn getColumn(int index) {
        return this.getColumnSize() <= index ? null : (IDataColumn)Linq.of(this.columns).orderBy((g) -> {
            return g.getOrdinal();
        }).toLinkedList().get(index);
    }

    public IDataColumn addColumn(String columnName) {
        return this.addColumn((IDataColumn)(new QxDataColumn(columnName)));
    }

    public IDataColumn addColumn(String columnName, String captionName) {
        return this.addColumn((IDataColumn)(new QxDataColumn(columnName, captionName)));
    }

    public IDataColumn addColumn(String columnName, Class<?> dataType) {
        return this.addColumn((IDataColumn)(new QxDataColumn(columnName, dataType)));
    }

    public IDataColumn addColumn(String columnName, Class<?> dataType, Object defaultValue) {
        return this.addColumn((IDataColumn)(new QxDataColumn(columnName, dataType, defaultValue)));
    }

    private IDataColumn addColumn(IDataColumn iDataColumn) {
        try {
            if (iDataColumn == null) {
                throw new QxEx("column不能为空");
            } else {
                QxDataColumn column = (QxDataColumn)iDataColumn;
                if (this.contains(column.getColumnName())) {
                    throw new QxEx("已存在columnName:" + column.getColumnName());
                } else {
                    column.table = this;
                    this.columns.add(column);
                    if (column.getDefaultValue() != null && this.rows.size() > 0) {
                        Iterator var3 = this.rows.iterator();

                        while(var3.hasNext()) {
                            IDataRow item = (IDataRow)var3.next();
                            item.setValue(column, column.getDefaultValue());
                        }
                    }

                    return column;
                }
            }
        } catch (Exception var5) {
            if (iDataColumn != null) {
                ((QxDataColumn)iDataColumn).table = null;
            }

            throw new QxEx(this.getClass(), "向table中增加列", var5);
        }
    }

    public void setColumns(List<IDataColumn> list) {
        this.clearColumns();
        Iterator var2 = list.iterator();

        while(var2.hasNext()) {
            IDataColumn item = (IDataColumn)var2.next();
            this.addColumn(item);
        }

    }

    public boolean exists(String columnName) {
        return this.contains(columnName);
    }

    public boolean contains(String columnName) {
        if (columnName == null) {
            return false;
        } else {
            return Linq.of(this.columns).where((g) -> {
                return g.getColumnName() != null;
            }).where((g) -> {
                return g.getColumnName().equals(columnName);
            }).count() > 0;
        }
    }

    public void removeColumnAll() {
        this.clearColumns();
    }

    public void removeColumnAll(List<String> columnNames) {
        if (columnNames != null && columnNames.size() > 0) {
            Iterator var2 = columnNames.iterator();

            while(var2.hasNext()) {
                String item = (String)var2.next();
                if (item != null && this.contains(item) == Boolean.TRUE) {
                    this.removeColumn(item);
                }
            }

        }
    }

    public void clearColumns() {
        this.rows.clear();
        this.columns.clear();
    }

    public boolean removeColumn(IDataColumn column) {
        return this.removeColumn(column.getColumnName());
    }

    public boolean removeColumn(String columnName) {
        if (columnName == null) {
            return false;
        } else {
            IDataColumn _column = this.getColumn(columnName);
            if (_column == null) {
                return true;
            } else {
                this.columns.remove(_column);
                if (this.getColumnSize() <= 0) {
                    this.rows.clear();
                }

                Iterator var3 = this.rows.iterator();

                while(var3.hasNext()) {
                    IDataRow item = (IDataRow)var3.next();
                    QxDataRow row = (QxDataRow)item;
                    row.rowValue.remove(columnName);
                }

                return true;
            }
        }
    }

    public void setOrdinal(int index, IDataColumn column) {
        if (this.columns.contains(column) != Boolean.FALSE) {
            if (this.columns.size() > 1) {
                if (index < 0) {
                    index = 0;
                }

                if (index >= this.columns.size()) {
                    index = this.columns.size() - 1;
                }

                this.columns.remove(column);
                this.columns.add(index, column);
            }
        }
    }

    @JSONField(
            serialize = false
    )
    public int getRowSize() {
        return this.rows.size();
    }

    public IDataRow getRow(int index) {
        return this.getRowSize() <= index ? null : (IDataRow)this.rows.get(index);
    }

    public IDataRow addRow(Object[] arrays) {
        return this.addRow((IDataRow)(new QxDataRow(this, arrays)));
    }

    public IDataRow addRow(List<?> arrays) {
        return this.addRow((IDataRow)(new QxDataRow(this, arrays.toArray())));
    }

    public IDataRow addRow(IDataRow row) {
        try {
            if (row == null) {
                throw new QxEx("row为空");
            } else {
                this.rows.add(row);
                return row;
            }
        } catch (Exception var3) {
            throw new QxEx(this.getClass(), "向table中增加行", var3);
        }
    }

    public void setRows(List<IDataRow> list) {
        this.clearRows();
        Iterator var2 = list.iterator();

        while(var2.hasNext()) {
            IDataRow item = (IDataRow)var2.next();
            this.addRow(item);
        }

    }

    public void removeRow(IDataRow row) {
        try {
            if (row == null) {
                throw new QxEx("row为空");
            } else {
                this.rows.remove(row);
            }
        } catch (Exception var3) {
            throw new QxEx(this.getClass(), "在JdDataTable中移除行", var3);
        }
    }

    public void removeRow(int rowIndex) {
        if (this.getRowSize() > rowIndex) {
            this.removeRow(this.getRow(rowIndex));
        }
    }

    public void removeRowAll() {
        this.clearRows();
    }

    public void removeRowAll(List<IDataRow> rows) {
        if (rows != null && rows.size() > 0) {
            for(int i = 0; i < rows.size(); ++i) {
                IDataRow row = (IDataRow)rows.get(i);
                if (row != null) {
                    this.removeRow((IDataRow)rows.get(i));
                }
            }

        }
    }

    public void clearRows() {
        this.rows.clear();
    }

    public List<Map<String, Object>> getMapList() {
        return QxMapUntil.getDataTableToMapList(this);
    }

    public static IDataTable toDataTable(String json) {
        return (IDataTable)JSON.parseObject(json, QxDataTable.class);
    }

    public static IDataTable toDataTable(List<Map<String, Object>> list) {
        return toDataTable(list, StringUntil.getUUID());
    }

    public static IDataTable toDataTable(List<Map<String, Object>> list, String tableName) {
        try {
            QxDataTable table = new QxDataTable(tableName);
            if (list != null && list.size() > 0) {
                Iterator var3 = ((Map)list.get(0)).entrySet().iterator();

                while(var3.hasNext()) {
                    Map.Entry<String, Object> item = (Map.Entry)var3.next();
                    table.addColumn((String)item.getKey());
                }

                var3 = list.iterator();

                while(true) {
                    Map map;
                    do {
                        do {
                            if (!var3.hasNext()) {
                                return table;
                            }

                            map = (Map)var3.next();
                        } while(map == null);
                    } while(map.size() <= 0);

                    ArrayList<Object> rowItem = new ArrayList();
                    Iterator var6 = table.columns.iterator();

                    while(var6.hasNext()) {
                        IDataColumn column = (IDataColumn)var6.next();
                        if (map.containsKey(column.getColumnName())) {
                            rowItem.add(map.get(column.getColumnName()));
                        } else {
                            rowItem.add((Object)null);
                        }
                    }

                    table.addRow((List)rowItem);
                }
            } else {
                return table;
            }
        } catch (Exception var8) {
            throw new QxEx(QxDataTable.class, "List<Map>转DataTable", var8);
        }
    }
}
