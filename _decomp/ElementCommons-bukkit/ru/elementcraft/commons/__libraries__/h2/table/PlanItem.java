// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.index.Index;

public class PlanItem
{
    double cost;
    private int[] masks;
    private Index index;
    private PlanItem joinPlan;
    private PlanItem nestedJoinPlan;
    
    void setMasks(final int[] masks) {
        this.masks = masks;
    }
    
    int[] getMasks() {
        return this.masks;
    }
    
    void setIndex(final Index index) {
        this.index = index;
    }
    
    public Index getIndex() {
        return this.index;
    }
    
    PlanItem getJoinPlan() {
        return this.joinPlan;
    }
    
    PlanItem getNestedJoinPlan() {
        return this.nestedJoinPlan;
    }
    
    void setJoinPlan(final PlanItem joinPlan) {
        this.joinPlan = joinPlan;
    }
    
    void setNestedJoinPlan(final PlanItem nestedJoinPlan) {
        this.nestedJoinPlan = nestedJoinPlan;
    }
}
