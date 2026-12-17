<template>
    <div class="policyContainer">
        <div id="policyNav" @click="$router.go(-1)"><<<<</div>
        <div id="policyPaper">
            <div id="policyTitle">中国气象局推进气象高质量发展领导小组会议强调
            抓住气象高质量发展“牛鼻子” 加快推进气象科技能力现代化和社会服务现代化</div>
            <div id="policyTime">发布时间：2024年04月07日 来源：中国气象报社</div>
            <div id="policyContent">
                4月7日，中国气象局推进气象高质量发展领导小组（以下简称“领导小组”）2024年第一次会议召开。局党组书记、局长陈振林强调，要坚持目标导向，抓住气象高质量发展“牛鼻子”，统筹推进高质量发展和深化改革工作，更加注重实际效果和实物工作量，加快推进气象科技能力现代化和社会服务现代化。局党组成员、副局长毕宝贵、张祖强，副局长曹晓钟，总工程师宋善允出席。

　<br>　会议审议通过《2024年推进气象高质量发展工作要点》并提出两方面要求，一要围绕重点工作强化落实，充分发挥试点引领和示范带动作用，把先行探索系统化、成功做法经验化、有效措施制度化；深入基层、充分调研，抓实抓好基层气象高质量发展工作，编制印发加快推进基层气象高质量发展指导文件；将高质量发展和深化改革统筹起来，因地制宜谋划改革举措，加快推动气象科技人才和教育培训、新型气象业务技术体制改革、气象服务供给侧改革和气象管理等重点领域攻坚突破；强化目标考核，强调分区分类，更加注重实际效果和实物工作量。二要强化主动互动联动，共同加强调查研究和成果运用，推动形成更有活力的发展氛围；协同加快推进“十四五”气象各项规划落地，高质量完成“十五五”规划预研、工程体系设计和项目储备，加快推进关键技术研发；做好气象服务能力提升工作，结合汛期形势、突发事件，强化递进式精细化气象服务，以汛期气象服务成效检验高质量发展成果。

　<br>　会议审议通过《中国气象局推进气象高质量发展领导小组工作规则》《中国气象局推进气象高质量发展领导小组办公室工作细则》并指出，要严格按照规则、细则要求，抓好制度落实，确保各项工作有据可依、有序开展；要进一步强化责任担当，主动担当、相互协作、形成合力；要不断优化和完善运行机制，全面加强推进气象高质量发展工作的制度保障。

　<br>　根据部署，今年，中国气象局将围绕持续推进《气象高质量发展纲要（2022—2035年）》落实和“十四五”规划实施、加强观测领域工程建设、加强人工智能融合应用、加强数据基础能力建设、融入经济社会发展、强化核心技术攻关和人才队伍建设、深化气象重点领域改革等七方面26项具体任务，统筹推进气象高质量发展。

　<br>　领导小组各成员单位主要负责人及高质量发展办负责人与会。
            </div>
        </div>
    </div>
</template>
<script setup lang="ts">
// import pdf from 'vue-pdf'
import { useRoute } from 'vue-router';
const route = useRoute();
</script>
<style scoped>
.policyContainer {
    width: 100%;
    height: 100%;
    position: absolute;
    background-color: rgb(211, 232, 240)
}
#policyPaper{
    width: 70%;
    height: 100%;
    position: absolute;
    left: 15%;
    background-color: rgb(241, 242, 243);
    box-shadow: 0 0 10px rgba(0,0,0,0.5);
}
#policyTitle{
    width: 100%;
    height: 13%;
    position: relative;
    top:2%;
    padding-left: 10%;
    /* padding-bottom: 2%; */
    padding-right: 10%;
    text-align: center;
    font-size: 35px;
    border-bottom: 1px solid rgb(55, 57, 58);
    /* background-color: red; */
}
#policyTime{
    width: 100%;
    font-size: 15px;
    padding-left: 10%;
}
#policyContent{
    padding-top: 3%;
    padding-left: 10%;
    padding-right: 10%;
    font-size: 20px;
    line-height: 200%;
    text-indent: 2em;
}
#policyNav{
    font-size: 35px;
    position: absolute;
    left: 4%;
}
#policyNav:hover{
    color: white
}
</style>