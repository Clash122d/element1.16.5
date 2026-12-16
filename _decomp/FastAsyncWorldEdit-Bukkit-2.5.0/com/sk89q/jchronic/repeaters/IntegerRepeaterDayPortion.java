// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Range;

public class IntegerRepeaterDayPortion extends RepeaterDayPortion<Integer>
{
    public IntegerRepeaterDayPortion(final Integer type) {
        super(type);
    }
    
    @Override
    protected Range createRange(final Integer type) {
        final Range range = new Range(type * 60 * 60, (type + 12) * 60 * 60);
        return range;
    }
    
    @Override
    protected int _getWidth(final Range range) {
        final int width = 43200;
        return width;
    }
}
