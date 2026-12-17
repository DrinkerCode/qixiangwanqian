package cn.meteorological_bigdata.entity.untilEntity;

import java.io.Serializable;

public class BuildJavaInfo implements Serializable {
    public Class<?> cls;
    public String clsPathName;
    public String createPathName;
    public String createJavaFileName;
    public String baseClassName;
    public String utilClassName;
    public String utilSlhVariableName;

    public BuildJavaInfo() {
    }
}
