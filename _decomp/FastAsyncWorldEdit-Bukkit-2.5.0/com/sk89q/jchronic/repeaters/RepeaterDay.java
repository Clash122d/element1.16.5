// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterDay extends RepeaterUnit
{
    public static final int DAY_SECONDS = 86400;
    private Calendar _currentDayStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentDayStart == null) {
            this._currentDayStart = Time.ymd(this.getNow());
        }
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        this._currentDayStart.add(5, direction);
        return new Span(this._currentDayStart, 5, 1L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Calendar dayBegin;
        Calendar dayEnd;
        if (pointer == Pointer.PointerType.FUTURE) {
            dayBegin = Time.cloneAndAdd(Time.ymdh(this.getNow()), 10, 1L);
            dayEnd = Time.cloneAndAdd(Time.ymd(this.getNow()), 5, 1L);
        }
        else if (pointer == Pointer.PointerType.PAST) {
            dayBegin = Time.ymd(this.getNow());
            dayEnd = Time.ymdh(this.getNow());
        }
        else {
            if (pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            dayBegin = Time.ymd(this.getNow());
            dayEnd = Time.cloneAndAdd(Time.ymdh(this.getNow()), 13, 86400L);
        }
        return new Span(dayBegin, dayEnd);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        return span.add(direction * amount * 86400);
    }
    
    @Override
    public int getWidth() {
        return 86400;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-day";
    }
}
