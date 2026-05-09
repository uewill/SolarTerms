package com.solarterms.app.data

import androidx.compose.ui.graphics.Color

data class SolarTerm(
    val id: Int,
    val name: String,
    val startMonth: Int,
    val startDay: Int,
    val endMonth: Int,
    val endDay: Int,
    val season: Season,
    val description: String,
    val traditional: String,
    val customs: String,
    val primaryColor: Color,
    val secondaryColor: Color
)

enum class Season(val displayName: String) {
    SPRING("春"),
    SUMMER("夏"),
    AUTUMN("秋"),
    WINTER("冬")
}

object SolarTermsData {
    private val springColor1 = Color(0xFFB5C4B1)
    private val springColor2 = Color(0xFFE8D5C4)
    private val summerColor1 = Color(0xFF87CEEB)
    private val summerColor2 = Color(0xFF98D8C8)
    private val autumnColor1 = Color(0xFFDEB887)
    private val autumnColor2 = Color(0xFFCD853F)
    private val winterColor1 = Color(0xFFB0C4DE)
    private val winterColor2 = Color(0xFFE0E0E0)

    val solarTerms = listOf(
        SolarTerm(1, "立春", 2, 3, 2, 18, Season.SPRING, "春季开始，万物复苏", "咬春、打春牛", "迎春、踏青", springColor1, springColor2),
        SolarTerm(2, "雨水", 2, 19, 3, 5, Season.SPRING, "降雨开始，雨量渐增", "回娘屋、撞拜寄", "送雨水、接寿", springColor2, springColor1),
        SolarTerm(3, "惊蛰", 3, 6, 3, 20, Season.SPRING, "春雷始鸣，惊醒蛰虫", "祭白虎、炒虫", "打小人、驱霉运", springColor1, springColor2),
        SolarTerm(4, "春分", 3, 21, 4, 4, Season.SPRING, "昼夜平分，阴阳相半", "竖蛋、吃春菜", "祭祖、踏青", springColor2, springColor1),
        SolarTerm(5, "清明", 4, 5, 4, 19, Season.SPRING, "气清景明，春暖花开", "扫墓、踏青", "插柳、荡秋千", springColor1, springColor2),
        SolarTerm(6, "谷雨", 4, 20, 5, 5, Season.SPRING, "雨生百谷，播种时节", "摘谷雨茶", "祭海、吃香椿", springColor2, springColor1),
        SolarTerm(7, "立夏", 5, 6, 5, 20, Season.SUMMER, "夏季开始，万物繁茂", "立夏饭、斗蛋", "称人、尝新", summerColor1, summerColor2),
        SolarTerm(8, "小满", 5, 21, 6, 5, Season.SUMMER, "小麦灌浆，雨水渐丰", "祭车神", "抢水、动三车", summerColor2, summerColor1),
        SolarTerm(9, "芒种", 6, 6, 6, 21, Season.SUMMER, "有芒作物成熟，抢收抢种", "送花神", "煮梅、安苗", summerColor1, summerColor2),
        SolarTerm(10, "夏至", 6, 22, 7, 6, Season.SUMMER, "阳气至极，白昼最长", "吃面条、馄饨", "祭祖、消夏", summerColor2, summerColor1),
        SolarTerm(11, "小暑", 7, 7, 7, 22, Season.SUMMER, "暑气渐盛，伏天将至", "吃饺子", "晒伏、晒衣裳", summerColor1, summerColor2),
        SolarTerm(12, "大暑", 7, 23, 8, 7, Season.SUMMER, "一年最热，防暑降温", "喝伏茶、烧伏香", "送大暑船、赏荷花", summerColor2, summerColor1),
        SolarTerm(13, "立秋", 8, 8, 8, 22, Season.AUTUMN, "秋季开始，暑去凉来", "啃秋、贴秋膘", "晒秋、摸秋", autumnColor1, autumnColor2),
        SolarTerm(14, "处暑", 8, 23, 9, 7, Season.AUTUMN, "暑气消退，秋意渐浓", "出游迎秋", "放河灯、开渔节", autumnColor2, autumnColor1),
        SolarTerm(15, "白露", 9, 8, 9, 22, Season.AUTUMN, "露凝而白，秋意渐深", "收清露、饮白露茶", "祭禹王、吃龙眼", autumnColor1, autumnColor2),
        SolarTerm(16, "秋分", 9, 23, 10, 8, Season.AUTUMN, "昼夜平分，金风送爽", "竖蛋、吃秋菜", "祭月、拜土地", autumnColor2, autumnColor1),
        SolarTerm(17, "寒露", 10, 9, 10, 23, Season.AUTUMN, "露气寒冷，秋深露重", "赏菊、饮菊花酒", "登高、吃芝麻", autumnColor1, autumnColor2),
        SolarTerm(18, "霜降", 10, 24, 11, 7, Season.AUTUMN, "天气渐冷，开始降霜", "吃柿子、赏秋菊", "送芋鬼、扫墓", autumnColor2, autumnColor1),
        SolarTerm(19, "立冬", 11, 8, 11, 22, Season.WINTER, "冬季开始，万物收藏", "吃饺子、喝羊肉汤", "补冬、祭祖", winterColor1, winterColor2),
        SolarTerm(20, "小雪", 11, 23, 12, 7, Season.WINTER, "初雪飘落，天气转寒", "腌菜、晒鱼干", "吃糍粑、酿小雪酒", winterColor2, winterColor1),
        SolarTerm(21, "大雪", 12, 7, 12, 21, Season.WINTER, "大雪封山，冰天雪地", "腌肉、封河", "观封河、进补", winterColor1, winterColor2),
        SolarTerm(22, "冬至", 12, 22, 1, 5, Season.WINTER, "阳气始生，昼短夜长", "吃饺子、汤圆", "祭祖、数九", winterColor2, winterColor1),
        SolarTerm(23, "小寒", 1, 6, 1, 19, Season.WINTER, "寒气渐盛，进三九", "吃菜饭、黄芽菜", "探梅、腊祭", winterColor1, winterColor2),
        SolarTerm(24, "大寒", 1, 20, 2, 3, Season.WINTER, "一年最冷，冰天雪地", "除旧布新、尾牙祭", "喝腊八粥、赶年集", winterColor2, winterColor1)
    )

    fun getCurrentSolarTerm(): SolarTerm {
        val calendar = java.util.Calendar.getInstance()
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)

        for (term in solarTerms) {
            if (month == term.startMonth && day in term.startDay..term.endDay) {
                return term
            }
            if (month == term.endMonth && day <= term.endDay) {
                if (month > term.startMonth || (month == 1 && term.startMonth == 12)) {
                    return term
                }
            }
        }
        return solarTerms[0]
    }

    fun getSolarTermById(id: Int): SolarTerm? = solarTerms.find { it.id == id }

    fun getDaysUntilNextSolarTerm(): Int {
        val calendar = java.util.Calendar.getInstance()
        val currentMonth = calendar.get(java.util.Calendar.MONTH) + 1
        val currentDay = calendar.get(java.util.Calendar.DAY_OF_MONTH)

        for (term in solarTerms) {
            val termCalendar = java.util.Calendar.getInstance()
            termCalendar.set(java.util.Calendar.MONTH, term.startMonth - 1)
            termCalendar.set(java.util.Calendar.DAY_OF_MONTH, term.startDay)

            if (termCalendar.after(calendar)) {
                val diff = termCalendar.timeInMillis - calendar.timeInMillis
                return (diff / (1000 * 60 * 60 * 24)).toInt()
            }
        }
        return 365
    }
}
