package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/Qx/Import")
@Api(tags = "实现导入数据相关接口")
public class Import_Data_Controller {

    @ApiOperation(value = "上传文件导入数据")
    @RequestMapping(value = "/upImportData_allFile", method = RequestMethod.POST, name = "上传文件导入数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "fileList", value = "文件列表", required = true, dataType = "MultipartFile[]"),
            @ApiImplicitParam(name = "isExport", value = "是否载入数据库[0][1]", required = false, dataType = "String")
    })
    public QxResult upImportData_allFile(Integer page, Integer pageSize, @RequestParam("fileList") MultipartFile[] fileList, @RequestParam("isExport")String isExport) throws QxEx {
        return WebService.importService.importExcel_allFile(page, pageSize, fileList, isExport);
    }


    @ApiOperation(value = "上传文件导入数据")
    @RequestMapping(value = "/upImportData_filePath", method = RequestMethod.POST, name = "上传文件导入数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "filePath", value = "文件路径", required = true, dataType = "List<String>")
    })
    public QxResult upImportData_filePath(Integer page, Integer pageSize, List<String> filePath) throws QxEx {
        return WebService.importService.importExcel_filePath(page, pageSize, filePath);
    }

//    @ApiOperation(value = "载入数据库")
//    @RequestMapping(value = "/importData", method = RequestMethod.POST, name = "载入数据库")
//    public QxResult importData(List<Object> fileDataList) throws QxEx {
//        return WebService.importService.dataClassification(fileDataList);
//    }
}
