package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.entity.untilEntity.QxSection;
import cn.meteorological_bigdata.enums.Encoding;
import cn.meteorological_bigdata.exception.QxEx;

import javax.swing.filechooser.FileSystemView;
import java.io.File;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.List;

public final class QxFolderUtil {
    public QxFolderUtil() {
    }

    public static boolean isDev() {
        try {
            String resourcePath = getResourceFolder();
            String jarPath = getJarFolder();
            return resourcePath.toLowerCase().endsWith("classes" + File.separator) && jarPath.toLowerCase().endsWith("target" + File.separator);
        } catch (Exception var2) {
            return false;
        }
    }

    public static String getJarVersion() {
        InputStream stream = QxFolderUtil.class.getResourceAsStream("/version/version.ini");
        byte[] bytes = QxByteUtil.getInputStreamToBytes(stream, true);
        String value = QxByteUtil.getBytesToString(bytes, Encoding.UTF8);
        List<QxSection> config = QxIniUtil.getByString(value);
        return QxIniUtil.getValue(config, "soft", "version");
    }

    public static void createFolder(String pathName, boolean throwEx) {
        try {
            createFolder(pathName);
        } catch (Exception var3) {
            if (throwEx != Boolean.FALSE) {
                throw var3;
            }
        }
    }

    public static void createFolder(String pathName) throws QxEx {
        try {
            if (StringUntil.isEmpty(pathName)) {
                throw new QxEx("pathName不能为空");
            } else {
                File path = new File(pathName);
                if (path.exists() != Boolean.TRUE) {
                    if (path.mkdirs() == Boolean.FALSE) {
                        throw new QxEx("创建文件夹失败:" + path.toString());
                    }
                }
            }
        } catch (Exception var2) {
            throw new QxEx(QxFolderUtil.class, "创建文件夹", var2);
        }
    }

    public static String getJarFolder() {
        String responsePath = getResourceFolder();
        return formatFolder((new File(responsePath)).getParent());
    }

    private static String getResourceFolderByFile() {
        try {
            String folder = formatFolder((new File("")).getCanonicalPath());
            String resourcesFolder = folder + "resources" + File.separator;
            File file = new File(resourcesFolder);
            if (file.exists() == Boolean.FALSE) {
                file.mkdirs();
            }

            return resourcesFolder;
        } catch (Throwable var3) {
            throw new QxEx(QxFolderUtil.class, "获取当前执行目录错误,请检查是否存在resources目录");
        }
    }

    public static String getResourceFolder() {
        try {
            String resourcesFolder = QxFolderUtil.class.getClassLoader().getResource("").getPath();
            resourcesFolder = URLDecoder.decode(resourcesFolder, "utf-8");
            if (!resourcesFolder.toLowerCase().contains("resources") && (!resourcesFolder.toLowerCase().contains("target") || !resourcesFolder.toLowerCase().contains("classes"))) {
                System.out.println("ResourceFolder -> " + resourcesFolder);
                throw new QxEx("");
            } else {
                return formatFolder(resourcesFolder);
            }
        } catch (Exception var1) {
            return getResourceFolderByFile();
        }
    }

    public static String getConfigFolder() {
        String resourceFolder = getResourceFolder();
        String configFolder = "";
        if (isDev()) {
            configFolder = resourceFolder + "config" + File.separator;
        } else {
            configFolder = formatFolder((new File(resourceFolder)).getParent()) + "config" + File.separator;
        }

        File file = new File(configFolder);
        if (file.exists() == Boolean.FALSE) {
            file.mkdirs();
        }

        return configFolder;
    }

    public static String formatFolder(String path) {
        try {
            if (StringUntil.isEmpty(path)) {
                throw new QxEx("path不能为空");
            } else {
                if (path.length() > 3 && path.substring(0, 1).equals("/") && path.substring(2, 3).equals(":")) {
                    path = path.substring(1);
                }

                path = path.replace("\\", "/");
                if (path.endsWith("/") == Boolean.FALSE) {
                    path = path + "/";
                }

                return path.replace("/", File.separator);
            }
        } catch (Exception var2) {
            throw new QxEx(QxFolderUtil.class, "格式化文件夹路径", var2);
        }
    }

    public static String formatFileRoute(String fileName) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                if (fileName.length() > 3 && fileName.substring(0, 1).equals("/") && fileName.substring(2, 3).equals(":")) {
                    fileName = fileName.substring(1);
                }

                fileName = fileName.replace("\\", "/");
                return fileName.replace("/", File.separator);
            }
        } catch (Exception var2) {
            throw new QxEx(QxFolderUtil.class, "格式化文件的路径", var2);
        }
    }

    public static void copyFolder(String sourcePath, String newPath) {
        QxFileUtil.copyPath(sourcePath, newPath);
    }

    public static void deleteFolder(String path, boolean recursive) {
        deleteFolder(path, recursive, true);
    }

    public static void deleteFolder(String path, boolean recursive, boolean throwEx) {
        try {
            File spath = new File(path);
            if (spath.exists() == Boolean.FALSE || spath.isDirectory() == Boolean.FALSE) {
                throw new QxEx("文件夹不存在:" + path);
            }

            File[] files = spath.listFiles();
            if (files.length > 0 && recursive == Boolean.FALSE) {
                throw new QxEx("目录中存在文件或文件夹");
            }

            for(int i = 0; i < files.length; ++i) {
                if (files[i].isFile()) {
                    QxFileUtil.deleteFile(files[i].getAbsolutePath());
                } else if (recursive == Boolean.TRUE) {
                    deleteFolder(files[i].getAbsolutePath(), recursive);
                }
            }

            boolean status = spath.delete();
            if (status == Boolean.FALSE) {
                throw new QxEx("删除文件夹状态:" + status);
            }
        } catch (Exception var6) {
            if (throwEx) {
                throw new QxEx(QxFolderUtil.class, "删除指定文件", var6);
            }
        }

    }

    public static String getHomeFolder() {
        return formatFolder(System.getProperty("user.home"));
    }

    public static String getTempFolder() {
        return formatFolder(System.getProperty("java.io.tmpdir"));
    }

    public static String getDesktopFolder() {
        String folder = FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath();
        return formatFolder(folder);
    }

    public static String getJdkFolder() {
        String folder = System.getProperty("java.home");
        if (folder.toLowerCase().endsWith("jre")) {
            folder = formatFolder((new File(folder)).getParent());
        } else {
            folder = formatFolder(folder);
        }

        String java = folder + "bin/java.exe";
        if ((new File(java)).exists()) {
            return folder;
        } else {
            throw new QxEx("获取JDK路径异常 -> " + folder);
        }
    }
}
