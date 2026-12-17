package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.entity.untilEntity.ExcelReaderInfo;
import cn.meteorological_bigdata.exception.QxEx;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;

import java.io.*;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.nio.channels.FileChannel;
import java.util.Objects;
import java.util.Scanner;

public final class QxCloseUtil {
    public QxCloseUtil() {
    }
    public static void close(Object obj) {
        if (obj != null) {
            try {
                Method method = null;
                String objName = obj.getClass().getSimpleName();
                if (Objects.equals("ExcelReaderInfo", objName)) {
                    close((ExcelReaderInfo)obj);
                } else {
                    if (!objName.equals("ExcelWriter") && !objName.equals("ExcelReader")) {
                        method = QxReflectUtil.getMethod(obj.getClass(), "close");
                    } else {
                        method = QxReflectUtil.getMethod(obj.getClass(), "finish");
                    }

                    method.invoke(obj);
                }
            } catch (Exception var3) {
                throw new QxEx(QxCloseUtil.class, "关闭对象错误:" + obj.getClass().getSimpleName(), var3);
            }
        }
    }

    public static void close(ExcelReaderInfo excelInfo) {
        if (excelInfo != null) {
            close(excelInfo.excelReader);
        }
    }

    public static void close(TarArchiveInputStream tarArchiveInputStream) {
        if (tarArchiveInputStream != null) {
            try {
                tarArchiveInputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + tarArchiveInputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + closeable.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(FileChannel fileChannel) {
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + fileChannel.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + inputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + outputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(FileInputStream fileInputStream) {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + fileInputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + fileOutputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(BufferedOutputStream bufferedOutputStream) {
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + bufferedOutputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(BufferedWriter bufferedWriter) {
        if (bufferedWriter != null) {
            try {
                bufferedWriter.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + bufferedWriter.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(ByteArrayOutputStream byteArrayOutputStream) {
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + byteArrayOutputStream.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(HttpURLConnection conn) {
        if (conn != null) {
            try {
                conn.disconnect();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + conn.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(BufferedReader br) {
        if (br != null) {
            try {
                br.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + br.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(InputStreamReader br) {
        if (br != null) {
            try {
                br.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + br.getClass().getSimpleName(), var2);
            }
        }
    }

    public static void close(Scanner sc) {
        if (sc != null) {
            try {
                sc.close();
            } catch (Exception var2) {
                throw new QxEx(QxCloseUtil.class, "关闭" + sc.getClass().getSimpleName(), var2);
            }
        }
    }
}
