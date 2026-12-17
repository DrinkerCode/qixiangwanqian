package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.entity.untilEntity.BuildJavaInfo;
import cn.meteorological_bigdata.enums.Encoding;
import cn.meteorological_bigdata.exception.QxEx;
import com.bestvike.linq.IEnumerable;
import com.bestvike.linq.Linq;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class QxReflectUtil {
    public QxReflectUtil() {
    }

    public static void buildBaseJavaCode(String pkgName, IEnumerable<Class<?>> exclCls, IEnumerable<String> exclMets, List<String> anonymous, String writePath, String newPkgName, String oldClassEndsWith, String newClassEndsWith) {
        List<Class<?>> clslist = QxClassUtil.getPackageClsList(pkgName);
        Iterator var9 = clslist.iterator();

        while(var9.hasNext()) {
            Class<?> item = (Class)var9.next();
            if (item.getName().indexOf("$") <= 0) {
                if (exclCls.count((g) -> {
                    return g.equals(item);
                }) > 0) {
                    System.err.println("忽略了类:" + item);
                } else {
                    BuildJavaInfo javaInfo = new BuildJavaInfo();
                    javaInfo.cls = item;
                    javaInfo.clsPathName = item.getName().replace(pkgName + ".", "");
                    javaInfo.createPathName = getCreatePath(javaInfo.clsPathName, writePath);
                    javaInfo.baseClassName = getBaseClassName(javaInfo.clsPathName, oldClassEndsWith);
                    javaInfo.utilClassName = getUtilClassName(javaInfo.clsPathName, oldClassEndsWith, newClassEndsWith);
                    javaInfo.createJavaFileName = getCreateJavaFile(javaInfo.createPathName, javaInfo.clsPathName, oldClassEndsWith, newClassEndsWith);
                    if (javaInfo.baseClassName == null) {
                        System.err.println("忽略了类:" + item);
                    } else if (javaInfo.utilClassName == null) {
                        System.err.println("忽略了类:" + item);
                    } else {
                        javaInfo.utilSlhVariableName = "super";
                        createJavaCode(javaInfo, exclMets, anonymous, pkgName, newPkgName);
                    }
                }
            }
        }

    }

    private static void createJavaCode(BuildJavaInfo buildJavaInfo, IEnumerable<String> exclMets, List<String> anonymous, String oldPkgName, String newPkgName) {
        StringBuilder sb = new StringBuilder();
        String class_sb = build_Class_Code(buildJavaInfo, oldPkgName, newPkgName);
        String const_sb = build_Constructor_Code(buildJavaInfo, anonymous, buildJavaInfo.cls.getDeclaredConstructors());
        String method_sb = build_Method_Code(buildJavaInfo, exclMets, buildJavaInfo.cls.getMethods(), anonymous);
        sb.append(const_sb.toString());
        sb.append("\n\n");
        sb.append(method_sb.toString());
        String code = class_sb.toString();
        code = code.replace("//{Constructor_Code}", const_sb.toString());
        code = code.replace("//{Method_Code}", method_sb.toString());
        QxTextUtil.save(buildJavaInfo.createJavaFileName, code, Encoding.UTF8);
    }

    private static String build_Method_Code(BuildJavaInfo buildJavaInfo, IEnumerable<String> exclMets, Method[] methods, List<String> anonymous) {
        StringBuilder sb = new StringBuilder();
        Method[] var5 = methods;
        int var6 = methods.length;

        for(int var7 = 0; var7 < var6; ++var7) {
            Method item = var5[var7];
            if (exclMets.count((g) -> {
                return g.equalsIgnoreCase(item.getName());
            }) <= 0 && Modifier.isFinal(item.getModifiers()) != Boolean.TRUE) {
                boolean isStatic = Modifier.isStatic(item.getModifiers());
                Class<?> returnType = item.getReturnType();
                String[] paramStrs = getParamsString(item);
                if (!item.getName().equals("wait") && !item.getName().equals("equals")) {
                    if (paramStrs[0] == null) {
                        paramStrs[0] = "";
                    }
                } else if (paramStrs[0] == null) {
                    continue;
                }

                if (!item.getName().equals("forEach") || !paramStrs[0].equals("")) {
                    String exceptionStr = "";
                    Class[] var13 = item.getExceptionTypes();
                    int var14 = var13.length;

                    int var15;
                    for(var15 = 0; var15 < var14; ++var15) {
                        Class<?> eType = var13[var15];
                        exceptionStr = exceptionStr + (exceptionStr.equals("") ? " throws " : ", ") + eType.getTypeName();
                    }

                    String anStr = "";
                    Annotation[] var19 = item.getAnnotations();
                    var15 = var19.length;

                    for(int var20 = 0; var20 < var15; ++var20) {
                        Annotation ann = var19[var20];
                        anStr = anStr + ann.toString() + "\n";
                    }

                    sb.append(isStatic ? "" : "    @Override\n");
                    sb.append(anStr.equals("") ? "" : "    " + anStr);
                    sb.append("    public " + (isStatic ? "static " : "") + getReturnClassToString(buildJavaInfo, item, paramStrs[0], anonymous) + " " + item.getName() + "(" + paramStrs[0].replace("$", ".") + ")" + exceptionStr + " {" + "\n\n");
                    sb.append("        " + (returnType.equals(Void.TYPE) ? "" : "return ") + (isStatic ? buildJavaInfo.baseClassName : buildJavaInfo.utilSlhVariableName) + "." + item.getName() + "(" + paramStrs[1] + ");" + "\r\n");
                    sb.append("    }\n");
                    sb.append("\n");
                }
            }
        }

        return sb.toString();
    }

    private static String build_Class_Code(BuildJavaInfo buildJavaInfo, String oldPkgName, String newPkgName) {
        File file = new File(buildJavaInfo.createPathName);
        if (file.exists() == Boolean.FALSE) {
            file.mkdirs();
        }

        String interfaceStr = StringUntil.join(",", Linq.of(buildJavaInfo.cls.getInterfaces()).select((g) -> {
            return g.getName();
        }).toList());
        if (StringUntil.isNotEmpty(interfaceStr)) {
            interfaceStr = " implements " + interfaceStr;
        }

        String varArgs = "";
        Type type = buildJavaInfo.cls.getGenericSuperclass();
        if (type != null && type.toString().indexOf("<") >= 0 && type.toString().indexOf(">") >= 0) {
            varArgs = type.toString().substring(type.toString().indexOf("<"));
        }

        String code = "";
        code = code + "package " + newPkgName + (buildJavaInfo.clsPathName.equals(buildJavaInfo.baseClassName) ? "" : "." + buildJavaInfo.clsPathName.replace("." + buildJavaInfo.baseClassName, "")) + ";" + "\n\n";
        code = code + "import " + oldPkgName + "." + buildJavaInfo.clsPathName + ";" + "\n\n";
        code = code + "public class " + buildJavaInfo.utilClassName + varArgs + " extends " + oldPkgName + "." + buildJavaInfo.clsPathName + varArgs + interfaceStr + " {" + "\n\n";
        code = code + "    //region == [构造方法] ==\n\n";
        code = code + "//{Constructor_Code}\n\n";
        code = code + "    //endregion\n\n";
        code = code + "    //region == [公开方法] ==\n\n";
        code = code + "//{Method_Code}\n\n";
        code = code + "    //endregion\n\n";
        code = code + "}\n";
        System.out.println("重写了代码:" + buildJavaInfo.createJavaFileName);
        return code;
    }

    private static String build_Constructor_Code(BuildJavaInfo buildJavaInfo, List<String> anonymous, Constructor<?>[] constructors) {
        String str = "";
        Constructor[] var4 = constructors;
        int var5 = constructors.length;

        label80:
        for(int var6 = 0; var6 < var5; ++var6) {
            Constructor<?> item = var4[var6];
            String paramStrs = "";
            String[] paramNames = new String[0];
            if (item.getParameterCount() > 0) {
                paramNames = getParameterNames(item);
                Parameter[] params = item.getParameters();

                for(int i = 0; i < paramNames.length; ++i) {
                    paramStrs = paramStrs + (paramStrs.equals("") ? "" : ", ") + params[i].getParameterizedType().getTypeName() + " " + paramNames[i];
                }
            }

            List<String> varArgs = new ArrayList();
            Iterator var19 = anonymous.iterator();

            while(true) {
                String exceptionStr;
                do {
                    if (!var19.hasNext()) {
                         varArgs = Linq.of(varArgs).groupBy((g) -> {
                            return g;
                        }).select((g) -> {
                            return (String)g.getKey();
                        }).toList();
                        String isAcessStr = item.getModifiers() == 1 ? "public" : (item.getModifiers() == 4 ? "protected" : "private");
                        if (!isAcessStr.equalsIgnoreCase("private")) {
                            exceptionStr = "";
                            Class[] var13 = item.getExceptionTypes();
                            int var14 = var13.length;

                            for(int var15 = 0; var15 < var14; ++var15) {
                                Class<?> eType = var13[var15];
                                exceptionStr = exceptionStr + (exceptionStr.equals("") ? " throws " : ", ") + eType.getTypeName();
                            }

                            str = str + "    " + isAcessStr + " " + buildJavaInfo.utilClassName + "(" + paramStrs + ")" + exceptionStr + " {" + "\n\n";
                            str = str + "        super(" + StringUntil.join(", ", paramNames) + ");" + "\n";
                            str = str + "    }\n\n";
                        }
                        continue label80;
                    }

                    exceptionStr = (String)var19.next();
                } while(!paramStrs.contains(exceptionStr + " ") && !paramStrs.contains(exceptionStr + "[]") && !paramStrs.contains("<" + exceptionStr) && !paramStrs.contains(exceptionStr + ">"));

                varArgs.add(exceptionStr);
            }
        }

        return str;
    }

    private static String[] getParameterNames(Constructor<?> ctor) {
        try {
            Class<?> cls = Class.forName("org.springframework.core.DefaultParameterNameDiscoverer");
            Object obj = cls.newInstance();
            Method method = getMethod(cls, "getParameterNames", true, (Class)null, ctor.getClass());
            return (String[])((String[])method.invoke(obj, ctor));
        } catch (Exception var4) {
            throw new QxEx(var4.getMessage());
        }
    }

    public static String[] getParameterNames(Method method) {
        try {
            Class<?> cls = Class.forName("org.springframework.core.DefaultParameterNameDiscoverer");
            Object obj = cls.newInstance();
            Method doMethod = getMethod(cls, "getParameterNames", true, (Class)null, method.getClass());
            return (String[])((String[])doMethod.invoke(obj, method));
        } catch (Exception var4) {
            throw new QxEx(var4.getMessage());
        }
    }

    private static String[] getParamsString(Method method) {
        if (method.getParameterCount() <= 0) {
            return new String[]{"", ""};
        } else {
            boolean count = false;
            String paramStrs = "";
            String[] paramNames = getParameterNames(method);
            Parameter[] params = method.getParameters();
            if (paramNames == null) {
                return new String[]{null, ""};
            } else {
                for(int i = 0; i < paramNames.length; ++i) {
                    String typeName = params[i].getParameterizedType().getTypeName();
                    if (params[i].isVarArgs()) {
                        typeName = params[i].toString().split(" ")[0];
                    }

                    paramStrs = paramStrs + (paramStrs.equals("") ? "" : ", ") + typeName + " " + paramNames[i];
                }

                return new String[]{paramStrs, StringUntil.join(", ", paramNames)};
            }
        }
    }

    private static String getReturnClassToString(BuildJavaInfo buildJavaInfo, Method method, String rParamStrs, List<String> anonymous) {
        String paramName = method.getGenericReturnType().getTypeName().replace("$", ".");
        List<String> varArgs = new ArrayList();
        if (Linq.of(anonymous).contains(paramName)) {
            varArgs.add(paramName);
        }

        Iterator var6 = anonymous.iterator();

        while(true) {
            String item;
            do {
                if (!var6.hasNext()) {
                     varArgs = Linq.of(varArgs).groupBy((g) -> {
                        return g;
                    }).select((g) -> {
                        return (String)g.getKey();
                    }).toList();
                    List<String> classVarArgs = new ArrayList();
                    Type type = buildJavaInfo.cls.getGenericSuperclass();
                    if (type != null && type.toString().indexOf("<") >= 0 && type.toString().indexOf(">") >= 0) {
                        String[] splitArgs = type.toString().substring(type.toString().indexOf("<")).replace("<", "").replace(">", "").split(",");
                        classVarArgs = Linq.of(splitArgs).where((g) -> {
                            return StringUntil.isNotEmpty(g);
                        }).toList();
                    }

                    Iterator var13 = ((List)classVarArgs).iterator();

                    while(var13.hasNext()) {
                        String str = (String)var13.next();
                        if (Linq.of(varArgs).count((g) -> {
                            return g.equals(str);
                        }) > 0) {
                            varArgs.remove(str);
                        }
                    }

                    if (varArgs.size() > 0) {
                        return "<" + StringUntil.join(", ", varArgs) + "> " + paramName;
                    }

                    return paramName;
                }

                item = (String)var6.next();
                if (rParamStrs.contains(item + " ") || rParamStrs.contains(item + "[]") || rParamStrs.contains("<" + item) || rParamStrs.contains(item + ">")) {
                    varArgs.add(item);
                }
            } while(!paramName.contains(item + " ") && !paramName.contains(item + "[]") && !paramName.contains("<" + item) && !paramName.contains(item + ">"));

            varArgs.add(item);
        }
    }

    private static String getCreatePath(String clsPathName, String writePath) {
        String[] paths = clsPathName.split("\\.", 0);
        if (paths.length == 1) {
            return writePath;
        } else {
            String createPath = writePath;

            for(int i = 0; i < paths.length - 1; ++i) {
                createPath = createPath + paths[i] + "/";
            }

            return createPath;
        }
    }

    private static String getCreateJavaFile(String createPathName, String clsPathName, String oldClassEndsWith, String newClassEndsWith) {
        String[] paths = clsPathName.split("\\.", 0);
        String clsName = paths[paths.length - 1];
        if (clsName.endsWith(oldClassEndsWith) == Boolean.FALSE) {
            return null;
        } else {
            String newClsName = clsName.substring(0, clsName.length() - oldClassEndsWith.length()) + newClassEndsWith;
            String javaFileName = newClsName + ".java";
            return createPathName + javaFileName;
        }
    }

    private static String getBaseClassName(String clsPathName, String classEndsWith) {
        String[] paths = clsPathName.split("\\.", 0);
        String clsName = paths[paths.length - 1];
        return clsName.endsWith(classEndsWith) == Boolean.FALSE ? null : clsName;
    }

    private static String getUtilClassName(String clsPathName, String oldClassEndsWith, String newClassEndsWith) {
        String[] paths = clsPathName.split("\\.", 0);
        String clsName = paths[paths.length - 1];
        return clsName.length() - oldClassEndsWith.length() < 0 ? null : clsName.substring(0, clsName.length() - oldClassEndsWith.length()) + newClassEndsWith;
    }

    public static Field getField(Class<?> cls, String fieldName) {
        return getField(cls, fieldName, true);
    }

    public static Field getField(Class<?> cls, Class<?> fieldType) {
        for(Class<?> i = cls; i != null && i != Object.class; i = i.getSuperclass()) {
            Field field = (Field)Linq.of(i.getDeclaredFields()).firstOrDefault((g) -> {
                return g.getType().equals(fieldType);
            });
            if (field != null) {
                field.setAccessible(true);
                return field;
            }
        }

        return null;
    }

    public static Field getField(Class<?> cls, String fieldName, boolean isIgnoreCase) {
        Field field = null;

        for(Class<?> i = cls; i != null && i != Object.class; i = i.getSuperclass()) {
            if (isIgnoreCase) {
                field = (Field)Linq.of(i.getDeclaredFields()).firstOrDefault((g) -> {
                    return g.getName().equalsIgnoreCase(fieldName);
                });
            } else {
                field = (Field)Linq.of(i.getDeclaredFields()).firstOrDefault((g) -> {
                    return g.getName().equals(fieldName);
                });
            }

            if (field != null) {
                field.setAccessible(true);
                return field;
            }
        }

        return null;
    }

    public static Object getValue(Class<?> cls, String fieldName) {
        return getValue(cls, fieldName, true);
    }

    public static Object getValue(Class<?> cls, String fieldName, boolean isIgnoreCase) {
        Field field = getField(cls, fieldName, isIgnoreCase);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                return field.get((Object)null);
            }
        } catch (Exception var5) {
            throw new QxEx(QxReflectUtil.class, "未能反射类中的字段:" + cls.getName() + " -> 字段名称:" + fieldName, var5);
        }
    }

    public static Object getValue(Class<?> cls, Class<?> type) {
        Field field = getField(cls, type);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                return field.get((Object)null);
            }
        } catch (Exception var4) {
            throw new QxEx("未能反射类中的字段:" + cls.getName() + " -> 字段类型:" + type.getName(), var4);
        }
    }

    public static Object getValue(Object obj, Class<?> type) {
        Field field = getField(obj.getClass(), type);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                return field.get(obj);
            }
        } catch (Exception var4) {
            throw new QxEx("未能反射类中的字段:" + obj.getClass().getName() + " -> 字段类型:" + type.getName(), var4);
        }
    }

    public static Object getValue(Object obj, String fieldName) {
        return getValue(obj, fieldName, true);
    }

    public static Object getValue(Object obj, String fieldName, boolean isIgnoreCase) {
        Field field = getField(obj.getClass(), fieldName, isIgnoreCase);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                return field.get(obj);
            }
        } catch (Exception var5) {
            throw new QxEx("未能反射类中的字段:" + obj.getClass().getName() + " -> 字段名称:" + fieldName, var5);
        }
    }

    public static <T> void setValue(Class<?> cls, Class<T> fieldType, T setValue) {
        Field field = getField(cls, fieldType);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                field.set((Object)null, setValue);
            }
        } catch (Exception var5) {
            throw new QxEx("未能反射类中的字段:" + cls.getName() + " -> 字段名类型:" + fieldType.getName(), var5);
        }
    }

    public static void setValue(Class<?> cls, String fieldName, Object setValue) {
        setValue(cls, fieldName, true, setValue);
    }

    public static void setValue(Class<?> cls, String fieldName, boolean isIgnoreCase, Object setValue) {
        Field field = getField(cls, fieldName, isIgnoreCase);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                field.set((Object)null, setValue);
            }
        } catch (Exception var6) {
            throw new QxEx("未能反射类中的字段:" + cls.getName() + " -> 字段名称:" + fieldName, var6);
        }
    }

    public static <T> void setValue(Object obj, Class<T> fieldType, T setValue) {
        Field field = getField(obj.getClass(), fieldType);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                field.set(obj, setValue);
            }
        } catch (Exception var5) {
            throw new QxEx("未能反射类中的字段:" + obj.getClass().getName() + " -> 字段名类型:" + fieldType.getName(), var5);
        }
    }

    public static void setValue(Object obj, String fieldName, Object setValue) {
        setValue(obj, fieldName, true, setValue);
    }

    public static void setValue(Object obj, String fieldName, boolean isIgnoreCase, Object setValue) {
        Field field = getField(obj.getClass(), fieldName, isIgnoreCase);

        try {
            if (field == null) {
                throw new QxEx("未能找到指定字段");
            } else {
                field.set(obj, setValue);
            }
        } catch (Exception var6) {
            throw new QxEx("未能反射类中的字段:" + obj.getClass().getName() + " -> 字段名称:" + fieldName, var6);
        }
    }

    public static Method getMethod(Class<?> cls, String methodName) {
        return getMethod(cls, methodName, true);
    }

    public static Method getMethod(Class<?> cls, String methodName, boolean isIgnoreCase) {
        return getMethod(cls, methodName, isIgnoreCase, (Class)null, (Class[])null);
    }

    public static Method getMethod(Class<?> cls, String methodName, boolean isIgnoreCase, Class<?> returnCls, Class<?>... paramCls) {
        List<Method> methods = null;
        Class<?> i = cls;

        while(true) {
            if (i != null && i != Object.class) {
                if (isIgnoreCase) {
                    methods = Linq.of(i.getDeclaredMethods()).where((g) -> {
                        return g.getName().equalsIgnoreCase(methodName);
                    }).toList();
                } else {
                    methods = Linq.of(i.getDeclaredMethods()).where((g) -> {
                        return g.getName().equals(methodName);
                    }).toList();
                }

                if (methods.size() > 1 && returnCls == null && paramCls == null) {
                    throw new QxEx("在类中存在重载方法:" + cls.getName() + " -> 方法名称:" + methodName);
                }

                Method item;
                label85: {
                    if (methods.size() > 0) {
                        Iterator var7 = methods.iterator();

                        label68:
                        while(true) {
                            do {
                                do {
                                    if (!var7.hasNext()) {
                                        break label68;
                                    }

                                    item = (Method)var7.next();
                                } while(returnCls != null && item.getReturnType().equals(returnCls) == Boolean.FALSE);

                                if (paramCls == null) {
                                    break label85;
                                }
                            } while(item.getParameterCount() != paramCls.length);

                            Class<?>[] methodParamTypes = item.getParameterTypes();
                            boolean isSameParam = true;

                            for(int j = 0; j < methodParamTypes.length; ++j) {
                                if (methodParamTypes[j].equals(paramCls[j]) == Boolean.FALSE) {
                                    isSameParam = false;
                                    break;
                                }
                            }

                            if (isSameParam != Boolean.FALSE) {
                                break label85;
                            }
                        }
                    }

                    i = i.getSuperclass();
                    continue;
                }

                item.setAccessible(true);
                return item;
            }

            return null;
        }
    }

    public static <T> Constructor<T> getConstructor(Class<T> cls, Object... params) {
        return getConstructor(cls, (Class[])null, params);
    }

    public static <T> Constructor<T> getConstructor(Class<T> cls, Class<?>[] paramCls, Object... params) {
        IEnumerable<Constructor<?>> list = Linq.of(cls.getDeclaredConstructors());
        if (params != null && params.length != 0) {
            Iterator var4 = list.where((g) -> {
                return g.getParameterCount() == params.length;
            }).iterator();

            Constructor item;
            boolean isSameParam;
            do {
                if (!var4.hasNext()) {
                    return null;
                }

                item = (Constructor)var4.next();
                isSameParam = false;
                Class<?>[] conParamTypes = item.getParameterTypes();

                for(int j = 0; j < conParamTypes.length; ++j) {
                    Class<?> pCls = null;
                    if (paramCls != null && paramCls.length == conParamTypes.length) {
                        pCls = paramCls[j];
                    }

                    if (params[j] != null) {
                        pCls = params[j].getClass();
                    }

                    if (pCls != null) {
                        while(pCls != Object.class) {
                            if (conParamTypes[j].equals(pCls) != Boolean.FALSE) {
                                isSameParam = true;
                                break;
                            }

                            pCls = pCls.getSuperclass();
                        }
                    }
                }
            } while(isSameParam != Boolean.TRUE);

            return item;
        } else {
            return (Constructor)list.where((g) -> {
                return g.getParameterCount() == 0;
            }).firstOrDefault();
        }
    }

    static {

    }
}
