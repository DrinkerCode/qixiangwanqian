package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.type.classreading.CachingMetadataReaderFactory;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.util.ClassUtils;

import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarFile;

public final class QxClassUtil {
    public QxClassUtil() {
    }

    public static String getClassJarFileName(Class<?> cls) {
        if (cls == null) {
            throw new QxEx("cls不能为空");
        } else {
            String pkgDirName = cls.getPackage().getName().replace('.', '/');
            URL url = QxFileUtil.class.getClassLoader().getResource(pkgDirName);
            if (url == null) {
                return null;
            } else {
                String protocol = url.getProtocol();

                try {
                    if ("file".equals(protocol)) {
                        String filePath = URLDecoder.decode(url.getFile(), "UTF-8") + "/" + cls.getSimpleName() + ".class";
                        return QxFolderUtil.formatFileRoute(filePath);
                    } else if ("jar".equals(protocol)) {
                        JarFile jar = ((JarURLConnection)url.openConnection()).getJarFile();
                        return QxFolderUtil.formatFileRoute(jar.getName());
                    } else {
                        throw new QxEx("未能识别protocol类型:" + protocol);
                    }
                } catch (Exception var5) {
                    throw new QxEx(QxFileUtil.class, "根据Class获取Jar包的路径", var5);
                }
            }
        }
    }

    public static List<Class<?>> getPackageClsList(String pkg) {
        QxLogUtil.info(QxClassUtil.class, "开始扫描包的所有类:" + pkg);
        ArrayList<Class<?>> classList = new ArrayList();
        String pattern = "/**/*.class";

        try {
            pattern = "classpath*:" + ClassUtils.convertClassNameToResourcePath(pkg) + pattern;
            PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
            Resource[] resources = resolver.getResources(pattern);
            ClassLoader loader = ClassLoader.getSystemClassLoader();
            CachingMetadataReaderFactory factory = new CachingMetadataReaderFactory(resolver);
            Resource[] var7 = resources;
            int var8 = resources.length;

            for(int var9 = 0; var9 < var8; ++var9) {
                Resource resource = var7[var9];
                MetadataReader reader = factory.getMetadataReader(resource);
                String classname = reader.getClassMetadata().getClassName();
                if (!StringUntil.isEmpty(classname) && classname.indexOf("$") <= 0) {
                    Class<?> cls = Class.forName(classname, false, loader);
                    classList.add(cls);
                }
            }
        } catch (Exception var14) {
            QxLogUtil.error(QxClassUtil.class, "扫描包的所有类异常", var14);
            var14.printStackTrace();
        }

        QxLogUtil.info(QxClassUtil.class, "扫描包的所有类:" + classList.size() + "个");
        return classList;
    }

    static {

    }
}
