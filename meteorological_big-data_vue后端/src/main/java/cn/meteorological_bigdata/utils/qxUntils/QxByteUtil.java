package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.Encoding;
import cn.meteorological_bigdata.enums.ImageType;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.security.QxListenerVoid2;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.ByteBuffer;
import java.util.Base64;

public final class QxByteUtil {
    public QxByteUtil() {
    }

    public static byte[] concat(byte[] firstArray, byte[] secondArray) {
        if (firstArray == null) {
            return secondArray;
        } else if (secondArray == null) {
            return firstArray;
        } else {
            byte[] bytes = new byte[firstArray.length + secondArray.length];
            System.arraycopy(firstArray, 0, bytes, 0, firstArray.length);
            System.arraycopy(secondArray, 0, bytes, firstArray.length, secondArray.length);
            return bytes;
        }
    }

    public static byte[] getStringToBytes(String inString, Encoding encoding) {
        try {
            if (inString == null) {
                inString = "";
            }

            return inString.getBytes(encoding.getValue());
        } catch (Exception var3) {
            throw new QxEx(QxByteUtil.class, "String转byte[]", var3);
        }
    }

    public static InputStream getStringToInputStream(String inString, Encoding encoding) {
        byte[] bytes = getStringToBytes(inString, encoding);
        return GetBytesToInputStream(bytes);
    }

    public static String getBytesToString(byte[] bytes, Encoding encoding) throws QxEx {
        try {
            if (bytes == null) {
                bytes = new byte[0];
            }

            return new String(bytes, encoding.getValue());
        } catch (Exception var3) {
            throw new QxEx(QxByteUtil.class, "将byte[]转为String", var3);
        }
    }

    public static String getBytesToHexString(byte[] bytes) throws QxEx {
        try {
            if (bytes == null) {
                bytes = new byte[0];
            }

            StringBuffer stringBuffer = new StringBuffer();

            for(int i = 0; i < bytes.length; ++i) {
                String temp = Integer.toHexString(bytes[i] & 255);
                if (temp.length() == 1) {
                    stringBuffer.append("0");
                }

                stringBuffer.append(temp);
            }

            return stringBuffer.toString();
        } catch (Exception var4) {
            throw new QxEx(QxByteUtil.class, "byte[]转16进制字符串", var4);
        }
    }

    public static byte[] getHexStringToBytes(String hexString) throws QxEx {
        try {
            if (hexString == null) {
                hexString = "";
            }

            ByteBuffer bf = ByteBuffer.allocate(hexString.length() / 2);

            for(int i = 0; i < hexString.length(); ++i) {
                String hexStr = hexString.charAt(i) + "";
                ++i;
                hexStr = hexStr + hexString.charAt(i);
                byte b = (byte)Integer.parseInt(hexStr, 16);
                bf.put(b);
            }

            return bf.array();
        } catch (Exception var5) {
            throw new QxEx(QxByteUtil.class, "将16进制字符串转byte[]", var5);
        }
    }

    public static String getInputStreamToString(InputStream inputStream, Encoding encoding, boolean isCloseInputStream) {
        byte[] bytes = getInputStreamToBytes(inputStream, isCloseInputStream);
        return getBytesToString(bytes, encoding);
    }

    public static byte[] getInputStreamToBytes(InputStream inStream) {
        return getInputStreamToBytes(inStream, false);
    }

    public static void saveInputStreamToFile(String fileName, InputStream inputStream, boolean isCloseInputStream) {
        FileOutputStream fileOutputStream = null;

        try {
            if (StringUntil.isEmpty(fileName)) {
                throw new QxEx("fileName不能为空");
            }

            File file = new File(fileName);
            if (file.isDirectory()) {
                throw new QxEx("fileName是一个路径:" + fileName);
            }

            if (file.exists() == Boolean.TRUE) {
                throw new QxEx("文件已存在:" + fileName);
            }

            if (inputStream == null) {
                throw new QxEx("inputStream为空");
            }

            fileOutputStream = new FileOutputStream(file);
            getInputStreamToOutputStream(fileOutputStream, inputStream, isCloseInputStream);
        } catch (Exception var8) {
            throw new QxEx(QxByteUtil.class, "将InputStream保存到文件错误", var8);
        } finally {
            QxCloseUtil.close(fileOutputStream);
        }

    }

    public static byte[] getInputStreamToBytes(InputStream inputStream, boolean isCloseInputStream) {
        return getInputStreamToBytes(inputStream, isCloseInputStream, (QxListenerVoid2)null);
    }

