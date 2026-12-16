// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule;
import org.apache.poi.ss.usermodel.ConditionFilterData;

public class XSSFConditionFilterData implements ConditionFilterData
{
    private final CTCfRule _cfRule;
    
    XSSFConditionFilterData(final CTCfRule cfRule) {
        this._cfRule = cfRule;
    }
    
    @Override
    public boolean getAboveAverage() {
        return this._cfRule.getAboveAverage();
    }
    
    @Override
    public boolean getBottom() {
        return this._cfRule.getBottom();
    }
    
    @Override
    public boolean getEqualAverage() {
        return this._cfRule.getEqualAverage();
    }
    
    @Override
    public boolean getPercent() {
        return this._cfRule.getPercent();
    }
    
    @Override
    public long getRank() {
        return this._cfRule.getRank();
    }
    
    @Override
    public int getStdDev() {
        return this._cfRule.getStdDev();
    }
}
