package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.IDataColumn;
import cn.meteorological_bigdata.security.IDataRow;
import cn.meteorological_bigdata.security.IDataTable;
import com.alibaba.fastjson2.annotation.JSONField;

import java.io.Serializable;
import java.util.*;

public class QxDataRow implements IDataRow {
    @JSONField(
            serialize = false
    )
    public transient Map<String, Object> rowValue = new LinkedHashMap();
    @JSONField(
            serialize = false
    )
    private transient IDataTable table;
    private Object tag;

    public QxDataRow(IDataTable jdDataTable, Object[] array) {
        this.init(jdDataTable, array);
    }

    private void init(IDataTable jdDataTable, Object[] array) {
        try {
            this.table = jdDataTable;
            this.setValues(array);
        } catch (Exception var4) {
            throw new QxEx(this.getClass(), "初始化JdDataRow对象", var4);
        }
    }

    public Object getTag() {
        return this.tag;
    }

    public void setTag(Object tag) {
        this.tag = (Serializable)tag;
    }

    @JSONField(
            serialize = false
    )
    public IDataTable getTable() {
        return this.table;
    }

    private void checkColumnValueType(IDataColumn column, Object value) {
        if (column.getAllowNull() == Boolean.FALSE && value == null) {
            throw new QxEx("列[" + column.getColumnName() + "]设置不允许空值");
        } else if (value != null) {
            if (!column.getDataType().equals(Object.class)) {
                Class<?> vClass = value.getClass();
                Class<?> sClass = column.getDataType();
                if (!vClass.equals(Integer.TYPE) && !vClass.equals(Integer.class)) {
                    if (!vClass.equals(Long.TYPE) && !vClass.equals(Long.class)) {
                        if (!vClass.equals(Float.TYPE) && !vClass.equals(Float.class)) {
                            if (!vClass.equals(Double.TYPE) && !vClass.equals(Double.class)) {
                                if (!vClass.equals(Byte.TYPE) && !vClass.equals(Byte.class)) {
                                    if (!vClass.equals(sClass)) {
                                        throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                                    }
                                } else if (!sClass.equals(Byte.TYPE) && !sClass.equals(Byte.class)) {
                                    throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                                }
                            } else if (!sClass.equals(Double.TYPE) && !sClass.equals(Double.class)) {
                                throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                            }
                        } else if (!sClass.equals(Float.TYPE) && !sClass.equals(Float.class)) {
                            throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                        }
                    } else if (!sClass.equals(Long.TYPE) && !sClass.equals(Long.class)) {
                        throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                    }
                } else if (!sClass.equals(Integer.TYPE) && !sClass.equals(Integer.class)) {
                    throw new QxEx("列[" + column.getColumnName() + "]设置类型为：" + sClass + ",而值类型为：" + vClass);
                }

            }
        }
    }

    @JSONField(
            serialize = false
    )
    public Object getValue(String columnName) {
        try {
            if (columnName == null) {
                return null;
            } else if (this.table.contains(columnName) == Boolean.FALSE) {
                throw new QxEx("表格中不存在列：" + columnName);
            } else {
                return this.rowValue.get(columnName);
            }
        } catch (Exception var3) {
            throw new QxEx(this.getClass(), "获取DataRow单元格值", var3);
        }
    }

    @JSONField(
            serialize = false
    )
    public Object getValue(IDataColumn column) {
        try {
            if (column == null) {
                throw new QxEx("column对象为null");
            } else {
                return this.getValue(column.getColumnName());
            }
        } catch (Exception var3) {
            throw new QxEx(this.getClass(), "获取DataRow单元格值", var3);
        }
    }

    public List<Object> getValues() {
        ArrayList<Object> list = new ArrayList();
        Iterator var2 = this.table.getColumns().iterator();

        while(var2.hasNext()) {
            IDataColumn item = (IDataColumn)var2.next();
            list.add(this.getValue(item));
        }

        return list;
    }

    public void setValue(String columnName, Object columnValue) {
        try {
            IDataColumn column = this.table.getColumn(columnName);
            if (column == null) {
                throw new QxEx("表格中不存在列：" + columnName);
            } else {
                this.checkColumnValueType(column, columnValue);
                this.rowValue.put(columnName, columnValue);
            }
        } catch (Exception var4) {
            throw new QxEx(this.getClass(), "设置单元格值", var4);
        }
    }

    public void setValue(IDataColumn column, Object columnValue) {
        try {
            if (column == null) {
                throw new QxEx("column对象为null");
            } else {
                this.setValue(column.getColumnName(), columnValue);
            }
        } catch (Exception var4) {
            throw new QxEx(this.getClass(), "设置DataRow单元格值", var4);
        }
    }

    public void setValues(Object[] array) {
        if (array == null) {
            array = new Object[0];
        }

        for(int i = 0; i < this.table.getColumns().size(); ++i) {
            IDataColumn column = (IDataColumn)this.table.getColumns().get(i);
            Object value = array.length > i ? array[i] : null;
            if (value == null && column.getDefaultValue() != null) {
                value = column.getDefaultValue();
            }

            this.checkColumnValueType(column, value);
            this.rowValue.put(column.getColumnName(), value);
        }

    }

}
