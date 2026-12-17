package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.Encoding;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.QxTxtReaderInterface;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.List;

public final class QxTextUtil {
    public QxTextUtil() {
    }

    public static Encoding getEncoding(File sourceFile) {
        Encoding charset = Encoding.GBK;
        byte[] first3Bytes = new byte[3];
        BufferedInputStream bis = null;

        try {
            boolean checked = false;
            bis = new BufferedInputStream(new FileInputStream(sourceFile));
            bis.mark(0);
            int read = bis.read(first3Bytes, 0, 3);
            Encoding var12;
            if (read == -1) {
                var12 = charset;
                return var12;
            }

            if (first3Bytes[0] == -1 && first3Bytes[1] == -2) {
                charset = Encoding.UTF16LE;
                checked = true;
            } else if (first3Bytes[0] == -2 && first3Bytes[1] == -1) {
                charset = Encoding.UTF16BE;
                checked = true;
            } else if (first3Bytes[0] == -17 && first3Bytes[1] == -69 && first3Bytes[2] == -65) {
                charset = Encoding.UTF8;
                checked = true;
            }

            bis.reset();
            if (checked == Boolean.TRUE) {
                var12 = charset;
                return var12;
            }

            int loc = 0;

            label178:
            do {
                do {
                    if ((read = bis.read()) == -1) {
                        return charset;
                    }

                    ++loc;
                    if (read >= 240 || 128 <= read && read <= 191) {
                        return charset;
                    }

                    if (192 <= read && read <= 223) {
                        read = bis.read();
                        continue label178;
                    }
                } while(224 > read || read > 239);

                read = bis.read();
                if (128 <= read && read <= 191) {
                    read = bis.read();
                    if (128 <= read && read <= 191) {
                        charset = Encoding.UTF8;
                    }
                }
                break;
            } while(128 <= read && read <= 191);
        } catch (Exception var10) {
            QxLogUtil.warn(QxTextUtil.class, "读取文件字符编码", var10);
        } finally {
            QxCloseUtil.close(bis);
        }

        return charset;
    }

    public static Encoding getEncoding(InputStream inputStream) {
        Encoding charset = Encoding.GBK;
        byte[] first3Bytes = new byte[3];
        BufferedInputStream bis = null;

        try {
            boolean checked = false;
            bis = new BufferedInputStream(inputStream);
            bis.mark(0);
            int read = bis.read(first3Bytes, 0, 3);
            Encoding var12;
            if (read == -1) {
                var12 = charset;
                return var12;
            }

            if (first3Bytes[0] == -1 && first3Bytes[1] == -2) {
                charset = Encoding.UTF16LE;
                checked = true;
            } else if (first3Bytes[0] == -2 && first3Bytes[1] == -1) {
                charset = Encoding.UTF16BE;
                checked = true;
            } else if (first3Bytes[0] == -17 && first3Bytes[1] == -69 && first3Bytes[2] == -65) {
                charset = Encoding.UTF8;
                checked = true;
            }

            bis.reset();
            if (checked == Boolean.TRUE) {
                var12 = charset;
                return var12;
            }

            int loc = 0;

            label178:
            do {
                do {
                    if ((read = bis.read()) == -1) {
                        return charset;
                    }

                    ++loc;
                    if (read >= 240 || 128 <= read && read <= 191) {
                        return charset;
                    }

                    if (192 <= read && read <= 223) {
                        read = bis.read();
                        continue label178;
                    }
                } while(224 > read || read > 239);

                read = bis.read();
                if (128 <= read && read <= 191) {
                    read = bis.read();
                    if (128 <= read && read <= 191) {
                        charset = Encoding.UTF8;
                    }
                }
                break;
            } while(128 <= read && read <= 191);
        } catch (Exception var10) {
            QxLogUtil.warn(QxTextUtil.class, "读取文件字符编码", var10);
        } finally {
            QxCloseUtil.close(bis);
        }

        return charset;
    }

    public static Encoding getEncoding(byte[] bytes) {
        Encoding charset = Encoding.GBK;
        byte[] first3Bytes = new byte[3];
        int read = -1;

        for(int i = 0; i < 3 && i < bytes.length; ++i) {
            ++read;
            first3Bytes[i] = bytes[i];
        }

        if (read == -1) {
            return charset;
        } else {
            try {
                boolean checked = false;
                if (first3Bytes[0] == -1 && first3Bytes[1] == -2) {
                    charset = Encoding.UTF16LE;
                    checked = true;
                } else if (first3Bytes[0] == -2 && first3Bytes[1] == -1) {
                    charset = Encoding.UTF16BE;
                    checked = true;
                } else if (first3Bytes[0] == -17 && first3Bytes[1] == -69 && first3Bytes[2] == -65) {
                    charset = Encoding.UTF8;
                    checked = true;
                }

                if (checked == Boolean.TRUE) {
                    return charset;
                }

                for(int i = 0; i < bytes.length; ++i) {
                    read = bytes[i];
                    if (read >= 240 || 128 <= read && read <= 191) {
                        break;
                    }

                    if (192 <= read && read <= 223 && i + 1 < bytes.length) {
                        read = bytes[i + 1];
                        if (128 > read || read > 191) {
                            break;
                        }
                    } else if (224 <= read && read <= 239 && i + 1 < bytes.length) {
                        read = bytes[i + 1];
                        if (128 <= read && read <= 191 && i + 2 < bytes.length) {
                            read = bytes[i + 2];
                            if (128 <= read && read <= 191) {
                                charset = Encoding.UTF8;
                            }
                        }
                        break;
                    }
                }
            } catch (Exception var6) {
                QxLogUtil.warn(QxTextUtil.class, "读取文件字符编码", var6);
            }

            return charset;
        }
    }

