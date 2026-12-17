package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.Encoding;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.utils.DbService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.bestvike.linq.Linq;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;


public final class StringUntil {

    public static boolean isNumeric(String str) {
        Pattern pattern = Pattern.compile("^(\\-|\\+)?\\d+(\\d+)?$");
        return pattern.matcher(str).find();
    }
    public static boolean isEmpty(Object inString) {
        return isEmpty(inString, false);
    }

    public static boolean isEmpty(Object inString, boolean isCheck) {
        if (inString == null) {
            return true;
        } else {
            if (inString instanceof String) {
                String value = String.valueOf(inString).trim();
                if ("".equals(value) || "null".equals(value)) {
                    return true;
                }
            } else {
                if (inString instanceof Map) {
                    if (isCheck == Boolean.FALSE) {
                        return ((Map)inString).size() <= 0;
                    }

                    Map map = (Map)inString;
                    Iterator var3 = map.keySet().iterator();

                    Object item;
                    do {
                        if (!var3.hasNext()) {
                            return true;
                        }

                        item = var3.next();
                    } while(isEmpty(map.get(item)) != Boolean.FALSE);

                    return false;
                }

                if (inString instanceof Collection) {
                    if (isCheck == Boolean.FALSE) {
                        return ((Collection)inString).size() <= 0;
                    }

                    return Linq.of((Collection)inString).where(StringUntil::isNotEmpty).count() <= 0;
                }

                if (inString.getClass().isArray() == Boolean.TRUE) {
                    if (isCheck == Boolean.FALSE) {
                        return Array.getLength(inString) <= 0;
                    }

                    return Linq.of((Object[])((Object[])inString)).where(StringUntil::isNotEmpty).count() <= 0;
                }
            }

            return false;
        }
    }

    public static boolean isNullOrEmpty(Object obj) {
        return isEmpty(obj, true);
    }

    public static boolean isArray(Object array) {
        return array == null ? false : array.getClass().isArray();
    }

    public static Boolean isNotEmpty(Object inString) {
        return isEmpty(inString) == Boolean.FALSE;
    }

    public static Boolean isEmptyArray(String[] arr) {
        if (arr != null && arr.length != 0) {
            List<String> arrList = Linq.of(arr).where((g) -> {
                return isNotEmpty(g);
            }).toList();
            return arrList.size() == 0;
        } else {
            return true;
        }
    }

    public static Boolean isNotEmptyArray(String[] arr) {
        return !isEmptyArray(arr);
    }

    public static Boolean isEmptyListStr(List<String> arr) {
        if (arr != null && arr.size() != 0) {
            List<String> arrList = Linq.of(arr).where((g) -> {
                return isNotEmpty(g);
            }).toList();
            return arrList.size() == 0;
        } else {
            return true;
        }
    }
    public static Boolean isPhoneNum(String phoneNum) {
        return isEmpty(phoneNum) ? false : phoneNum.matches("^1[\\d]{10}$");
    }

    public static Boolean isTelNum(String telNum) {
        return isEmpty(telNum) ? false : telNum.matches("^(\\d{3,4}-)?\\d{6,8}$");
    }

    public static Boolean isChineseString(String chineseString) {
        return isEmpty(chineseString) ? false : chineseString.matches("^[\\u4e00-\\u9fa5]*$");
    }

    public static Boolean isEmailAddress(String emailAddress) {
        return isEmpty(emailAddress) ? false : emailAddress.matches("^([\\w-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([\\w-]+\\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$");
    }
    public static Boolean isIPAddress(String ipAddress) {
        return isEmpty(ipAddress) ? false : ipAddress.matches("^(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[0-9]{1,2})(\\.(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[0-9]{1,2})){3}$");
    }
    public static Boolean isHttpAddress(String httpAddress) {
        return isEmpty(httpAddress) ? false : httpAddress.matches("^http[s]?://([\\w-]+\\.)+[\\w-]+(/[\\w-./?%&=]*)?$");
    }

