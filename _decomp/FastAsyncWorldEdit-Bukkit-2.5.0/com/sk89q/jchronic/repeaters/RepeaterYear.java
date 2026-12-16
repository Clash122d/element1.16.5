// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterYear extends RepeaterUnit
{
    private Calendar _currentYearStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentYearStart == null) {
            if (pointer == Pointer.PointerType.FUTURE) {
                this._currentYearStart = Time.cloneAndAdd(Time.y(this.getNow()), 1, 1L);
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
                }
                this._currentYearStart = Time.cloneAndAdd(Time.y(this.getNow()), 1, -1L);
            }
        }
        else {
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentYearStart.add(1, direction);
        }
        return new Span(this._currentYearStart, 1, 1L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Calendar yearStart;
        Calendar yearEnd;
        if (pointer == Pointer.PointerType.FUTURE) {
            yearStart = Time.cloneAndAdd(Time.ymd(this.getNow()), 5, 1L);
            yearEnd = Time.cloneAndAdd(Time.yJan1(this.getNow()), 1, 1L);
        }
        else if (pointer == Pointer.PointerType.PAST) {
            yearStart = Time.yJan1(this.getNow());
            yearEnd = Time.ymd(this.getNow());
        }
        else {
            if (pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            yearStart = Time.yJan1(this.getNow());
            yearEnd = Time.cloneAndAdd(Time.yJan1(this.getNow()), 1, 1L);
        }
        return new Span(yearStart, yearEnd);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        final Calendar newBegin = Time.cloneAndAdd(span.getBeginCalendar(), 1, amount * direction);
        final Calendar newEnd = Time.cloneAndAdd(span.getEndCalendar(), 1, amount * direction);
        return new Span(newBegin, newEnd);
    }
    
    @Override
    public int getWidth() {
        return 31536000;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-year";
    }
}
