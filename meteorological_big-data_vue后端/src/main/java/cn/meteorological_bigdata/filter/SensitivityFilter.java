package cn.meteorological_bigdata.filter;

import java.util.ArrayList;
import java.util.List;

public class SensitivityFilter {
    private static List<String> sensitiveWords = new ArrayList<>();
    static {
        sensitiveWords.add("国家级");
        sensitiveWords.add("世界级");
        sensitiveWords.add("最高级");
        sensitiveWords.add("第一");
        sensitiveWords.add("唯一");
        sensitiveWords.add("首个");
        sensitiveWords.add("首选");
        sensitiveWords.add("顶级");
        sensitiveWords.add("国家级产品");
        sensitiveWords.add("填补国内空白");
        sensitiveWords.add("独家");
        sensitiveWords.add("首家");
        sensitiveWords.add("最新");
        sensitiveWords.add("最先进");
        sensitiveWords.add("第一品牌");
        sensitiveWords.add("金牌");
        sensitiveWords.add("名牌");
        sensitiveWords.add("优秀");
        sensitiveWords.add("顶级");
        sensitiveWords.add("独家");
        sensitiveWords.add("全网销量第一");
        sensitiveWords.add("国家领导人");
        sensitiveWords.add("机关推荐");
        sensitiveWords.add("领导人推荐");
        sensitiveWords.add("机关专供");
        sensitiveWords.add("特供");
        sensitiveWords.add("质量免检");
        sensitiveWords.add("无需国家质量检测");
        sensitiveWords.add("免抽检");
        sensitiveWords.add("人民币");
        sensitiveWords.add("老字号");
        sensitiveWords.add("中国驰名商标");
        sensitiveWords.add("特供");
        sensitiveWords.add("专供");
        sensitiveWords.add("特供");
        sensitiveWords.add("恭喜获奖");
        sensitiveWords.add("万人疯抢");


    }
    public static boolean containsSensitiveWords(String content) {
        for (String word : sensitiveWords) {
            if (content.contains(word)) {
                return true;
            }
        }
        return false;
    }
}
