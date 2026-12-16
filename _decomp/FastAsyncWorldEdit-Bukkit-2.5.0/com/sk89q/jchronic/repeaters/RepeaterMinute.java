// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterMinute extends RepeaterUnit
{
    public static final int MINUTE_SECONDS = 60;
    private Calendar _currentMinuteStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentMinuteStart == null) {
            if (pointer == Pointer.PointerType.FUTURE) {
                this._currentMinuteStart = Time.cloneAndAdd(Time.ymdhm(this.getNow()), 12, 1L);
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
                }
                this._currentMinuteStart = Time.cloneAndAdd(Time.ymdhm(this.getNow()), 12, -1L);
            }
        }
        else {
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentMinuteStart.add(12, direction);
        }
        return new Span(this._currentMinuteStart, 13, 60L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Calendar minuteBegin;
        Calendar minuteEnd;
        if (pointer == Pointer.PointerType.FUTURE) {
            minuteBegin = this.getNow();
            minuteEnd = Time.ymdhm(this.getNow());
        }
        else if (pointer == Pointer.PointerType.PAST) {
            minuteBegin = Time.ymdhm(this.getNow());
            minuteEnd = this.getNow();
        }
        else {
            if (pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            minuteBegin = Time.ymdhm(this.getNow());
            minuteEnd = Time.cloneAndAdd(Time.ymdhm(this.getNow()), 13, 60L);
        }
        return new Span(minuteBegin, minuteEnd);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        return span.add(direction * amount * 60);
    }
    
    @Override
    public int getWidth() {
        return 60;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-minute";
    }
}
