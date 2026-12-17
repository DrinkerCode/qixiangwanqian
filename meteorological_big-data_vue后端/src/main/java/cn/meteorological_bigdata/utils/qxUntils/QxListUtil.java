package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.IDataTable;

import java.util.*;

public final class QxListUtil {
    public QxListUtil() {
    }

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <T> List<T> getPageList(List<T> dataList, int page, int pageSize) {
        int totalPage = dataList.size() / pageSize + 1;
        int totalCount = dataList.size();
        List subList;
        if (page < totalPage) {
            subList = dataList.subList(pageSize * (page - 1), pageSize * page);
        } else {
            subList = dataList.subList(pageSize * (page - 1), totalCount);
        }

        return subList;
    }

    public static <T> List<List<T>> splitList(List<T> list, int splitCount) {
        int length = list.size();
        long totalLength = (long)length + (long)splitCount - 1L;
        long num = totalLength / (long)splitCount;
        List<List<T>> newList = new ArrayList();

        for(int i = 0; (long)i < num; ++i) {
            int fromIndex = i * splitCount;
            int toIndex = (i + 1) * splitCount < length ? (i + 1) * splitCount : length;
            newList.add(list.subList(fromIndex, toIndex));
        }

        return newList;
    }

    public static List<Map<String, Object>> getDataTableToMapList(QxDataTable table) {
        return (List)(table != null && table.getColumns().size() > 0 && table.getRows().size() > 0 ? table.toMaps() : new ArrayList());
    }

    public static IDataTable getMapListToDataTable(List<Map<String, Object>> maps) {
        return QxDataTable.toDataTable(maps);
    }

    public static <T> List<Map<String, Object>> getListEntityToMapList(List<T> list) {
        return getListEntityToMapList(list, false);
    }

    public static <T> List<Map<String, Object>> getListEntityToMapList(List<T> list, boolean toKeyLower) {
        if (list != null && list.size() > 0) {
            try {
                ArrayList<Map<String, Object>> result = new ArrayList();
                Iterator var3 = list.iterator();

                while(var3.hasNext()) {
                    var item = var3.next();
                    result.add(QxEntityUtil.getEntityToMap(item, toKeyLower));
                }

                return result;
            } catch (Exception var5) {
                throw new QxEx(QxListUtil.class, "将Entity对象转为Map对象", var5);
            }
        } else {
            return new ArrayList();
        }
    }

    public static <T> List<T> getMapListToListEntity(List<Map<String, Object>> list, Class<T> cls) {
        return getMapListToListEntity(cls, list);
    }

    public static <T> List<T> getMapListToListEntity(Class<T> cls, List<Map<String, Object>> list) {
        try {
            ArrayList<T> result = new ArrayList();
            Iterator var3 = list.iterator();

            while(var3.hasNext()) {
                Map<String, Object> item = (Map)var3.next();
                T entity = QxEntityUtil.getMapToEntity(cls, item);
                result.add(entity);
            }

            return result;
        } catch (Exception var6) {
            throw new QxEx(QxListUtil.class, "将List<Map>对象转为List<Entity>对象", var6);
        }
    }

    public static boolean isContains(List<String> list, List<String> con, boolean isNeedAll) {
        boolean allConed = false;
        Iterator var4 = con.iterator();

        boolean isConed;
        do {
            if (!var4.hasNext()) {
                return allConed;
            }

            String str = (String)var4.next();
            isConed = false;
            Iterator var7 = list.iterator();

            while(var7.hasNext()) {
                String strL = (String)var7.next();
                if (strL.contains(str)) {
                    isConed = true;
                    if (!isNeedAll) {
                        return true;
                    }
                }
            }

            allConed = isConed;
        } while(isConed || !isNeedAll);

        return false;
    }

    static {
    }
}
