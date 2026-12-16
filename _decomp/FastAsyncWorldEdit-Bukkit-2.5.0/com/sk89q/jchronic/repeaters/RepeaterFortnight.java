// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterFortnight extends RepeaterUnit
{
    public static final int FORTNIGHT_SECONDS = 1209600;
    private Calendar _currentFortnightStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentFortnightStart == null) {
            if (pointer == Pointer.PointerType.FUTURE) {
                final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
                sundayRepeater.setStart(this.getNow());
                final Span nextSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.FUTURE);
                this._currentFortnightStart = nextSundaySpan.getBeginCalendar();
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
                }
                final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
                sundayRepeater.setStart(Time.cloneAndAdd(this.getNow(), 13, 86400L));
                sundayRepeater.nextSpan(Pointer.PointerType.PAST);
                sundayRepeater.nextSpan(Pointer.PointerType.PAST);
                final Span lastSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.PAST);
                this._currentFortnightStart = lastSundaySpan.getBeginCalendar();
            }
        }
        else {
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentFortnightStart.add(13, direction * 1209600);
        }
        return new Span(this._currentFortnightStart, 13, 1209600L);
    }
    
    @Override
    protected Span _thisSpan(Pointer.PointerType pointer) {
        if (pointer == null) {
            pointer = Pointer.PointerType.FUTURE;
        }
        Span span;
        if (pointer == Pointer.PointerType.FUTURE) {
            final Calendar thisFortnightStart = Time.cloneAndAdd(Time.ymdh(this.getNow()), 13, 3600L);
            final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
            sundayRepeater.setStart(this.getNow());
            sundayRepeater.thisSpan(Pointer.PointerType.FUTURE);
            final Span thisSundaySpan = sundayRepeater.thisSpan(Pointer.PointerType.FUTURE);
            final Calendar thisFortnightEnd = thisSundaySpan.getBeginCalendar();
            span = new Span(thisFortnightStart, thisFortnightEnd);
        }
        else {
            if (pointer != Pointer.PointerType.PAST) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            final Calendar thisFortnightEnd2 = Time.ymdh(this.getNow());
            final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
            sundayRepeater.setStart(this.getNow());
            final Span lastSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.PAST);
            final Calendar thisFortnightStart2 = lastSundaySpan.getBeginCalendar();
            span = new Span(thisFortnightStart2, thisFortnightEnd2);
        }
        return span;
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        final Span offsetSpan = span.add(direction * amount * 1209600);
        return offsetSpan;
    }
    
    @Override
    public int getWidth() {
        return 1209600;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-fortnight";
    }
}
