// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterWeekend extends RepeaterUnit
{
    public static final int WEEKEND_SECONDS = 172800;
    private Calendar _currentWeekStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentWeekStart == null) {
            if (pointer == Pointer.PointerType.FUTURE) {
                final RepeaterDayName saturdayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SATURDAY);
                saturdayRepeater.setStart((Calendar)this.getNow().clone());
                final Span nextSaturdaySpan = saturdayRepeater.nextSpan(Pointer.PointerType.FUTURE);
                this._currentWeekStart = nextSaturdaySpan.getBeginCalendar();
            }
            else if (pointer == Pointer.PointerType.PAST) {
                final RepeaterDayName saturdayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SATURDAY);
                saturdayRepeater.setStart(Time.cloneAndAdd(this.getNow(), 13, 86400L));
                final Span lastSaturdaySpan = saturdayRepeater.nextSpan(Pointer.PointerType.PAST);
                this._currentWeekStart = lastSaturdaySpan.getBeginCalendar();
            }
        }
        else {
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentWeekStart = Time.cloneAndAdd(this._currentWeekStart, 13, direction * 604800);
        }
        return new Span(this._currentWeekStart, Time.cloneAndAdd(this._currentWeekStart, 13, 172800L));
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Span thisSpan;
        if (pointer == Pointer.PointerType.FUTURE || pointer == Pointer.PointerType.NONE) {
            final RepeaterDayName saturdayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SATURDAY);
            saturdayRepeater.setStart((Calendar)this.getNow().clone());
            final Span thisSaturdaySpan = saturdayRepeater.nextSpan(Pointer.PointerType.FUTURE);
            thisSpan = new Span(thisSaturdaySpan.getBeginCalendar(), Time.cloneAndAdd(thisSaturdaySpan.getBeginCalendar(), 13, 172800L));
        }
        else {
            if (pointer != Pointer.PointerType.PAST) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            final RepeaterDayName saturdayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SATURDAY);
            saturdayRepeater.setStart((Calendar)this.getNow().clone());
            final Span lastSaturdaySpan = saturdayRepeater.nextSpan(Pointer.PointerType.PAST);
            thisSpan = new Span(lastSaturdaySpan.getBeginCalendar(), Time.cloneAndAdd(lastSaturdaySpan.getBeginCalendar(), 13, 172800L));
        }
        return thisSpan;
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        final RepeaterWeekend weekend = new RepeaterWeekend();
        weekend.setStart(span.getBeginCalendar());
        final Calendar start = Time.cloneAndAdd(weekend.nextSpan(pointer).getBeginCalendar(), 13, (amount - 1) * direction * 604800);
        return new Span(start, Time.cloneAndAdd(start, 13, span.getWidth()));
    }
    
    @Override
    public int getWidth() {
        return 172800;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-weekend";
    }
}