    public static Boolean isCarNum(String carNum) {
        return isEmpty(carNum) ? false : carNum.toUpperCase().matches("^([京津晋冀蒙辽吉黑沪苏浙皖闽赣鲁豫鄂湘粤桂琼渝川贵云藏陕甘青宁新][ABCDEFGHJKLMNPQRSTUVWXY][1-9DF][1-9ABCDEFGHJKLMNPQRSTUVWXYZ]\\d{3}[1-9DF]|[京津晋冀蒙辽吉黑沪苏浙皖闽赣鲁豫鄂湘粤桂琼渝川贵云藏陕甘青宁新][ABCDEFGHJKLMNPQRSTUVWXY][\\dABCDEFGHJKLNMxPQRSTUVWXYZ]{5})$");
    }

    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String UUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String replaceAll(String sourceStr, String oldStr, String newStr, boolean isIgnoreCase) {
        return isIgnoreCase ? sourceStr.replaceAll("(?i)" + oldStr, newStr) : sourceStr.replace(oldStr, newStr);
    }

    public static String getRandom(int len) {
        char[] ALPHA = new char[]{'3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'G', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y'};
        Random RANDOM = new Random();
        String rString = "";

        for(int i = 0; i < len; ++i) {
            rString = rString + String.valueOf(ALPHA[RANDOM.nextInt(ALPHA.length)]);
        }

        return rString;
    }

    public static String join(String split, List<?> list) {
        return join(split, list.toArray());
    }

    public static String join(String split, Object... objs) {
        StringBuffer sb = new StringBuffer();
        boolean isFirst = true;
        Object[] var4 = objs;
        int var5 = objs.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            Object item = var4[var6];
            if (isFirst) {
                isFirst = false;
                if (item == null || !item.getClass().equals(Character.TYPE) && !item.getClass().equals(Character.class)) {
                    sb.append(toString(item));
                } else {
                    sb.append(((Character)item).toString());
                }
            } else {
                sb.append(split);
                if (item == null || !item.getClass().equals(Character.TYPE) && !item.getClass().equals(Character.class)) {
                    sb.append(toString(item));
                } else {
                    sb.append(((Character)item).toString());
                }
            }
        }

