package cn.meteorological_bigdata.entity.untilEntity;

import cn.meteorological_bigdata.security.QxListenerObject1;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormatRegex implements Serializable {
    public String regex;
    public String inFormat;
    public String toFormat;
    private QxListenerObject1<String, String> handler;

    public DateFormatRegex(String r, String i, String t) {
        this(r, i, t, (QxListenerObject1)null);
    }

    public DateFormatRegex(String r, String i, String t, QxListenerObject1<String, String> handler) {
        this.regex = r;
        this.inFormat = i;
        this.toFormat = t;
        this.handler = handler;
    }

    public String before(String dateStr) {
        return this.handler != null ? (String)this.handler.apply(dateStr) : dateStr;
    }

    public String formatDateStr(String dateStr, String toFormat) {
        return this.formatDateStr(dateStr, this.inFormat, toFormat);
    }

    public String formatDateStr(String dateStr, String inFormat, String toFormat) {
        String n_dateStr = this.before(dateStr);
        if (n_dateStr == null) {
            return null;
        } else {
            try {
                SimpleDateFormat df = new SimpleDateFormat(this.inFormat);
                Date date = df.parse(n_dateStr);
                Class<?> cls = Class.forName("cn.meteorological_bigdata.utils.DbService$QxDateUtil");
                Method method = cls.getMethod("getDateToString", Date.class, String.class);
                return (String)method.invoke((Object)null, date, toFormat);
            } catch (Throwable var9) {
                return null;
            }
        }
    }
}
