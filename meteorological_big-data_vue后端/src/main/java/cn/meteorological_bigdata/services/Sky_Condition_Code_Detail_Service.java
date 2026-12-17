package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Sky_Condition_Code_Detail;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

@Service
public class Sky_Condition_Code_Detail_Service {

    /**
     * @program:Sky_Condition_Code_Detail_Service
     * @description:天空条件总覆盖范围代码注释预览
     * @author:郑迁炜
     * @create:2024/2/26 16:14
     */
    public QxResult getSky_Condition_Code_DetailList(Integer page, Integer pageSize,
                                                     String sky_condition_code, String sky_condition_code_detail) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Sky_Condition_Code_Detail>(page, pageSize);
        var query = new QueryWrapper<Sky_Condition_Code_Detail>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(sky_condition_code)) {
            query.eq(Sky_Condition_Code_Detail::getSky_condition_code, sky_condition_code);
        }
        if (!StringUntil.isNullOrEmpty(sky_condition_code_detail)) {
            query.like(Sky_Condition_Code_Detail::getSky_condition_code_detail, sky_condition_code_detail);
        }

        if (!StringUntil.isNullOrEmpty(sky_condition_code)) {
            query.orderByDesc(Sky_Condition_Code_Detail::getSky_condition_code);
        }
        DbService.skyConditionCodeDetailService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Sky_Condition_Code_Detail_Service
     * @description:新增天空条件总覆盖范围代码注释信息
     * @author:郑迁炜
     * @create:2024/2/26 16:26
     */
    public QxResult saveSky_Condition_Code_Detail(Sky_Condition_Code_Detail skyConditionCodeDetail) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCodeDetail.getSky_condition_code())) {
            return QxResult.bad("天空条件总覆盖范围代码不能为空");
        }
        if (StringUntil.isNullOrEmpty(skyConditionCodeDetail.getSky_condition_code_detail())) {
            return QxResult.bad("天空条件总覆盖范围代码注释内容不能为空");
        }

        DbService.skyConditionCodeDetailService.save(skyConditionCodeDetail);
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Detail_Service
     * @description:修改天空条件总覆盖范围代码注释信息
     * @author:郑迁炜
     * @create:2024/2/26 16:26
     */
    public QxResult updateSky_Condition_Code_Detail(Sky_Condition_Code_Detail skyConditionCodeDetail) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCodeDetail.getSky_condition_code())) {
            return QxResult.bad("请选择想要更新对象");
        }
        DbService.skyConditionCodeDetailService.updateById(skyConditionCodeDetail);
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Detail_Service
     * @description:删除天空条件总覆盖范围代码注释信息
     * @author:郑迁炜
     * @create:2024/2/26 16:27
     */
    public QxResult deleteSky_Condition_Code_Detail(String[] skyConditionCodes) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCodes)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var skyConditionCode : skyConditionCodes) {
            DbService.skyConditionCodeDetailService.removeById(skyConditionCode);
        }
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Detail_Service
     * @description:根据天空条件总覆盖范围代码注释id获取天空条件总覆盖范围代码注释信息
     * @author:郑迁炜
     * @create:2024/2/26 16:29
     */
    public QxResult getSky_Condition_Code_DetailBySkyConditionCodeDetailId(String skyConditionCode) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCode)) {
            throw new QxEx("请选择想要查询对象");
        }
        var skyConditionCodeDetail = DbService.skyConditionCodeDetailService.getById(skyConditionCode);
        if (StringUntil.isNullOrEmpty(skyConditionCodeDetail)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(skyConditionCodeDetail);
    }

}
