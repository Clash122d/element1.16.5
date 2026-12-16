// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;

public class RepeaterWeek extends RepeaterUnit
{
    public static final int WEEK_SECONDS = 604800;
    public static final int WEEK_DAYS = 7;
    private Calendar _currentWeekStart;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentWeekStart == null) {
            if (pointer == Pointer.PointerType.FUTURE) {
                final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
                sundayRepeater.setStart((Calendar)this.getNow().clone());
                final Span nextSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.FUTURE);
                this._currentWeekStart = nextSundaySpan.getBeginCalendar();
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
                }
                final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
                sundayRepeater.setStart(Time.cloneAndAdd(this.getNow(), 5, 1L));
                sundayRepeater.nextSpan(Pointer.PointerType.PAST);
                final Span lastSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.PAST);
                this._currentWeekStart = lastSundaySpan.getBeginCalendar();
            }
        }
        else {
            final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
            this._currentWeekStart.add(5, 7 * direction);
        }
        return new Span(this._currentWeekStart, 5, 7L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Span thisWeekSpan;
        if (pointer == Pointer.PointerType.FUTURE) {
            final Calendar thisWeekStart = Time.cloneAndAdd(Time.ymdh(this.getNow()), 10, 1L);
            final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
            sundayRepeater.setStart((Calendar)this.getNow().clone());
            final Span thisSundaySpan = sundayRepeater.thisSpan(Pointer.PointerType.FUTURE);
            final Calendar thisWeekEnd = thisSundaySpan.getBeginCalendar();
            thisWeekSpan = new Span(thisWeekStart, thisWeekEnd);
        }
        else if (pointer == Pointer.PointerType.PAST) {
            final Calendar thisWeekEnd = Time.ymdh(this.getNow());
            final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
            sundayRepeater.setStart((Calendar)this.getNow().clone());
            final Span lastSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.PAST);
            final Calendar thisWeekStart = lastSundaySpan.getBeginCalendar();
            thisWeekSpan = new Span(thisWeekStart, thisWeekEnd);
        }
        else {
            if (pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            final RepeaterDayName sundayRepeater = new RepeaterDayName(RepeaterDayName.DayName.SUNDAY);
            sundayRepeater.setStart((Calendar)this.getNow().clone());
            final Span lastSundaySpan = sundayRepeater.nextSpan(Pointer.PointerType.PAST);
            final Calendar thisWeekStart = lastSundaySpan.getBeginCalendar();
            final Calendar thisWeekEnd = Time.cloneAndAdd(thisWeekStart, 5, 7L);
            thisWeekSpan = new Span(thisWeekStart, thisWeekEnd);
        }
        return thisWeekSpan;
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        return span.add(direction * amount * 604800);
    }
    
    @Override
    public int getWidth() {
        return 604800;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-week";
    }
}
