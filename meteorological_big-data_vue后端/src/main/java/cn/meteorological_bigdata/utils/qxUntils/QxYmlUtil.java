package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import com.bestvike.linq.Linq;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class QxYmlUtil implements Cloneable, AutoCloseable{
    private Map<String, Map<String, Object>> properties = new HashMap();
    private String ymlFile;

    public QxYmlUtil(String ymlFile) throws QxEx {
        InputStream inputStream = null;

        try {
            File file = new File(ymlFile);
            if (file.exists() == Boolean.FALSE) {
                throw new FileNotFoundException("未能找到文件:" + file.getPath());
            }

            if (file.isFile() == Boolean.FALSE) {
                throw new FileNotFoundException("传入参数ymlFile,不是一个文件:" + ymlFile);
            }

            Yaml yaml = new Yaml();
            inputStream = new FileInputStream(new File(ymlFile));
            this.properties = (Map)yaml.loadAs(inputStream, HashMap.class);
            this.ymlFile = ymlFile;
        } catch (Exception var8) {
            throw new QxEx(this.getClass(), "读取Yml文件", var8);
        } finally {
            QxCloseUtil.close(inputStream);
        }

    }

    public Object getKeyValue(String key) {
        try {
            if (StringUntil.isEmpty(key)) {
                throw new QxEx("key不能为空");
            } else if (this.properties == null) {
                throw new QxEx("已经释放了yml配置");
            } else if (key.contains(".") == Boolean.FALSE) {
                return this.properties.get(key);
            } else {
                String[] keys = key.split("\\.");
                Map finalValue = null;

                for(int i = 0; i < keys.length - 1; ++i) {
                    if (i == 0) {
                        finalValue = (Map)this.properties.get(keys[i]);
                    } else {
                        if (finalValue == null) {
                            break;
                        }

                        finalValue = (Map)finalValue.get(keys[i]);
                    }
                }

                return finalValue == null ? null : finalValue.get(keys[keys.length - 1]);
            }
        } catch (Exception var5) {
            throw new QxEx(this.getClass(), "获取Yml的KEY值", var5);
        }
    }

    public Map<String, Object> getMap(String key) {
        if (StringUntil.isEmpty(key)) {
            throw new QxEx("key不能为空");
        } else if (this.properties == null) {
            throw new QxEx("已经释放了yml配置");
        } else if (key.contains(".") == Boolean.FALSE) {
            return (Map)this.properties.get(key);
        } else {
            String[] keys = key.split("\\.");
            Map<String, Object> result = (Map)this.properties.get(keys[0]);

            Object value;
            for(Iterator var4 = Linq.of(keys).skip(1).iterator(); var4.hasNext(); result = (Map)value) {
                String item = (String)var4.next();
                if (result == null) {
                    return result;
                }

                value = result.get(item);
                if (!(value instanceof Map)) {
                    return null;
                }
            }

            return result;
        }
    }

    public String getString(String key) {
        return StringUntil.toString(this.getKeyValue(key));
    }

    public boolean getBoolean(String key) {
        Object obj = this.getKeyValue(key);
        return obj == null ? false : QxBoolenUtil.toboolean(obj, false);
    }

    public int getInt(String key) {
        Object obj = this.getKeyValue(key);
        return obj == null ? 0 : QxIntUtil.toInt(obj, 0);
    }

    public long getLong(String key) {
        Object obj = this.getKeyValue(key);
        return obj == null ? 0L : QxLongUtil.tolong(obj, 0L);
    }

    public void clear() {
        try {
            this.properties.clear();
            this.properties = null;
        } catch (Exception var2) {
        }

    }

    public void close() {
        this.clear();
        if (StringUntil.isNotEmpty(this.ymlFile)) {
            this.ymlFile = null;
        }

    }
}
