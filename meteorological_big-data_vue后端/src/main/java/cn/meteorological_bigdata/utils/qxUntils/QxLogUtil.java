package cn.meteorological_bigdata.utils.qxUntils;

import ch.qos.logback.classic.Level;
import cn.meteorological_bigdata.entity.untilEntity.QxConstant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public final class QxLogUtil {

    private static boolean isPringLogo = false;
    private static Level level = null;

    public QxLogUtil() {
    }

    static Level getLevel() {
        if (level == null) {
            level = getConsoleLevel();
        }

        return level;
    }

    private static Level getConsoleLevel() {
        String ymlFile = QxConstant.ConfigFolder + "application-system.yml";
        if ((new File(ymlFile)).exists() == Boolean.FALSE) {
            return Level.INFO;
        } else {
            QxYmlUtil yml = new QxYmlUtil(ymlFile);
            String str = yml.getString("spring.jdjqkj.logger.console-level");
            yml.close();
            return StringUntil.isEmpty(str) ? Level.INFO : Level.toLevel(str, Level.INFO);
        }
    }

    private static Logger getLogger(Class<?> cls) {
        return LoggerFactory.getLogger(cls);
    }

    private static String getLogDescColorStr(String level, String logDesc) {
        return "[Qx] " + logDesc;
    }

    public static void info(Class<?> cls, String logDesc) {
        Logger logg = getLogger(cls);
        logg.info(getLogDescColorStr("INFO", logDesc));
    }

    public static void error(Class<?> cls, String logDesc) {
        Logger logg = getLogger(cls);
        logg.error(getLogDescColorStr("ERROR", logDesc));
    }

    public static void error(Class<?> cls, String logDesc, Throwable ex) {
        Logger logg = getLogger(cls);
        logg.error(getLogDescColorStr("ERROR", logDesc), ex);
    }

    public static void warn(Class<?> cls, String logDesc) {
        Logger logg = getLogger(cls);
        logg.warn(getLogDescColorStr("WARN", logDesc));
    }

    public static void warn(Class<?> cls, String logDesc, Throwable ex) {
        Logger logg = getLogger(cls);
        logg.warn(getLogDescColorStr("WARN", logDesc), ex);
    }

    public static void debug(Class<?> cls, String logDesc) {
        Logger logg = getLogger(cls);
        logg.debug(getLogDescColorStr("DEBUG", logDesc));
    }



}
