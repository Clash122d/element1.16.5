// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterSecond extends RepeaterUnit
{
    public static final int SECOND_SECONDS = 1;
    private Calendar _secondStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        if (this._secondStart == null) {
            this._secondStart = Time.cloneAndAdd(this.getNow(), 13, direction);
        }
        else {
            this._secondStart.add(13, direction);
        }
        return new Span(this._secondStart, 13, 1L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        return new Span(this.getNow(), 13, 1L);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        return span.add(direction * amount * 1);
    }
    
    @Override
    public int getWidth() {
        return 1;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-second";
    }
}
