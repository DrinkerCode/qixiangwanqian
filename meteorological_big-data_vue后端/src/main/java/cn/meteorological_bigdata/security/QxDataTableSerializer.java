package cn.meteorological_bigdata.security;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.utils.qxUntils.QxDataColumn;
import cn.meteorological_bigdata.utils.qxUntils.QxDataRow;
import cn.meteorological_bigdata.utils.qxUntils.QxDataTable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.*;

public class QxDataTableSerializer implements ObjectSerializer, ObjectDeserializer {
    public QxDataTableSerializer() {
    }

    public <T> T deserialze(DefaultJSONParser parser, Type type, Object o) {
        if (Objects.equals(o, "columns")) {
            return this.formatColumns(parser);
        } else if (Objects.equals(o, "rows")) {
            return this.formatRows(parser);
        } else {
            return Objects.equals(o, "tables") ? this.formatTables(parser) : null;
        }
    }

    private <T> T formatTables(DefaultJSONParser parser) {
        try {
            IDataSet ds = (IDataSet)parser.getContext().object;
            Object value = parser.parse();
            ArrayList<IDataTable> result = new ArrayList();
            Iterator var5 = ((JSONArray)value).iterator();

            while(var5.hasNext()) {
                Object item = var5.next();
                IDataTable table = QxDataTable.toDataTable(JSON.toJSONString(item));
                result.add(table);
            }

            return (T) result;
        } catch (Exception var8) {
            throw new QxEx(this.getClass(), "QxDataTable的rows反序列化异常", var8);
        }
    }

    private <T> T formatColumns(DefaultJSONParser parser) {
        try {
            Object value = parser.parse();
            ArrayList<QxDataColumn> result = new ArrayList();
            Iterator var4 = ((JSONArray)value).iterator();

            while(var4.hasNext()) {
                Object item = var4.next();
                Map<String, Object> map = (Map)item;
                boolean allowNull = (Boolean)map.get("allowNull");
                String captionName = (String)map.get("captionName");
                String columnName = (String)map.get("columnName");
                Class<?> dataType = this.getClass((String)map.get("dataType"));
                Object defaultValue = map.get("defaultValue");
                int ordinal = (Integer)map.get("ordinal");
                boolean readOnly = (Boolean)map.get("readOnly");
                Serializable tag = (Serializable)map.get("tag");
                QxDataColumn column = new QxDataColumn(columnName, captionName, dataType, defaultValue);
                column.setReadOnly(readOnly);
                column.setTag(tag);
                result.add(column);
            }

            return (T) result;
        } catch (Exception var16) {
            throw new QxEx(this.getClass(), "JdDataTable的columms反序列化异常", var16);
        }
    }

    private <T> T formatRows(DefaultJSONParser parser) {
        try {
            IDataTable table = (IDataTable)parser.getContext().object;
            Object value = parser.parse();
            ArrayList<IDataRow> result = new ArrayList();
            Iterator var5 = ((JSONArray)value).iterator();

            while(var5.hasNext()) {
                Object item = var5.next();
                Map<String, Object> map = (Map)item;
                JSONArray values = (JSONArray)map.get("values");
                Serializable tag = (Serializable)map.get("tag");
                ArrayList<Object> arrays = new ArrayList();
                if (values != null) {
                    Iterator var11 = values.iterator();

                    while(var11.hasNext()) {
                        Object cVal = var11.next();
                        arrays.add(cVal);
                    }
                }

                QxDataRow row = new QxDataRow(table, arrays.toArray());
                row.setTag(tag);
                result.add(row);
            }

            return (T) result;
        } catch (Exception var13) {
            throw new QxEx(this.getClass(), "JdDataTable的rows反序列化异常", var13);
        }
    }

    private Class<?> getClass(String clsName) {
        try {
            if (Objects.equals(clsName, "int")) {
                return Integer.TYPE;
            } else if (Objects.equals(clsName, "long")) {
                return Long.TYPE;
            } else if (Objects.equals(clsName, "double")) {
                return Double.TYPE;
            } else if (Objects.equals(clsName, "float")) {
                return Boolean.TYPE;
            } else {
                return Objects.equals(clsName, "float") ? Boolean.TYPE : Class.forName(clsName);
            }
        } catch (Exception var3) {
            return Object.class;
        }
    }

    public void write(JSONSerializer jsonSerializer, Object o, Object o1, Type type, int i) throws IOException {
        String ss = "";
        List<IDataColumn> columns = (List)o;
    }

    public int getFastMatchToken() {
        return 0;
    }
}
