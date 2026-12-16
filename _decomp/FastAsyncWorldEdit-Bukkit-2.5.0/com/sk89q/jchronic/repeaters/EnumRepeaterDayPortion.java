// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Range;

public class EnumRepeaterDayPortion extends RepeaterDayPortion<DayPortion>
{
    private static final Range AM_RANGE;
    private static final Range PM_RANGE;
    private static final Range MORNING_RANGE;
    private static final Range AFTERNOON_RANGE;
    private static final Range EVENING_RANGE;
    private static final Range NIGHT_RANGE;
    
    static {
        AM_RANGE = new Range(0L, 43200L);
        PM_RANGE = new Range(43200L, 86399L);
        MORNING_RANGE = new Range(21600L, 43200L);
        AFTERNOON_RANGE = new Range(46800L, 61200L);
        EVENING_RANGE = new Range(61200L, 72000L);
        NIGHT_RANGE = new Range(72000L, 86400L);
    }
    
    public EnumRepeaterDayPortion(final DayPortion type) {
        super(type);
    }
    
    @Override
    protected Range createRange(final DayPortion type) {
        Range range;
        if (type == DayPortion.AM) {
            range = EnumRepeaterDayPortion.AM_RANGE;
        }
        else if (type == DayPortion.PM) {
            range = EnumRepeaterDayPortion.PM_RANGE;
        }
        else if (type == DayPortion.MORNING) {
            range = EnumRepeaterDayPortion.MORNING_RANGE;
        }
        else if (type == DayPortion.AFTERNOON) {
            range = EnumRepeaterDayPortion.AFTERNOON_RANGE;
        }
        else if (type == DayPortion.EVENING) {
            range = EnumRepeaterDayPortion.EVENING_RANGE;
        }
        else {
            if (type != DayPortion.NIGHT) {
                throw new IllegalArgumentException("Unknown day portion type " + type);
            }
            range = EnumRepeaterDayPortion.NIGHT_RANGE;
        }
        return range;
    }
    
    @Override
    protected int _getWidth(final Range range) {
        final int width = (int)range.getWidth();
        return width;
    }
}
