package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import com.bestvike.linq.Linq;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.*;

public final class QxEntityUtil {
    public QxEntityUtil() {
    }

    public static <F, T> T copyEntity(F fromT, Class<T> cls, Boolean isAddSuper) {
        try {
            T toT = cls.newInstance();
            copyEntity(fromT, toT, isAddSuper);
            return toT;
        } catch (Throwable var4) {
            throw new QxEx("复制实体类异常", var4);
        }
    }

    public static <F, T> void copyEntity(F fromT, T toT, Boolean isAddSuper) {
        List<Field> fFields = Linq.of(fromT.getClass().getDeclaredFields()).toList();
        List<Field> tFields = Linq.of(toT.getClass().getDeclaredFields()).toList();
        if (isAddSuper) {
            Field[] tSuperFields = toT.getClass().getSuperclass().getDeclaredFields();
            Field[] fSuperFields = fromT.getClass().getSuperclass().getDeclaredFields();
            if (fromT.getClass().equals(Object.class) == Boolean.FALSE) {
                fFields.addAll(Linq.of(fSuperFields).toList());
            }

            if (toT.getClass().equals(Object.class) == Boolean.FALSE) {
                tFields.addAll(Linq.of(tSuperFields).toList());
            }
        }

        Iterator var10 = tFields.iterator();

        while(var10.hasNext()) {
            Field item = (Field)var10.next();
            item.setAccessible(true);
            Field fField = (Field)Linq.of(fFields).firstOrDefault((g) -> {
                return g.getName().equals(item.getName());
            });
            if (fField != null) {
                try {
                    fField.setAccessible(true);
                    item.set(toT, fField.get(fromT));
                } catch (Exception var9) {
                }
            }
        }

    }

    public static <T> List<T> deepCopy(List<T> src) {
        try {
            ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
            Throwable var2 = null;

            Object var9;
            try {
                ObjectOutputStream outputStream = new ObjectOutputStream(byteOut);
                Throwable var4 = null;

                try {
                    outputStream.writeObject(src);
                    ByteArrayInputStream byteIn = new ByteArrayInputStream(byteOut.toByteArray());
                    Throwable var6 = null;

                    try {
                        ObjectInputStream inputStream = new ObjectInputStream(byteIn);
                        Throwable var8 = null;

                        try {
                            var9 = (List)inputStream.readObject();
                        } catch (Throwable var85) {
                            var9 = var85;
                            var8 = var85;
                            throw var85;
                        } finally {
                            if (inputStream != null) {
                                if (var8 != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable var84) {
                                        var8.addSuppressed(var84);
                                    }
                                } else {
                                    inputStream.close();
                                }
                            }

                        }
                    } catch (Throwable var87) {
                        var6 = var87;
                        throw var87;
                    } finally {
                        if (byteIn != null) {
                            if (var6 != null) {
                                try {
                                    byteIn.close();
                                } catch (Throwable var83) {
                                    var6.addSuppressed(var83);
                                }
                            } else {
                                byteIn.close();
                            }
                        }

                    }
                } catch (Throwable var89) {
                    var4 = var89;
                    throw var89;
                } finally {
                    if (outputStream != null) {
                        if (var4 != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable var82) {
                                var4.addSuppressed(var82);
                            }
                        } else {
                            outputStream.close();
                        }
                    }

                }
            } catch (Throwable var91) {
                var2 = var91;
                throw var91;
            } finally {
                if (byteOut != null) {
                    if (var2 != null) {
                        try {
                            byteOut.close();
                        } catch (Throwable var81) {
                            var2.addSuppressed(var81);
                        }
                    } else {
                        byteOut.close();
                    }
                }

            }

            return (List)var9;
        } catch (Exception var93) {
            return Collections.emptyList();
        }
    }

    public static <T> T getMapToEntity(Class<T> cls, Map map) {
        if (map == null) {
            return null;
        } else {
            try {
                T t = cls.newInstance();
                List<Field> fields = Linq.of(cls.getDeclaredFields()).toList();
                fields.addAll(Linq.of(cls.getFields()).toList());
                List<String> mapKeys = QxMapUntil.getMapKeyToList(map);
                Iterator var5 = mapKeys.iterator();

                while(true) {
                    String key;
                    Field field;
                    do {
                        if (!var5.hasNext()) {
                            return t;
                        }

                        key = (String)var5.next();
                        String finalKey = key;
                        field = (Field)Linq.of(fields).where((g) -> {
                            return g.getName().equals(finalKey);
                        }).firstOrDefault();
                        if (field != null) {
                            break;
                        }

                        String finalKey1 = key;
                        field = (Field)Linq.of(fields).where((g) -> {
                            return g.getName().equalsIgnoreCase(finalKey1);
                        }).firstOrDefault();
                    } while(field == null);

                    field.setAccessible(true);
                    Object keyValue = map.get(key);
                    field.set(t, QxTypeUtil.getTypeValue(field.getType(), keyValue));
                }
            } catch (Exception var9) {
                throw new QxEx(QxEntityUtil.class, "将Map对象转为Entity对象", var9);
            }
        }
    }

    public static <T> List<T> getListMapToListEntity(Class<T> cls, List<Map<String, Object>> list) {
        return QxListUtil.getMapListToListEntity(cls, list);
    }

    public static <T> Map<String, Object> getEntityToMap(T entity) {
        return getEntityToMap(entity, false);
    }

    public static <T> Map<String, Object> getEntityToMap(T entity, boolean toKeyLower) {
        if (entity == null) {
            return null;
        } else {
            try {
                HashMap<String, Object> map = new HashMap();
                Field[] var3 = entity.getClass().getFields();
                int var4 = var3.length;

                for(int var5 = 0; var5 < var4; ++var5) {
                    Field item = var3[var5];
                    item.setAccessible(true);
                    map.put(toKeyLower ? item.getName().toLowerCase() : item.getName(), item.get(entity));
                }

                return map;
            } catch (Exception var7) {
                throw new QxEx(QxEntityUtil.class, "将Entity对象转为Map对象", var7);
            }
        }
    }

    public static <T> List<Map<String, Object>> getListEntityToListMap(List<T> list) {
        return QxListUtil.getListEntityToMapList(list);
    }
}
