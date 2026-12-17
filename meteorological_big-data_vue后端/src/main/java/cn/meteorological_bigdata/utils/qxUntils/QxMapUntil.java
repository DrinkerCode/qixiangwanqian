package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.security.IDataColumn;
import cn.meteorological_bigdata.security.IDataRow;
import cn.meteorological_bigdata.security.IDataTable;
import com.bestvike.linq.Linq;

import java.util.*;

public final class QxMapUntil {
    public QxMapUntil() {
    }

    public static Map<String, Object> getMap(Map map) {
        HashMap<String, Object> result = new HashMap();
        Iterator var2 = map.keySet().iterator();

        while(var2.hasNext()) {
            Object item = var2.next();
            result.put(StringUntil.toString(item), map.get(item));
        }

        return result;
    }

    public static boolean isEmpty(Map map) {
        return map == null || map.size() <= 0;
    }

    public static String getString(Map map, String key, String defaultValue) {
        if (map.containsKey(key)) {
            Object val = map.get(key);
            return StringUntil.toString(val);
        } else {
            return defaultValue;
        }
    }

    public static List<String> getMapKeyToList(Map<String, Object> map) {
        ArrayList<String> keyList = new ArrayList();
        return (List)(map != null && map.size() > 0 ? Linq.of(map.entrySet()).select((g) -> {
            return (String)g.getKey();
        }).toList() : keyList);
    }

    public static List<Object> getMapValueToList(Map<String, Object> map) {
        ArrayList<Object> keyList = new ArrayList();
        return (List)(map != null && map.size() > 0 ? Linq.of(map.entrySet()).select((g) -> {
            return g.getValue();
        }).toList() : keyList);
    }

    public static <T> T getMapToEntity(Class<T> cls, Map map) {
        return QxEntityUtil.getMapToEntity(cls, map);
    }

    public static <T> T getMapToEntity(Map map, Class<T> cls) {
        return QxEntityUtil.getMapToEntity(cls, map);
    }

    public static <T> List<T> getListMapToListEntity(Class<T> cls, List<Map<String, Object>> list) {
        return QxEntityUtil.getListMapToListEntity(cls, list);
    }

    public static <T> Map<String, Object> getEntityToMap(T entity) {
        return QxEntityUtil.getEntityToMap(entity);
    }

    public static <T> List<Map<String, Object>> getListEntityToListMap(List<T> list) {
        return QxEntityUtil.getListEntityToListMap(list);
    }

    public static List<Map<String, Object>> getDataTableToMapList(IDataTable table) {
        ArrayList<Map<String, Object>> result = new ArrayList();
        if (table != null && table.getRowSize() > 0) {
            Iterator var2 = table.getRows().iterator();

            while(var2.hasNext()) {
                IDataRow item = (IDataRow)var2.next();
                HashMap<String, Object> map = new HashMap();
                Iterator var5 = table.getColumns().iterator();

                while(var5.hasNext()) {
                    IDataColumn column = (IDataColumn)var5.next();
                    map.put(column.getColumnName(), item.getValue(column));
                }

                result.add(map);
            }

            return result;
        } else {
            return result;
        }
    }

    static {
    }
}
