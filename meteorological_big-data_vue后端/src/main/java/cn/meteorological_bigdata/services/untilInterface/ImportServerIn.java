package cn.meteorological_bigdata.services.untilInterface;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface ImportServerIn {
    QxResult importExcel_allFile (Integer page, Integer pageSize, MultipartFile[] fileList, String isExport) throws QxEx;

    QxResult importExcel_filePath (Integer page, Integer pageSize, List<String> filePathList) throws QxEx;
    QxResult dataClassification (List<Map<Object, Object>> fileDataList, String fileName) throws QxEx;
}
