// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterMonth extends RepeaterUnit
{
    private static final int MONTH_SECONDS = 2592000;
    private Calendar _currentMonthStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        if (this._currentMonthStart == null) {
            this._currentMonthStart = Time.cloneAndAdd(Time.ym(this.getNow()), 2, direction);
        }
        else {
            this._currentMonthStart = Time.cloneAndAdd(this._currentMonthStart, 2, direction);
        }
        return new Span(this._currentMonthStart, 2, 1L);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        return new Span(Time.cloneAndAdd(span.getBeginCalendar(), 2, amount * direction), Time.cloneAndAdd(span.getEndCalendar(), 2, amount * direction));
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Calendar monthStart;
        Calendar monthEnd;
        if (pointer == Pointer.PointerType.FUTURE) {
            monthStart = Time.cloneAndAdd(Time.ymd(this.getNow()), 5, 1L);
            monthEnd = Time.cloneAndAdd(Time.ym(this.getNow()), 2, 1L);
        }
        else if (pointer == Pointer.PointerType.PAST) {
            monthStart = Time.ym(this.getNow());
            monthEnd = Time.ymd(this.getNow());
        }
        else {
            if (pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            monthStart = Time.ym(this.getNow());
            monthEnd = Time.cloneAndAdd(Time.ym(this.getNow()), 2, 1L);
        }
        return new Span(monthStart, monthEnd);
    }
    
    @Override
    public int getWidth() {
        return 2592000;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-month";
    }
}