    public static byte[] getInputStreamToBytes(InputStream inputStream, boolean isCloseInputStream, QxListenerVoid2<Long, Long> progressHandler) {
        return getInputStreamToBytes(inputStream, isCloseInputStream, 0L, progressHandler);
    }

    public static byte[] getInputStreamToBytes(InputStream inputStream, boolean isCloseInputStream, long total, QxListenerVoid2<Long, Long> progressHandler) {
        ByteArrayOutputStream output = null;

        byte[] var6;
        try {
            output = new ByteArrayOutputStream();
            getInputStreamToOutputStream(output, inputStream, isCloseInputStream, total, progressHandler);
            var6 = output.toByteArray();
        } catch (Exception var10) {
            throw new QxEx(QxByteUtil.class, "将InputStream转为byte[]", var10);
        } finally {
            QxCloseUtil.close(output);
        }

        return var6;
    }

    public static void getInputStreamToOutputStream(OutputStream output, InputStream inputStream, boolean isCloseInputStream) {
        getInputStreamToOutputStream(output, inputStream, isCloseInputStream, (QxListenerVoid2)null);
    }

    public static void getInputStreamToOutputStream(OutputStream output, InputStream inputStream, boolean isCloseInputStream, QxListenerVoid2<Long, Long> progressHandler) {
        getInputStreamToOutputStream(output, inputStream, isCloseInputStream, 0L, progressHandler);
    }

    public static void getInputStreamToOutputStream(OutputStream output, InputStream inputStream, boolean isCloseInputStream, long total, QxListenerVoid2<Long, Long> progressHandler) {
        try {
            long getTotalLength = 0L;
            if (progressHandler != null && total == 0L) {
                total = (long)inputStream.available();
            }

            byte[] bytes = new byte[1048576];
            int len = inputStream.read(bytes);
            if (len > 0 && progressHandler != null) {
                getTotalLength += (long)len;
                progressHandler.apply(total, getTotalLength);
            }

            while(len > 0) {
                output.write(bytes, 0, len);
                len = inputStream.read(bytes);
                if (progressHandler != null && len > 0) {
                    getTotalLength += (long)len;
                    progressHandler.apply(total, getTotalLength);
                }
            }
        } catch (Exception var13) {
            throw new QxEx(QxByteUtil.class, "将InputStream转为byte[]", var13);
        } finally {
            if (isCloseInputStream == Boolean.TRUE) {
                QxCloseUtil.close(inputStream);
            }

        }

    }

    public static InputStream GetBytesToInputStream(byte[] bytes) throws QxEx {
        try {
            if (bytes == null) {
                bytes = new byte[0];
            }

            return new ByteArrayInputStream(bytes);
        } catch (Exception var2) {
            throw new QxEx(QxByteUtil.class, "将byte[]转InputStream", var2);
        }
    }

    public static byte[] getBufferedImageToBytes(BufferedImage bufferdImage, ImageType imageType) throws QxEx {
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        byte[] var3;
        try {
            ImageIO.write(bufferdImage, imageType.getValue(), out);
            var3 = out.toByteArray();
        } catch (Exception var7) {
            throw new QxEx(QxByteUtil.class, "BufferedImage转bytes", var7);
        } finally {
            QxCloseUtil.close(out);
        }

        return var3;
    }

    public static byte[] getImageToBytes(Image image, ImageType imageType) throws QxEx {
        return getBufferedImageToBytes((BufferedImage)image, imageType);
    }

    public static BufferedImage getBytesToBufferedImage(byte[] bytes) throws QxEx {
        return (BufferedImage) QxImageUtil.getBytesToImage(bytes);
    }

    public static Image getBytesToImage(byte[] bytes) throws QxEx {
        return QxImageUtil.getBytesToImage(bytes);
    }

    public static String getBytesToBase64String(byte[] bytes) {
        if (bytes == null) {
            return null;
        } else {
            try {
                return Base64.getEncoder().encodeToString(bytes);
            } catch (Exception var2) {
                var2.printStackTrace();
                return null;
            }
        }
    }

    public static byte[] getBase64ToBytes(String base64Str) {
        if (StringUntil.isEmpty(base64Str)) {
            return null;
        } else {
            try {
                return Base64.getDecoder().decode(base64Str);
            } catch (Exception var2) {
                var2.printStackTrace();
                return null;
            }
        }
    }



    static {

    }
}
