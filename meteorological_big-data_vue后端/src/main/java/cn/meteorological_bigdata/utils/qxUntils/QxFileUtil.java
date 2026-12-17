package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.SearchFileOption;
import cn.meteorological_bigdata.exception.QxEx;
import com.bestvike.linq.Linq;

import java.io.*;
import java.nio.file.*;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class QxFileUtil {

    public QxFileUtil() {
    }

    public static String getFileSize(long size) {
        if (size <= 0L) {
            return "0b";
        } else {
            List<String> bj = Linq.of(new String[]{"b", "KB", "MB", "GB", "TB", "EB"}).toList();
            int index = 0;

            double dsize;
            for(dsize = (double)size; dsize >= 1024.0; dsize /= 1024.0) {
                ++index;
            }

            Double dtest1 = Double.valueOf(String.format("%.2f", dsize));
            return dtest1 + (String)bj.get(index);
        }
    }

    public static String getFileNameExtension(String fileName) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                return "";
            } else {
                return fileName.indexOf(".") <= 0 ? "" : fileName.substring(fileName.lastIndexOf(".")).toUpperCase();
            }
        } catch (Exception var2) {
            throw new QxEx(QxFileUtil.class, "获取文件的扩展名", var2);
        }
    }

    public static String getFileNameWithoutExtension(String fileName) {
        try {
            File file = new File(fileName);
            String name = file.getName();
            String extension = getFileNameExtension(fileName);
            return name.substring(0, name.length() - extension.length());
        } catch (Exception var4) {
            throw new QxEx(QxFileUtil.class, "获取文件名(不包含扩展名)", var4);
        }
    }

    public static String getFileName(String fileName) {
        try {
            File file = new File(fileName);
            String name = file.getName();
            return name;
        } catch (Exception var3) {
            throw new QxEx(QxFileUtil.class, "获取文件名错误", var3);
        }
    }

    public static void saveBytesToFile(String fileName, byte[] bytes) {
        saveBytesToFile(fileName, bytes, false);
    }

    public static void saveBytesToFile(String fileName, byte[] bytes, boolean isOverwrite) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else if (bytes == null) {
                throw new QxEx("bytes为空");
            } else {
                File file = new File(fileName);
                if (file.isDirectory() == Boolean.TRUE) {
                    throw new QxEx("saveFileName是一个路径:" + fileName);
                } else {
                    if (file.getParentFile().exists() == Boolean.FALSE) {
                        file.getParentFile().mkdirs();
                    }

                    if (file.exists() == Boolean.TRUE) {
                        if (isOverwrite == Boolean.FALSE) {
                            throw new QxEx("文件已存在:" + fileName);
                        }

                        file.delete();
                    }

                    Files.write(Paths.get(fileName), bytes, new OpenOption[]{StandardOpenOption.CREATE});
                }
            }
        } catch (Exception var4) {
            throw new QxEx(QxFileUtil.class, "将byte[]写入文件", var4);
        }
    }

    public static void saveBytesToFile(String fileName, byte[] bytes, StandardOpenOption option) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                if (file.isDirectory() == Boolean.TRUE) {
                    throw new QxEx("saveFileName是一个路径:" + fileName);
                } else {
                    Files.write(Paths.get(fileName), bytes, new OpenOption[]{option});
                }
            }
        } catch (Exception var4) {
            throw new QxEx(QxFileUtil.class, "将byte[]写入文件", var4);
        }
    }

    public static byte[] getFileToBytes(File file) throws QxEx {
        try {
            if (file.isDirectory() == Boolean.TRUE) {
                throw new QxEx("saveFileName是一个路径:" + file.getName());
            } else if (file.exists() == Boolean.FALSE) {
                throw new QxEx("不存在文件:" + file.getName());
            } else {
                return Files.readAllBytes(Paths.get(file.toURI()));
            }
        } catch (Exception var2) {
            throw new QxEx(QxFileUtil.class, "获取文件的byte[]", var2);
        }
    }

    public static byte[] getFileToBytes(String fileName) throws QxEx {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                return getFileToBytes(file);
            }
        } catch (Exception var2) {
            throw new QxEx(QxFileUtil.class, "获取文件的byte[]", var2);
        }
    }

    public static byte[] getFileToBytes(String fileName, int offset, int len) {
        InputStream inStream = null;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        byte[] var7;
        try {
            inStream = getFileToInputStream(fileName);
            byte[] bytes;
            if (inStream.available() <= offset) {
                bytes = new byte[0];
                return bytes;
            }

            if (offset > 0) {
                inStream.skip((long)offset);
            }

            bytes = new byte[len];
            int n = inStream.read(bytes);
            if (n != -1) {
                output.write(bytes, 0, n);
            }

            var7 = output.toByteArray();
        } catch (Exception var11) {
            throw new QxEx(QxFileUtil.class, "获取文件的byte[]", var11);
        } finally {
            QxCloseUtil.close(output);
            QxCloseUtil.close(inStream);
        }

        return var7;
    }

    public static InputStream getFileToInputStream(String fileName) throws QxEx {
        try {
            if (fileName != null && !StringUntil.isEmpty(fileName)) {
                File file = new File(fileName);
                if (file.exists() != Boolean.FALSE && !file.isDirectory()) {
                    FileInputStream inputStream = new FileInputStream(file);
                    return inputStream;
                } else {
                    throw new QxEx("文件不存在:" + fileName);
                }
            } else {
                throw new QxEx("fileName不能为空");
            }
        } catch (Exception var3) {
            throw new QxEx(QxFileUtil.class, "读取文件的InputStream", var3);
        }
    }

    public static Object getFileMd5(byte[] fileBytes) {
        InputStream inputStream = null;

        try {
            MessageDigest messagedigest;
            if (fileBytes == null) {
                messagedigest = null;
                return messagedigest;
            } else {
                inputStream = QxByteUtil.GetBytesToInputStream(fileBytes);
                messagedigest = MessageDigest.getInstance("MD5");
                byte[] bytes = new byte[8192];

                int length;
                while((length = inputStream.read(bytes, 0, bytes.length)) != -1) {
                    messagedigest.update(bytes, 0, length);
                }

                String md5 = QxByteUtil.getBytesToHexString(messagedigest.digest());
                String var6 = md5;
                return var6;
            }
        } catch (Exception var10) {
            Object var3 = null;
            return (String)var3;
        } finally {
            QxCloseUtil.close(inputStream);
        }
    }

    public static String getFileMd5(String inputFile) {
        int bufferSize = 261120;
        FileInputStream fileInputStream = null;
        DigestInputStream digestInputStream = null;

        Object var5;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(inputFile);
            digestInputStream = new DigestInputStream(fileInputStream, messageDigest);
            byte[] buffer = new byte[bufferSize];

            while(digestInputStream.read(buffer) > 0) {
            }

            messageDigest = digestInputStream.getMessageDigest();
            byte[] resultByteArray = messageDigest.digest();
            String var7 = QxByteUtil.getBytesToHexString(resultByteArray);
            return var7;
        } catch (Throwable var11) {
            var5 = null;
        } finally {
            QxCloseUtil.close(digestInputStream);
            QxCloseUtil.close(fileInputStream);
        }

        return (String)var5;
    }

    public static List<String> getFiles(String filePath) {
        return getFiles(filePath, (List)(new ArrayList()), SearchFileOption.TopDirectoryOnly);
    }

    public static List<String> getFiles(String filePath, String searchPattern, SearchFileOption option) {
        ArrayList<String> patterns = new ArrayList();
        patterns.add(searchPattern);
        return getFiles(filePath, (List)patterns, option);
    }

    public static List<String> getFiles(String filePath, List<String> searchPatterns, SearchFileOption option) {
        try {
            ArrayList<String> patterns = new ArrayList();
            Iterator var4 = searchPatterns.iterator();

            while(true) {
                String item;
                do {
                    do {
                        if (!var4.hasNext()) {
                            ArrayList<String> list = new ArrayList();
                            File path = new File(filePath);
                            if (path.exists() != Boolean.FALSE && path.isDirectory() != Boolean.FALSE) {
                                File[] var6 = path.listFiles();
                                int var7 = var6.length;

                                for(int var8 = 0; var8 < var7; ++var8) {
                                    File file = var6[var8];
                                    if (file.isDirectory() && option == SearchFileOption.AllDirectories) {
                                        List<String> infiles = getFiles(file.getAbsolutePath(), (List)patterns, option);
                                        list.addAll(infiles);
                                    } else if (StringUntil.isEmpty(patterns)) {
                                        list.add(file.getAbsolutePath());
                                    } else {
                                        String extension = getFileNameExtension(file.getAbsolutePath());
                                        if (patterns.contains(extension) || patterns.contains(".*")) {
                                            list.add(file.getAbsolutePath());
                                        }
                                    }
                                }

                                return list;
                            }

                            throw new QxEx("文件夹不存在:" + filePath);
                        }

                        item = (String)var4.next();
                    } while(StringUntil.isEmpty(item));
                } while(item.contains(".") == Boolean.FALSE);

                while(item.toCharArray()[0] != '.') {
                    item = item.substring(1);
                }

                patterns.add(item.toUpperCase());
            }
        } catch (Exception var11) {
            throw new QxEx(QxFileUtil.class, "获取文件夹下的所有文件或文件夹", var11);
        }
    }

    public static void copyPath(String sourcePath, String toPath) {
        try {
            File sPath = new File(sourcePath);
            if (sPath.exists() != Boolean.FALSE && sPath.isDirectory() != Boolean.FALSE) {
                String[] filePath = sPath.list();
                if ((new File(toPath)).exists() == Boolean.FALSE) {
                    (new File(toPath)).mkdir();
                }

                for(int i = 0; i < filePath.length; ++i) {
                    if ((new File(sourcePath + File.separator + filePath[i])).isDirectory()) {
                        copyPath(sourcePath + File.separator + filePath[i], toPath + File.separator + filePath[i]);
                    }

                    if ((new File(sourcePath + File.separator + filePath[i])).isFile()) {
                        copyFile(sourcePath + File.separator + filePath[i], toPath + File.separator + filePath[i]);
                    }
                }

            } else {
                throw new QxEx("文件夹不存在:" + sourcePath);
            }
        } catch (Exception var5) {
            throw new QxEx(QxFileUtil.class, "复制指定路径", var5);
        }
    }

    public static void copyFile(String sourceFile, String toFile) {
        FileInputStream in = null;
        FileOutputStream out = null;

        try {
            File oldFile = new File(sourceFile);
            File file = new File(toFile);
            in = new FileInputStream(oldFile);
            out = new FileOutputStream(file);
            byte[] buffer = new byte[1048576];

            for(int len = in.read(buffer); len > 0; len = in.read(buffer)) {
                out.write(buffer, 0, len);
            }
        } catch (Exception var11) {
            throw new QxEx(QxFileUtil.class, "复制指定文件", var11);
        } finally {
            QxCloseUtil.close(out);
            QxCloseUtil.close(in);
        }

    }

    public static void moveTo(String sourceFile, String toFile) {
        File sFile = new File(sourceFile);
        if (sFile.exists() != Boolean.FALSE && sFile.isFile() != Boolean.FALSE) {
            File tFile = new File(toFile);
            if (tFile.exists() != Boolean.TRUE && tFile.isDirectory() != Boolean.TRUE) {
                (new File(sourceFile)).renameTo(new File(toFile));
            } else {
                throw new QxEx("文件已不存在：" + toFile);
            }
        } else {
            throw new QxEx("文件不存在：" + sourceFile);
        }
    }

    public static void deleteFile(File file) {
        deleteFile(file, false);
    }

    public static void deleteFile(String fileName) {
        deleteFile(fileName, false);
    }

    public static void deleteFile(String fileName, boolean throwEx) {
        deleteFile(new File(fileName), throwEx);
    }

    public static void deleteFile(File file, boolean throwEx) {
        try {
            if (file.exists() == Boolean.FALSE || file.isFile() == Boolean.FALSE) {
                if (throwEx) {
                    throw new QxEx("文件不存在:" + file.getName());
                }

                return;
            }

            boolean status = file.delete();
            if (status == Boolean.FALSE && throwEx) {
                throw new QxEx("删除文件状态:" + status + " -> " + file.getName());
            }
        } catch (Exception var3) {
            if (throwEx) {
                throw new QxEx(QxFileUtil.class, "删除指定文件", var3);
            }
        }

    }

    public static boolean createShortcut(String runFileName, String lnkFileName) {
        try {
            Path target = Paths.get(runFileName);
            Path link = Paths.get(lnkFileName);
            Files.createSymbolicLink(link, target);
            return true;
        } catch (Throwable var4) {
            return false;
        }
    }

    public static void close(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭inputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭OutputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(FileInputStream fileInputStream) {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭fileInputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭inputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(BufferedOutputStream bufferedOutputStream) {
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭bufferedOutputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(BufferedWriter bufferedWriter) {
        if (bufferedWriter != null) {
            try {
                bufferedWriter.close();
            } catch (Exception var2) {
                System.out.println("关闭BufferedWriter时错误:" + var2.getMessage());
            }

        }
    }

    public static void close(ByteArrayOutputStream byteArrayOutputStream) {
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Exception var2) {
                System.out.println("关闭bufferedOutputStream时错误:" + var2.getMessage());
            }

        }
    }

    public static void main(String[] args) {

    }

    public static boolean hasFile(String file) {
        return (new File(file)).exists();
    }
}