    public static String getString(File file) {
        try {
            if (file.exists() == Boolean.FALSE && file.isFile() == Boolean.FALSE) {
                throw new QxEx("文件不存在:" + file.getName());
            } else {
                Encoding encoding = getEncoding(file);
                return getString(file, encoding);
            }
        } catch (Exception var2) {
            throw new QxEx(QxTextUtil.class, "获取文件内容", var2);
        }
    }

    public static String getString(String fileName) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                if (file.exists() == Boolean.FALSE && file.isFile() == Boolean.FALSE) {
                    throw new QxEx("文件不存在:" + fileName);
                } else {
                    return getString(file);
                }
            }
        } catch (Exception var2) {
            throw new QxEx(QxTextUtil.class, "获取文件内容", var2);
        }
    }

    public static String getString(String fileName, Encoding encoding) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                return getString(file, encoding);
            }
        } catch (Exception var3) {
            throw new QxEx(QxTextUtil.class, "获取文件内容", var3);
        }
    }

    public static String getString(File file, Encoding encoding) {
        try {
            if (file.exists() == Boolean.FALSE && file.isFile() == Boolean.FALSE) {
                throw new QxEx("文件不存在:" + file);
            } else {
                byte[] bytes = QxFileUtil.getFileToBytes(file);
                return bytes == null ? "" : new String(bytes, encoding.getValue());
            }
        } catch (Exception var3) {
            throw new QxEx(QxTextUtil.class, "获取文件内容", var3);
        }
    }

    public static List<String> getListString(String fileName) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                if (file.exists() == Boolean.FALSE && file.isFile() == Boolean.FALSE) {
                    throw new QxEx("文件不存在:" + fileName);
                } else {
                    Encoding encoding = getEncoding(file);
                    return getListString(fileName, encoding);
                }
            }
        } catch (Exception var3) {
            throw new QxEx(QxTextUtil.class, "获取文件内容的List<String>", var3);
        }
    }

    public static List<String> getListString(String fileName, Encoding encoding) {
        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(fileName);
                if (file.exists() == Boolean.FALSE && file.isFile() == Boolean.FALSE) {
                    throw new QxEx("文件不存在:" + fileName);
                } else {
                    return Files.readAllLines(Paths.get(fileName), Charset.forName(encoding.getValue()));
                }
            }
        } catch (Exception var3) {
            throw new QxEx(QxTextUtil.class, "获取文件内容的List<String>", var3);
        }
    }

    public static void getIterable(String fileName, QxTxtReaderInterface qxTxtReaderInterface) {
        BufferedReader br = null;
        InputStreamReader isr = null;

        try {
            File file = new File(fileName);
            if (file.exists() == Boolean.FALSE || file.isDirectory()) {
                throw new QxEx("读取文件不存在");
            }

            Encoding encoding = getEncoding(file);
            isr = new InputStreamReader(new FileInputStream(file), encoding.getValue());
            br = new BufferedReader(isr);
            qxTxtReaderInterface.read(new fileToStringOfIterable(br));
        } catch (Exception var9) {
            throw new QxEx(QxTextUtil.class, "读取文件的内容时失败", var9);
        } finally {
            QxCloseUtil.close(br);
            QxCloseUtil.close(isr);
        }

    }

    public static void save(String fileName, String content) throws QxEx {
        save(fileName, content, false, Encoding.UTF8);
    }

    public static void save(String fileName, String content, Encoding encoding) throws QxEx {
        save(fileName, content, false, encoding);
    }

    public static void save(String fileName, String content, boolean isAppend, Encoding encoding) throws QxEx {
        BufferedWriter writer = null;

        try {
            File file = new File(fileName);
            QxFolderUtil.createFolder(file.getParent());
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName, isAppend), encoding.getValue()));
            writer.write(content);
            writer.flush();
        } catch (Exception var9) {
            throw new QxEx(QxTextUtil.class, "将String保存到文件", var9);
        } finally {
            QxCloseUtil.close(writer);
        }

    }

    public static void main(String[] args) {
    }

    private static class fileToStringOfIterable implements Iterator<String> {
        private String lineStr = null;
        private BufferedReader br = null;

        public fileToStringOfIterable(BufferedReader br) {
            this.br = br;
        }

        public boolean hasNext() {
            try {
                this.lineStr = this.br.readLine();
                return this.lineStr != null;
            } catch (Exception var2) {
                return false;
            }
        }

        public String next() {
            return this.lineStr;
        }
    }
}
