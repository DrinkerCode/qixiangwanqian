package cn.meteorological_bigdata.enums;

import com.bestvike.linq.Linq;

public enum Encoding {
    UTF8("UTF-8"),
    GB2312("GB2312"),
    UTF16LE("UTF-16LE"),
    UTF16BE("UTF-16BE"),
    GBK("GBK");

    private String value;

    private Encoding(String v) {
        this.value = v;
    }

    public String getValue() {
        return this.value;
    }

    public static Encoding getEncoding(String encoding) {
        if (encoding == null) {
            return null;
        } else {
            Encoding en = (Encoding) Linq.of(values()).where((g) -> {
                return g.value.toLowerCase().equals(encoding);
            }).firstOrDefault();
            if (en == null) {
                en = (Encoding)Linq.of(values()).where((g) -> {
                    return g.value.replace("-", "").toLowerCase().equals(encoding);
                }).firstOrDefault();
            }

            return en;
        }
    }
}
