package cn.meteorological_bigdata.entity.untilEntity;

import java.util.ArrayList;
import java.util.List;

public class QxConstant {
    public static final String JarFolder;
    public static final String ConfigFolder;
    public static final String ResourceFolder;
    public static final int Zero = 0;
    public static final Object Null = null;
    public static final String Empty = "";
    public static final boolean False = false;
    public static final boolean True = true;
    public static final List EmptyList = new ArrayList();
    public static final String[] EmptySarray = new String[0];
    public static final Object[] EmptyOarray = new Object[0];

    public QxConstant() {
    }

    static {
        String jarFolder = "";
        String configFolder = "";
        String resourceFolder = "";

        try {
            Class<?> cls = Class.forName("cn.meteorological_bigdata.utils.qxUntils.QxFolderUtil");
            jarFolder = (String)cls.getMethod("getJarFolder").invoke((Object)null);
            configFolder = (String)cls.getMethod("getConfigFolder").invoke((Object)null);
            resourceFolder = (String)cls.getMethod("getResourceFolder").invoke((Object)null);
        } catch (Exception var4) {
            System.err.println("初始化配置文件错误:" + var4.getMessage());
        }

        JarFolder = jarFolder;
        ConfigFolder = configFolder;
        ResourceFolder = resourceFolder;
    }
}
