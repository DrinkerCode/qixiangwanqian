package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.entity.untilEntity.QxParameter;
import cn.meteorological_bigdata.entity.untilEntity.QxSection;
import cn.meteorological_bigdata.exception.QxEx;
import com.bestvike.linq.Linq;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public final class QxIniUtil {
    public QxIniUtil() {
    }

    private static void getParameters(QxSection section, List<String> list, AtomicInteger i) {
        for(; i.get() < list.size(); i.addAndGet(1)) {
            QxParameter paramInfo = getParameter((String)list.get(i.get()));
            if (paramInfo != null) {
                section.parameters.add(paramInfo);
            } else if (isSection((String)list.get(i.get())) == Boolean.TRUE) {
                i.addAndGet(-1);
                return;
            }
        }

    }

    private static QxSection getSection(String line) {
        if (isSection(line) == Boolean.FALSE) {
            return null;
        } else {
            int start = line.indexOf("[");
            int end = line.indexOf("]");
            int rek = line.indexOf(";", end + 1);
            QxSection info = new QxSection();
            info.name = line.substring(start + 1, end).trim();
            if (rek > 0) {
                info.comment = line.substring(rek + 1).trim();
            } else {
                info.comment = "";
            }

            return info;
        }
    }

    private static QxParameter getParameter(String line) {
        if (isParameter(line) == Boolean.FALSE) {
            return null;
        } else {
            int start = line.indexOf("=");
            int rek = line.indexOf(";", start + 1);
            QxParameter info = new QxParameter();
            info.name = line.substring(0, start).trim();
            if (rek > 0) {
                info.value = line.substring(start + 1, rek).trim();
                info.comment = line.substring(rek + 1).trim();
            } else {
                info.value = line.substring(start + 1).trim();
                info.comment = "";
            }

            return info;
        }
    }

    private static boolean isSection(String line) {
        int start = line.indexOf("[");
        int end = line.indexOf("]");
        if (start >= 0 && end > 0 && start < end) {
            if (StringUntil.isNotEmpty(line.substring(0, start))) {
                return false;
            } else if (end == line.length() - 1) {
                return true;
            } else {
                String endStr = line.substring(end + 1);
                return !StringUntil.isNotEmpty(endStr) || endStr.trim().startsWith(";") != Boolean.FALSE;
            }
        } else {
            return false;
        }
    }

    private static boolean isParameter(String line) {
        int start = line.indexOf("=");
        if (start <= 0) {
            return false;
        } else if (StringUntil.isEmpty(line.substring(0, start))) {
            return false;
        } else {
            return !line.substring(0, start).contains(";");
        }
    }

    private static String format(String value) {
        value = value.replace("\r\n", "\n");
        value = value.replace("\n", "");
        return value;
    }

    public static List<QxSection> get(String fileName) {
        File file = new File(fileName);
        if (file.exists() != Boolean.FALSE && file.isDirectory() != Boolean.TRUE) {
            List<String> list = QxTextUtil.getListString(fileName);
            return getByListString(list);
        } else {
            return null;
        }
    }

    public static List<QxSection> getByString(String value) {
        List<String> list = Linq.of(value.replace("\r\n", "\n").split("\n", -1)).toList();
        return getByListString(list);
    }

    public static List<QxSection> getByListString(List<String> list) {
        ArrayList<QxSection> result = new ArrayList();

        for(AtomicInteger i = new AtomicInteger(0); i.get() < list.size(); i.addAndGet(1)) {
            QxSection sectionInfo = getSection((String)list.get(i.get()));
            if (sectionInfo != null) {
                i.addAndGet(1);
                getParameters(sectionInfo, list, i);
                result.add(sectionInfo);
            }
        }

        return result;
    }

    public static void save(String fileName, final QxSection section) {
        save(fileName, (List)(new ArrayList<QxSection>() {
            {
                this.add(section);
            }
        }), false);
    }

    public static void save(String fileName, final QxSection section, boolean isOverWrite) {
        save(fileName, (List)(new ArrayList<QxSection>() {
            {
                this.add(section);
            }
        }), isOverWrite);
    }

    public static void save(String fileName, List<QxSection> sections, boolean isOverWrite) {
        File file = new File(fileName);
        if (file.isDirectory()) {
            throw new QxEx("配置保存的文件,不能是一个路径的名称");
        } else if (isOverWrite == Boolean.FALSE && file.exists() == Boolean.TRUE) {
            throw new QxEx("配置保存的文件已经存在 -> " + fileName);
        } else {
            StringBuilder sb = new StringBuilder();

            for(Iterator var5 = sections.iterator(); var5.hasNext(); sb.append("\r\n")) {
                QxSection item = (QxSection)var5.next();
                sb.append("[" + format(item.name) + "]");
                if (StringUntil.isNotEmpty(item.comment)) {
                    sb.append(" ;" + format(item.comment) + "\r\n");
                } else {
                    sb.append("\r\n");
                }

                if (item.parameters != null) {
                    Iterator var7 = item.parameters.iterator();

                    while(var7.hasNext()) {
                        QxParameter param = (QxParameter)var7.next();
                        sb.append(format(param.name) + " = " + format(param.value));
                        if (StringUntil.isNotEmpty(param.comment)) {
                            sb.append(" ;" + format(param.comment) + "\r\n");
                        } else {
                            sb.append("\r\n");
                        }
                    }
                }
            }

            QxTextUtil.save(fileName, sb.toString());
        }
    }

    public static String getValue(List<QxSection> list, String sectionName, String parameterName) {
        return getValue(list, sectionName, parameterName, false);
    }

    public static String getValue(List<QxSection> list, String sectionName, String parameterName, boolean isIgnoreCase) {
        QxSection config = (QxSection)Linq.of(list).where((g) -> {
            return Objects.equals(g.name, sectionName);
        }).firstOrDefault();
        if (config == null) {
            return "";
        } else {
            QxParameter parameter = null;
            if (isIgnoreCase) {
                parameter = (QxParameter)Linq.of(config.parameters).where((g) -> {
                    return StringUntil.isNotEmpty(g.name) && g.name.equalsIgnoreCase(parameterName);
                }).firstOrDefault();
            } else {
                parameter = (QxParameter)Linq.of(config.parameters).where((g) -> {
                    return Objects.equals(g.name, parameterName);
                }).firstOrDefault();
            }

            return parameter == null ? "" : parameter.value;
        }
    }

    public static QxParameter getParameter(String fileName, String parameter) {
        return getParameter(fileName, (String)null, parameter, false);
    }

    public static QxParameter getParameter(String fileName, String parameter, boolean isIgnoreCase) {
        return getParameter(fileName, (String)null, parameter, isIgnoreCase);
    }

    public static QxParameter getParameter(String fileName, String section, String parameter) {
        return getParameter(fileName, section, parameter, false);
    }

    public static QxParameter getParameter(String fileName, String section, String parameter, boolean isIgnoreCase) {
        if (StringUntil.isEmpty(parameter)) {
            return null;
        } else {
            File file = new File(fileName);
            if (file.exists() != Boolean.FALSE && file.isDirectory() != Boolean.TRUE) {
                List<String> list = QxTextUtil.getListString(fileName);
                int i = 0;
                if (StringUntil.isNotEmpty(section)) {
                    for(; i < list.size(); ++i) {
                        QxSection sectionInfo = getSection((String)list.get(i));
                        if (sectionInfo != null) {
                            if (isIgnoreCase && sectionInfo.name.equalsIgnoreCase(section)) {
                                ++i;
                                break;
                            }

                            if (Objects.equals(sectionInfo.name, section)) {
                                ++i;
                                break;
                            }
                        }
                    }
                }

                for(; i < list.size(); ++i) {
                    QxParameter paramInfo = getParameter((String)list.get(i));
                    if (paramInfo != null) {
                        if (isIgnoreCase && paramInfo.name.equalsIgnoreCase(parameter)) {
                            return paramInfo;
                        }

                        if (Objects.equals(paramInfo.name, parameter)) {
                            return paramInfo;
                        }
                    } else if (StringUntil.isNotEmpty(section) && isSection((String)list.get(i)) == Boolean.TRUE) {
                        return null;
                    }
                }

                return null;
            } else {
                return null;
            }
        }
    }

    public static void setValue(String fileName, QxParameter parameter) {
        setValue(fileName, (String)null, parameter.name, parameter.value, parameter.comment, false);
    }

    public static void setValue(String fileName, String section, QxParameter parameter) {
        setValue(fileName, section, parameter.name, parameter.value, parameter.comment, false);
    }

    public static void setValue(String fileName, String parameter, String value) {
        setValue(fileName, (String)null, parameter, value, (String)null, false);
    }

    public static void setValue(String fileName, String section, String parameter, String value) {
        setValue(fileName, section, parameter, value, (String)null, false);
    }

    public static void setValue(String fileName, String section, String parameter, String value, boolean isIgnoreCase) {
        setValue(fileName, section, parameter, value, (String)null, isIgnoreCase);
    }

    public static void setValue(String fileName, String section, String parameter, String value, String comment) {
        setValue(fileName, section, parameter, value, comment, false);
    }

    public static void setValue(String fileName, final String section, String parameter, String value, String comment, boolean isIgnoreCase) {
        if (StringUntil.isEmpty(parameter)) {
            throw new QxEx("配置文件[parameter]不能为空");
        } else {
            File file = new File(fileName);
            if (file.exists() == Boolean.FALSE) {
                if (StringUntil.isEmpty(section)) {
                    throw new QxEx("配置文件[section]不能为空");
                } else {
                    final QxParameter paramInfo = new QxParameter();
                    paramInfo.name = parameter;
                    paramInfo.value = value;
                    paramInfo.comment = comment;
                    save(fileName, new QxSection() {
                        {
                            this.name = section;
                            this.parameters.add(paramInfo);
                        }
                    });
                }
            } else {
                int i = 0;
                boolean hasSection = false;
                List<String> list = QxTextUtil.getListString(fileName);
                if (StringUntil.isNotEmpty(section)) {
                    for(; i < list.size(); ++i) {
                        QxSection sectionInfo = getSection((String)list.get(i));
                        if (sectionInfo != null) {
                            if (isIgnoreCase && sectionInfo.name.equalsIgnoreCase(section)) {
                                ++i;
                                hasSection = true;
                                break;
                            }

                            if (Objects.equals(sectionInfo.name, section)) {
                                ++i;
                                hasSection = true;
                                break;
                            }
                        }
                    }
                }

                if (hasSection != Boolean.TRUE && !StringUntil.isEmpty(section)) {
                    if (StringUntil.isEmpty(section)) {
                        throw new QxEx("配置文件[section]不能为空");
                    }

                    if (list.size() > 0 && StringUntil.isNotEmpty(list.get(list.size() - 1))) {
                        list.add("");
                    }

                    String tStr = "[" + format(section) + "]";
                    String vStr = format(parameter) + " = " + format(value);
                    if (StringUntil.isNotEmpty(comment)) {
                        vStr = vStr + " ;" + format(comment);
                    }

                    list.add(tStr);
                    list.add(vStr);
                } else {
                    QxParameter paramInfo = null;

                    boolean hasParam;
                    for(hasParam = false; i < list.size(); ++i) {
                        if (hasSection == Boolean.TRUE && isSection((String)list.get(i)) == Boolean.TRUE) {
                            --i;
                            break;
                        }

                        paramInfo = getParameter((String)list.get(i));
                        if (paramInfo != null) {
                            if (isIgnoreCase && paramInfo.name.equalsIgnoreCase(parameter)) {
                                hasParam = true;
                                break;
                            }

                            if (Objects.equals(paramInfo.name, parameter)) {
                                hasParam = true;
                                break;
                            }
                        }
                    }

                    if (hasParam == Boolean.TRUE) {
                        if (comment == null) {
                            comment = paramInfo.comment;
                        }

                        list.remove(i);
                    }

                    String str = format(parameter) + " = " + format(value);
                    if (StringUntil.isNotEmpty(comment)) {
                        str = str + " ;" + format(comment);
                    }

                    list.add(i, str);
                }

                QxTextUtil.save(fileName, StringUntil.join("\r\n", list));
            }
        }
    }
}
