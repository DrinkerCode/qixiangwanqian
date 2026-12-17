package cn.meteorological_bigdata.enums;

import com.bestvike.linq.Linq;

public enum ImageType {
    JPG,
    JPEG,
    GIF,
    PNG,
    BMP,
    ICO;

    private ImageType() {
    }

    public String getValue() {
        return this.name();
    }

    public static ImageType getImageType(String type) {
        return type == null ? null : (ImageType) Linq.of(values()).where((g) -> {
            return g.name().toLowerCase().equals(type);
        }).firstOrDefault();
    }
}
