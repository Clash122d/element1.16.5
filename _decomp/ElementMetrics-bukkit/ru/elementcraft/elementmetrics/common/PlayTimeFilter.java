// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common;

import lombok.Generated;

public enum PlayTimeFilter
{
    ALL(0, Integer.MAX_VALUE), 
    FIRST(3, 15), 
    SECOND(15, 80), 
    THIRD(80, 240), 
    FOURTH(240, Integer.MAX_VALUE), 
    FIFTH(3, 240);
    
    private static final PlayTimeFilter[] values;
    private final int startRange;
    private final int endRange;
    
    private PlayTimeFilter(final int startRange, final int endRange) {
        this.startRange = startRange;
        this.endRange = endRange;
    }
    
    @Generated
    public int getStartRange() {
        return this.startRange;
    }
    
    @Generated
    public int getEndRange() {
        return this.endRange;
    }
    
    @Generated
    public static PlayTimeFilter[] getValues() {
        return PlayTimeFilter.values;
    }
    
    static {
        values = values();
    }
}
