package com.astock.module.emotion.domain.model;

import java.util.Arrays;
import java.util.List;

public enum EmotionStageType {
    ICE_POINT("ICE_POINT", "冰点",
            15, 10, 90, 10, 90, 5, 75, 20),
    REPAIR("REPAIR", "修复",
            35, 35, 65, 25, 55, 15, 45, 35),
    TRIAL("TRIAL", "试错",
            48, 45, 52, 38, 42, 25, 35, 45),
    STARTUP("STARTUP", "启动",
            58, 58, 40, 55, 30, 38, 25, 55),
    FERMENTATION("FERMENTATION", "发酵",
            68, 68, 28, 68, 20, 55, 20, 65),
    MAIN_RISE("MAIN_RISE", "主升",
            78, 78, 18, 80, 12, 70, 15, 75),
    CLIMAX("CLIMAX", "高潮",
            90, 90, 10, 95, 8, 85, 35, 95),
    DIVERGENCE("DIVERGENCE", "分歧",
            60, 55, 45, 55, 38, 60, 65, 70),
    RETREAT("RETREAT", "退潮",
            25, 15, 85, 15, 80, 20, 85, 35),
    CHAOS("CHAOS", "混沌",
            45, 35, 55, 30, 45, 30, 55, 45);

    private final String code;
    private final String name;
    private final double marketBreadthCenter;
    private final double profitEffectCenter;
    private final double lossEffectCenter;
    private final double limitUpEcoCenter;
    private final double limitDownPressureCenter;
    private final double ladderHeightCenter;
    private final double breakBoardPressureCenter;
    private final double turnoverHeatCenter;

    EmotionStageType(String code,
                     String name,
                     double marketBreadthCenter,
                     double profitEffectCenter,
                     double lossEffectCenter,
                     double limitUpEcoCenter,
                     double limitDownPressureCenter,
                     double ladderHeightCenter,
                     double breakBoardPressureCenter,
                     double turnoverHeatCenter) {
        this.code = code;
        this.name = name;
        this.marketBreadthCenter = marketBreadthCenter;
        this.profitEffectCenter = profitEffectCenter;
        this.lossEffectCenter = lossEffectCenter;
        this.limitUpEcoCenter = limitUpEcoCenter;
        this.limitDownPressureCenter = limitDownPressureCenter;
        this.ladderHeightCenter = ladderHeightCenter;
        this.breakBoardPressureCenter = breakBoardPressureCenter;
        this.turnoverHeatCenter = turnoverHeatCenter;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public double getMarketBreadthCenter() { return marketBreadthCenter; }
    public double getProfitEffectCenter() { return profitEffectCenter; }
    public double getLossEffectCenter() { return lossEffectCenter; }
    public double getLimitUpEcoCenter() { return limitUpEcoCenter; }
    public double getLimitDownPressureCenter() { return limitDownPressureCenter; }
    public double getLadderHeightCenter() { return ladderHeightCenter; }
    public double getBreakBoardPressureCenter() { return breakBoardPressureCenter; }
    public double getTurnoverHeatCenter() { return turnoverHeatCenter; }

    public static List<EmotionStageType> orderedStages() {
        return Arrays.asList(values());
    }
}
