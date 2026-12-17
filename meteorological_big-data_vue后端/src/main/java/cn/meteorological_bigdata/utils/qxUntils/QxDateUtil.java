package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.entity.untilEntity.DateFormatRegex;
import cn.meteorological_bigdata.exception.QxEx;

import java.sql.Time;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class QxDateUtil {
    private static final List<DateFormatRegex> dateFormatlist = new ArrayList();
    private static final List<DateFormatRegex> timeFormatlist = new ArrayList();
    public static String getDateToString() throws QxEx {
        return getDateToString(LocalDateTime.now());
    }

    public static String getDateToString(LocalDate localDate) throws QxEx {
        try {
            if (localDate == null) {
                throw new QxEx("localDate 不能为空");
            } else {
                return getDateToString((LocalDate)localDate, (String)null);
            }
        } catch (Exception var2) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var2);
        }
    }

    public static String getDateToString(LocalDateTime localDateTime) throws QxEx {
        try {
            if (localDateTime == null) {
                throw new QxEx("localDateTime 不能为空");
            } else {
                return getDateToString((LocalDateTime)localDateTime, (String)null);
            }
        } catch (Exception var2) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var2);
        }
    }

    public static String getDateToString(Date date) throws QxEx {
        try {
            if (date == null) {
                throw new QxEx("date 不能为空");
            } else {
                return getDateToString((Date)date, (String)null);
            }
        } catch (Exception var2) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var2);
        }
    }

    public static String getDateToString(String format) throws QxEx {
        return getDateToString(LocalDateTime.now(), format);
    }

    public static String getDateToString(LocalDate localDate, String format) throws QxEx {
        try {
            if (localDate == null) {
                throw new QxEx("localDate 不能为空");
            } else {
                LocalDateTime localDateTime = localDate.atTime(LocalTime.of(0, 0));
                return getDateToString(localDateTime, format);
            }
        } catch (Exception var3) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var3);
        }
    }

    public static String getDateToString(LocalDateTime localDateTime, String format) {
        try {
            if (localDateTime == null) {
                throw new QxEx("localDateTime 不能为空");
            } else {
                if (StringUntil.isEmpty(format)) {
                    format = "yyyy/MM/dd HH:mm:ss";
                }

                DateTimeFormatter df = DateTimeFormatter.ofPattern(format);
                return df.format(localDateTime);
            }
        } catch (Exception var3) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var3);
        }
    }

    public static String getDateToString(Date date, String format) {
        try {
            if (date == null) {
                throw new QxEx("date 不能为空");
            } else {
                LocalDateTime localDateTime = getDateToLocalDateTime(date);
                return getDateToString(localDateTime, format);
            }
        } catch (Exception var3) {
            throw new QxEx(QxDateUtil.class, "将日期转字符串", var3);
        }
    }
    public static LocalDateTime getLocalDateTimeByStamp(long Stamp) {
        return getDateToLocalDateTime(new Date(Stamp));
    }

    public static LocalDateTime getLocalDateTimeByStampOf10(long tenOfStamp) {
        return getDateToLocalDateTime(new Date(tenOfStamp * 1000L));
    }

    public static LocalDateTime getDateToLocalDateTime(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    public static Date getLocalDateToDate(LocalDate localDate) {
        LocalDateTime localDateTime = localDate.atTime(LocalTime.of(0, 0));
        return getLocalDateTimeToDate(localDateTime);
    }

    public static Date getLocalDateTimeToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static String getTimeToString() {
        return getTimeToString(LocalTime.now());
    }

    public static String getTimeToString(Time time) {
        try {
            if (time == null) {
                throw new QxEx("time 不能为空");
            } else {
                return getTimeToString(time.toLocalTime());
            }
        } catch (Exception var2) {
            throw new QxEx(QxDateUtil.class, "将时间转字符串", var2);
        }
    }

    public static String getTimeToString(Time time, String format) {
        try {
            if (time == null) {
                throw new QxEx("time 不能为空");
            } else {
                return getTimeToString(time.toLocalTime(), format);
            }
        } catch (Exception var3) {
            throw new QxEx(QxDateUtil.class, "将时间转字符串", var3);
        }
    }

    public static String getTimeToString(LocalTime localTime) {
        try {
            if (localTime == null) {
                throw new QxEx("localTime 不能为空");
            } else {
                return getTimeToString(localTime, "HH:mm:ss");
            }
        } catch (Exception var2) {
            throw new QxEx(QxDateUtil.class, "将时间转字符串", var2);
        }
    }

    public static String getTimeToString(LocalTime localTime, String format) throws QxEx {
        try {
            if (localTime == null) {
                throw new QxEx("localTime 不能为空");
            } else {
                if (StringUntil.isEmpty(format)) {
                    format = "HH:mm:ss";
                }

                LocalDateTime localDateTime = localTime.atDate(LocalDate.of(1, 1, 1));
                return getDateToString(localDateTime, format);
            }
        } catch (Exception var3) {
            throw new QxEx(QxDateUtil.class, "将时间转字符串", var3);
        }
    }

    public static LocalDateTime getStringToLocalDateTime(String dateString) {
        String dateStr = getStringToDateString(dateString);
        if (StringUntil.isEmpty(dateStr)) {
            try {
                return LocalDateTime.parse(dateString);
            } catch (Exception var3) {
                return null;
            }
        } else {
            return dateStr.length() > 10 ? getStringToLocalDateTime(dateStr, "yyyy/MM/dd HH:mm:ss") : getStringToLocalDateTime(dateStr, "yyyy/MM/dd");
        }
    }
    public static LocalDateTime getStringToLocalDateTime(String dateString, String dateFormat) {
        try {
            SimpleDateFormat df = new SimpleDateFormat(dateFormat);
            Date date = df.parse(dateString);
            return getDateToLocalDateTime(date);
        } catch (Exception var5) {
            try {
                return LocalDateTime.parse(dateString, DateTimeFormatter.ofPattern(dateFormat));
            } catch (Exception var4) {
                return null;
            }
        }
    }
    public static String getStringToDateString(String dateString) {
        if (dateString.contains("T")) {
            try {
                LocalDateTime dateTime = LocalDateTime.parse(dateString);
                if (dateTime != null) {
                    return getDateToString(dateTime);
                }
            } catch (Exception var4) {
            }
        }

        dateString = dateStringFormat(dateString);

        try {
            DateFormatRegex regexItem = null;
            Iterator var2 = dateFormatlist.iterator();

            while(var2.hasNext()) {
                DateFormatRegex item = (DateFormatRegex)var2.next();
                if (dateString.matches(item.regex)) {
                    regexItem = item;
                    break;
                }
            }

            if (regexItem == null) {
                return null;
            } else {
                SimpleDateFormat df = new SimpleDateFormat(regexItem.inFormat);
                Date date = df.parse(regexItem.before(dateString));
                return getDateToString(getDateToLocalDateTime(date), regexItem.toFormat);
            }
        } catch (Exception var5) {
            QxLogUtil.warn(QxDateUtil.class, "将日期的字符串转为标准的日期字符串错误", var5);
            return null;
        }
    }

    private static String dateStringFormat(String str) {
        if (str != null && !"".equals(str.trim()) && str.length() > 2) {
            String dateStr = str.trim().replace(" ", "-");
            dateStr = dateStr.replaceAll("\\+\\d\\d$", "");
            dateStr = dateStr.replace("\\", "-");
            dateStr = dateStr.replace("/", "-");
            dateStr = dateStr.replace("-", "-");
            dateStr = dateStr.replace(".", "-");
            dateStr = dateStr.replace(",", "-");
            dateStr = dateStr.replace(":", "-");
            dateStr = dateStr.replace("_", "-");
            dateStr = dateStr.replace("年", "-");
            dateStr = dateStr.replace("月", "-");
            dateStr = dateStr.replace("日", "-");
            dateStr = dateStr.replace("时", "-");
            dateStr = dateStr.replace("分", "-");
            dateStr = dateStr.replace("点", "-");
            dateStr = dateStr.replace("分", "-");
            dateStr = dateStr.replace("秒", "-");
            dateStr = dateStr.replaceAll("[^0-9-A-Za-z]", "");
            dateStr = dateStr.replace("--", "-");
            if (dateStr.length() > 2 && dateStr.substring(0, 1).equals("-")) {
                dateStr = dateStr.substring(1);
            }

            if (dateStr.length() > 2 && dateStr.substring(dateStr.length() - 1).equals("-")) {
                dateStr = dateStr.substring(0, dateStr.length() - 1);
            }

            if (dateStr.length() > 2 && "-".equals(dateStr.substring(dateStr.length() - 1))) {
                dateStr = dateStr.substring(0, dateStr.length() - 1);
            }

            return !"".equals(dateStr) && dateStr.length() > 2 ? dateStr : str;
        } else {
            return str;
        }
    }

    public static LocalTime getStringToLocalTime(String timeString) {
        timeString = dateStringFormat(timeString);
        if (StringUntil.isEmpty(timeString)) {
            return null;
        } else {
            DateFormatRegex regexItem = null;
            Iterator var2 = timeFormatlist.iterator();

            while(var2.hasNext()) {
                DateFormatRegex item = (DateFormatRegex)var2.next();
                if (timeString.matches(item.regex)) {
                    regexItem = item;
                    break;
                }
            }

            if (regexItem == null) {
                return null;
            } else {
                try {
                    SimpleDateFormat f = new SimpleDateFormat(regexItem.inFormat);
                    Date date = f.parse(regexItem.before(timeString));
                    return getDateToLocalDateTime(date).toLocalTime();
                } catch (Exception var4) {
                    return null;
                }
            }
        }
    }
}
