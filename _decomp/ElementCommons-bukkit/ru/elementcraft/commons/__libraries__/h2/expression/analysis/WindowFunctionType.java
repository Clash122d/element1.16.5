// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

public enum WindowFunctionType
{
    ROW_NUMBER, 
    RANK, 
    DENSE_RANK, 
    PERCENT_RANK, 
    CUME_DIST, 
    NTILE, 
    LEAD, 
    LAG, 
    FIRST_VALUE, 
    LAST_VALUE, 
    NTH_VALUE, 
    RATIO_TO_REPORT;
    
    public static WindowFunctionType get(final String s) {
        switch (s) {
            case "ROW_NUMBER": {
                return WindowFunctionType.ROW_NUMBER;
            }
            case "RANK": {
                return WindowFunctionType.RANK;
            }
            case "DENSE_RANK": {
                return WindowFunctionType.DENSE_RANK;
            }
            case "PERCENT_RANK": {
                return WindowFunctionType.PERCENT_RANK;
            }
            case "CUME_DIST": {
                return WindowFunctionType.CUME_DIST;
            }
            case "NTILE": {
                return WindowFunctionType.NTILE;
            }
            case "LEAD": {
                return WindowFunctionType.LEAD;
            }
            case "LAG": {
                return WindowFunctionType.LAG;
            }
            case "FIRST_VALUE": {
                return WindowFunctionType.FIRST_VALUE;
            }
            case "LAST_VALUE": {
                return WindowFunctionType.LAST_VALUE;
            }
            case "NTH_VALUE": {
                return WindowFunctionType.NTH_VALUE;
            }
            case "RATIO_TO_REPORT": {
                return WindowFunctionType.RATIO_TO_REPORT;
            }
            default: {
                return null;
            }
        }
    }
    
    public String getSQL() {
        return this.name();
    }
    
    public boolean requiresWindowOrdering() {
        switch (this) {
            case RANK:
            case DENSE_RANK:
            case NTILE:
            case LEAD:
            case LAG: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}
