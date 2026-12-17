package cn.meteorological_bigdata.entity.untilEntity;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.IDataColumn;
import cn.meteorological_bigdata.security.IDataRow;
import cn.meteorological_bigdata.security.IDataTable;
import cn.meteorological_bigdata.utils.qxUntils.QxDataRow;
import cn.meteorological_bigdata.utils.qxUntils.QxDataTable;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.alibaba.fastjson2.annotation.JSONField;
import com.bestvike.linq.Linq;

import java.io.Serializable;
import java.util.*;

public class QxDataColum implements IDataColumn {
    @JSONField(
            serialize = false
    )
    protected transient IDataTable table;
    private String captionName;
    private String columnName;
    private Class<?> dataType = Object.class;
    private boolean readOnly = false;
    private Object defaultValue = null;
    private boolean allowNull = true;
    private Object tag = null;

    protected QxDataColum(String columnName) {
        this.init(columnName, columnName, Object.class, (Object)null);
    }

    protected QxDataColum(String columnName, Class<?> dataType) {
        this.init(columnName, columnName, dataType, (Object)null);
    }

    protected QxDataColum(String columnName, String captionName) {
        this.init(columnName, captionName, Object.class, (Object)null);
    }

    protected QxDataColum(String columnName, String captionName, Class<?> dataType) {
        this.init(columnName, captionName, dataType, (Object)null);
    }

    protected QxDataColum(String columnName, Class<?> dataType, Object defaultValue) {
        this.init(columnName, columnName, dataType, defaultValue);
    }

    protected QxDataColum(String columnName, String captionName, Class<?> dataType, Object defaultValue) {
        this.init(columnName, captionName, dataType, defaultValue);
    }

    private void init(String columnName, String captionName, Class<?> dataType, Object defaultValue) {
        try {
            if (StringUntil.isEmpty(columnName)) {
                throw new QxEx("columnName不能为空");
            } else if (dataType == null) {
                throw new QxEx("dataType不能为空");
            } else if (columnName.equalsIgnoreCase("_rowTag")) {
                throw new QxEx("_rowTag内部关键字,不能用作列名称");
            } else if (columnName.equalsIgnoreCase("_columnTag")) {
                throw new QxEx("_columnTag内部关键字,不能用作列名称");
            } else {
                captionName = StringUntil.toString(captionName);
                captionName = StringUntil.toString(captionName);
                this.columnName = columnName;
                this.captionName = captionName;
                this.defaultValue = defaultValue;
                this.dataType = dataType;
            }
        } catch (Exception var6) {
            throw new QxEx(this.getClass(), "初始化DataColumn对象", var6);
        }
    }

    @JSONField(
            serialize = false
    )
    public List<Object> getValues() {
        ArrayList<Object> list = new ArrayList();
        Iterator var2 = this.table.getRows().iterator();

        while(var2.hasNext()) {
            IDataRow item = (IDataRow)var2.next();
            list.add(item.getValue(this));
        }

        return list;
    }

    public Object getTag() {
        return this.tag;
    }

    public void setTag(Object tag) {
        this.tag = (Serializable)tag;
    }

    public boolean getAllowNull() {
        return this.allowNull;
    }

    public void setAllowNull(boolean allowNull) {
        this.allowNull = allowNull;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public void setDefaultValue(Object defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getCaptionName() {
        return this.captionName;
    }

    public void setCaptionName(String captionName) {
        this.captionName = captionName;
    }

    public int getOrdinal() {
        return this.table.getColumns().contains(this) ? this.table.getColumns().indexOf(this) : -1;
    }

    public String getColumnName() {
        return this.columnName;
    }

    public void setColumnName(String columnName) {
        try {
            if (columnName == null) {
                throw new QxEx("columnName不能为空");
            } else if (!Objects.equals(this.columnName, columnName)) {
                if (Linq.of(((QxDataTable)this.table).columns).where((g) -> {
                    return g.equals(this) == Boolean.FALSE && g.getColumnName().equals(columnName);
                }).count() > 0) {
                    throw new QxEx("已存在相同columnName的列:" + columnName);
                } else {
                    Iterator var2 = ((QxDataTable)this.table).rows.iterator();

                    while(var2.hasNext()) {
                        IDataRow item = (IDataRow)var2.next();
                        Map<String, Object> row = ((QxDataRow)item).rowValue;
                        row.put(columnName, row.get(this.columnName));
                        row.remove(this.columnName);
                    }

                    this.columnName = columnName;
                }
            }
        } catch (Exception var5) {
            throw new QxEx(this.getClass(), "修改QxDataColumn名字", var5);
        }
    }

    public Class<?> getDataType() {
        return this.dataType;
    }

    public void setDataType(Class<?> dataType) {
        this.dataType = dataType;
    }

    public boolean getReadOnly() {
        return this.readOnly;
    }

    public void setReadOnly(boolean readOnly) {
        this.readOnly = readOnly;
    }
}