        return sb.toString();
    }
    public static String toString(Object inString) {
        return toQxString(inString, 2);
    }

    private static String toQxString(Object inString, int digits) {
        if (inString == null) {
            return "";
        } else {
            if (inString instanceof BigInteger) {
                inString = ((BigInteger)inString).intValue();
            } else if (inString instanceof BigDecimal) {
                inString = ((BigDecimal)inString).doubleValue();
            } else if (inString instanceof AtomicBoolean) {
                inString = ((AtomicBoolean)inString).get();
            } else if (inString instanceof AtomicInteger) {
                inString = ((AtomicInteger)inString).get();
            } else if (inString instanceof AtomicLong) {
                inString = ((AtomicLong)inString).get();
            } else if (inString instanceof AtomicReference) {
                inString = ((AtomicReference)inString).get();
            }

            if (!inString.getClass().equals(String.class) && !inString.getClass().equals(Long.class) && !inString.getClass().equals(Long.TYPE) && !inString.getClass().equals(Boolean.class) && !inString.getClass().equals(Boolean.TYPE) && !inString.getClass().equals(Integer.class) && !inString.getClass().equals(Integer.TYPE)) {
                if (!inString.getClass().equals(Double.class) && !inString.getClass().equals(Double.TYPE)) {
                    if (!inString.getClass().equals(Float.class) && !inString.getClass().equals(Float.TYPE)) {
                        if (inString.getClass().equals(Date.class) || inString.getClass().equals(LocalDate.class) || inString.getClass().equals(LocalDateTime.class) || inString.getClass().equals(Timestamp.class)) {
                            if (inString.getClass().equals(Date.class)) {
                                return QxDateUtil.getDateToString((Date)inString, "yyyy/MM/dd HH:mm:ss");
                            }

                            if (inString.getClass().equals(LocalDateTime.class)) {
                                return QxDateUtil.getDateToString((LocalDateTime)inString, "yyyy/MM/dd HH:mm:ss");
                            }

                            if (inString.getClass().equals(LocalDate.class)) {
                                return QxDateUtil.getDateToString((LocalDate)inString, "yyyy/MM/dd");
                            }

                            if (inString.getClass().equals(Timestamp.class)) {
                                return QxDateUtil.getDateToString(((Timestamp)inString).toLocalDateTime(), "yyyy/MM/dd HH:mm:ss");
                            }
                        }

                        if (inString.getClass().equals(Time.class) || inString.getClass().equals(LocalTime.class)) {
                            if (inString.getClass().equals(Time.class)) {
                                return QxDateUtil.getTimeToString((Time)inString, "HH:mm:ss");
                            }

                            if (inString.getClass().equals(LocalTime.class)) {
                                return QxDateUtil.getTimeToString((LocalTime)inString, "HH:mm:ss");
                            }
                        }

                        if (inString.getClass().equals(byte[].class)) {
                            return QxByteUtil.getBytesToString((byte[])((byte[])inString), Encoding.UTF8);
                        } else {
                            return inString.getClass().equals(QxDataTable.class) ? ((QxDataTable)inString).toJSON() : toJsonString(inString);
                        }
                    } else {
                        Float value = (Float)inString;
                        return QxDoubleUtil.toString((double)value, digits);
                    }
                } else {
                    Double value = (Double)inString;
                    return QxDoubleUtil.toString(value, digits);
                }
            } else {
                return String.valueOf(inString);
            }
        }
    }
    public static String paddingRight(Object val, int length, String paddingChar) {
        String value;
        for(value = String.valueOf(val); value.length() < length; value = value + paddingChar) {
        }

        return value;
    }
    public static String toJsonString(Object object) {
        return toJsonString(object, false);
    }

    public static String toJsonString(Object object, boolean isPrettyFormat) {
        return toJsonString(object, isPrettyFormat, false);
    }

    public static String toJsonString(Object object, boolean isPrettyFormat, boolean isRemoveNull) {
        if (object == null) {
            return "";
        } else {
            JSON.DEFFAULT_DATE_FORMAT = "yyyy/MM/dd HH:mm:ss";
            ArrayList<SerializerFeature> serializerFeatures = new ArrayList();
            serializerFeatures.add(SerializerFeature.WriteDateUseDateFormat);
            if (isPrettyFormat == Boolean.TRUE) {
                serializerFeatures.add(SerializerFeature.PrettyFormat);
            }

            if (isRemoveNull == Boolean.FALSE) {
                serializerFeatures.add(SerializerFeature.WriteMapNullValue);
            }

            return JSON.toJSONString(object, (SerializerFeature[])Linq.of(serializerFeatures).toArray(SerializerFeature.class));
        }
    }

    public static String toHexString(long value, int hex) {
        if (hex <= 62 && hex >= 2) {
            return hex <= 32 ? Long.toString(value, hex) : toAnyHexString(value, hex);
        } else {
            throw new QxEx("不支持进制:" + hex);
        }
    }
    private static String toAnyHexString(long DB, int Type) {
        char[] H = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        long D = DB;
        String tempD = "";
        if (DB == 0L) {
            tempD = "0";
        }

        while(D != 0L) {
            tempD = H[(int)(D % (long)Type)] + tempD;
            D /= (long)Type;
        }

        return tempD;
    }

    public static long toHexStringToLong(String hexStr, int hex) {
        return toHexStringToLong(hexStr, hex, (Integer)null);
    }

    public static long toHexStringToLong(String hexStr, int hex, Integer defaultValue) {
        try {
            if (hex <= 62 && hex >= 2) {
                return hex <= 32 ? Long.valueOf(hexStr, hex) : toAnyHexLong(hexStr, hex);
            } else {
                throw new QxEx("不支持进制:" + hex);
            }
        } catch (Exception var4) {
            if (defaultValue != null) {
                return (long)defaultValue;
            } else {
                throw new QxEx(StringUntil.class, "字符串转对应进制的long", var4);
            }
        }
    }
    private static long toAnyHexLong(String DB, int Type) {
        if (Type <= 36) {
            DB = DB.toLowerCase();
        }

        char[] H = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        int v = 0;

        for(int index = 0; DB.length() != 0; DB = DB.substring(0, DB.length() - 1)) {
            char[] dbarray = DB.toCharArray();
            ++index;
            if (index == 1) {
                v += Linq.of(H).findIndex((g) -> {
                    return g.equals(dbarray[dbarray.length - 1]);
                });
            } else {
                v = (int)((double)v + (double)Linq.of(H).findIndex((g) -> {
                    return g.equals(dbarray[dbarray.length - 1]);
                }) * Math.pow((double)Type, (double)(index - 1)));
            }
        }

        return (long)v;
    }
}
