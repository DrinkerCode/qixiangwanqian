package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.ImageType;
import cn.meteorological_bigdata.exception.QxEx;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class QxImageUtil {
    private static final Random RANDOM = new Random();

    public QxImageUtil() {
    }

    public static Color getRondomColor(int fc, int bc) {
        if (fc > 255) {
            fc = 255;
        }

        if (bc > 255) {
            bc = 255;
        }

        int r = fc + RANDOM.nextInt(bc - fc);
        int g = fc + RANDOM.nextInt(bc - fc);
        int b = fc + RANDOM.nextInt(bc - fc);
        return new Color(r, g, b);
    }

    public static String getRandDarkColorCode() {
        List<String> colorList = Arrays.asList("#bb0000", "#bb4f00", "#bbb700", "#4fbb00", "#003394", "#5c0094", "#ff9800", "#e91e63", "#801b3d", "#1b8065", "#32b100", "#f50053", "#0084ec", "#af9d00", "#001798", "#6e7100", "#058c7f", "#327390", "#6f273f", "#009394");
        Random random = new Random();
        int ra = random.nextInt(20);
        return (String)colorList.get(ra);
    }

    public static String getRandColorCode() {
        Random random = new Random();
        String r = Integer.toHexString(random.nextInt(256)).toUpperCase();
        String g = Integer.toHexString(random.nextInt(256)).toUpperCase();
        String b = Integer.toHexString(random.nextInt(256)).toUpperCase();
        r = r.length() == 1 ? "0" + r : r;
        g = g.length() == 1 ? "0" + g : g;
        b = b.length() == 1 ? "0" + b : b;
        return "#" + r + g + b;
    }

    public static Image getBytesToImage(byte[] bytes) {
        try {
            if (bytes != null && bytes.length > 0) {
                Image image = Toolkit.getDefaultToolkit().createImage(bytes);
                MediaTracker mt = new MediaTracker(new Label());
                mt.addImage(image, 0);
                mt.waitForAll();
                return image;
            } else {
                throw new QxEx("bytes不能为空");
            }
        } catch (Exception var3) {
            throw new QxEx(QxImageUtil.class, "byte[]转图片对象", var3);
        }
    }

    public static byte[] getImageToBytes(Image image, ImageType imageType) throws QxEx {
        return QxByteUtil.getImageToBytes((BufferedImage)image, imageType);
    }

    public static void saveToFile(BufferedImage image, String saveFileName) {
        saveToFile(image, saveFileName, false);
    }

    public static void saveToFile(BufferedImage image, String saveFileName, boolean isOverwrite) {
        try {
            if (StringUntil.isEmpty(saveFileName)) {
                throw new QxEx("fileName不能为空");
            } else {
                File file = new File(saveFileName);
                if (file.isDirectory() == Boolean.TRUE) {
                    throw new QxEx("saveFileName是一个路径:" + saveFileName);
                } else if (isOverwrite == Boolean.FALSE && file.exists() == Boolean.TRUE) {
                    throw new QxEx("文件已存在");
                } else {
                    ImageIO.write(image, QxFileUtil.getFileNameExtension(saveFileName).substring(1), file);
                }
            }
        } catch (Exception var4) {
            throw new QxEx(QxImageUtil.class, "保存BufferedImage到文件", var4);
        }
    }

    public static byte[] getImageFileToBytes(String imageFileName) {
        return QxFileUtil.getFileToBytes(imageFileName);
    }

    public static byte[] getRondomImageBytes(StringBuilder rCode) {
        return getRondomImageBytes(4, 24, 120, 33, rCode);
    }

    public static byte[] getRondomImageBytes(int len, int fontSize, int width, int height, StringBuilder rCode) {
        try {
            String strs = StringUntil.getRandom(len);
            rCode.append(strs);
            Font font = new Font("宋体", 2, fontSize);
            BufferedImage image = new BufferedImage(width, height, 1);
            Graphics2D g = (Graphics2D)image.getGraphics();
            g.setFont(font);
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);

            int h;
            for(h = 0; h < 15; ++h) {
                Color color = getRondomColor(150, 250);
                g.setColor(color);
                g.drawOval(RANDOM.nextInt(width), RANDOM.nextInt(height), 5 + RANDOM.nextInt(10), 5 + RANDOM.nextInt(10));
            }

            h = height - (height - font.getSize() >> 1);
            int w = width / len;
            int size = w - font.getSize() + 1;

            for(int i = 0; i < len; ++i) {
                AlphaComposite ac3 = AlphaComposite.getInstance(3, 0.7F);
                g.setComposite(ac3);
                Color color = new Color(20 + RANDOM.nextInt(110), 20 + RANDOM.nextInt(110), 20 + RANDOM.nextInt(110));
                g.setColor(color);
                g.drawString(strs.toCharArray()[i] + "", width - (len - i) * w + size, h - 4);
            }

            byte[] bytes = QxByteUtil.getBufferedImageToBytes(image, ImageType.JPG);
            g.dispose();
            return bytes;
        } catch (Exception var15) {
            return null;
        }
    }


    public static void main(String[] args) {

    }
}
