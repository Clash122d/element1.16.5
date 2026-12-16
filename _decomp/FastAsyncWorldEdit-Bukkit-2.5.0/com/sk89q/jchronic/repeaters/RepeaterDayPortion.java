// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.jchronic.utils.Token;
import java.util.Calendar;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.tags.Pointer;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.utils.Range;
import java.util.regex.Pattern;

public abstract class RepeaterDayPortion<T> extends Repeater<T>
{
    private static final Pattern AM_PATTERN;
    private static final Pattern PM_PATTERN;
    private static final Pattern MORNING_PATTERN;
    private static final Pattern AFTERNOON_PATTERN;
    private static final Pattern EVENING_PATTERN;
    private static final Pattern NIGHT_PATTERN;
    private static final int FULL_DAY_SECONDS = 86400;
    private Range _range;
    private Span _currentSpan;
    
    static {
        AM_PATTERN = Pattern.compile("^ams?$");
        PM_PATTERN = Pattern.compile("^pms?$");
        MORNING_PATTERN = Pattern.compile("^mornings?$");
        AFTERNOON_PATTERN = Pattern.compile("^afternoons?$");
        EVENING_PATTERN = Pattern.compile("^evenings?$");
        NIGHT_PATTERN = Pattern.compile("^(night|nite)s?$");
    }
    
    public RepeaterDayPortion(final T type) {
        super(type);
        this._range = this.createRange(type);
    }
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentSpan == null) {
            final long nowSeconds = (this.getNow().getTimeInMillis() - Time.ymd(this.getNow()).getTimeInMillis()) / 1000L;
            Calendar rangeStart;
            if (nowSeconds < this._range.getBegin()) {
                if (pointer == Pointer.PointerType.FUTURE) {
                    rangeStart = Time.cloneAndAdd(Time.ymd(this.getNow()), 13, this._range.getBegin());
                }
                else {
                    if (pointer != Pointer.PointerType.PAST) {
                        throw new IllegalArgumentException("Unable to handle pointer type " + pointer);
                    }
                    rangeStart = Time.cloneAndAdd(Time.cloneAndAdd(Time.ymd(this.getNow()), 5, -1L), 13, this._range.getBegin());
                }
            }
            else if (nowSeconds > this._range.getBegin()) {
                if (pointer == Pointer.PointerType.FUTURE) {
                    rangeStart = Time.cloneAndAdd(Time.cloneAndAdd(Time.ymd(this.getNow()), 5, 1L), 13, this._range.getBegin());
                }
                else {
                    if (pointer != Pointer.PointerType.PAST) {
                        throw new IllegalArgumentException("Unable to handle pointer type " + pointer);
                    }
                    rangeStart = Time.cloneAndAdd(Time.ymd(this.getNow()), 13, this._range.getBegin());
                }
            }
            else if (pointer == Pointer.PointerType.FUTURE) {
                rangeStart = Time.cloneAndAdd(Time.cloneAndAdd(Time.ymd(this.getNow()), 5, 1L), 13, this._range.getBegin());
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer type " + pointer);
                }
                rangeStart = Time.cloneAndAdd(Time.cloneAndAdd(Time.ymd(this.getNow()), 5, -1L), 13, this._range.getBegin());
            }
            this._currentSpan = new Span(rangeStart, Time.cloneAndAdd(rangeStart, 13, this._range.getWidth()));
        }
        else if (pointer == Pointer.PointerType.FUTURE) {
            this._currentSpan = this._currentSpan.add(86400L);
        }
        else {
            if (pointer != Pointer.PointerType.PAST) {
                throw new IllegalArgumentException("Unable to handle pointer type " + pointer);
            }
            this._currentSpan = this._currentSpan.subtract(86400L);
        }
        return this._currentSpan;
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        final Calendar rangeStart = Time.cloneAndAdd(Time.ymd(this.getNow()), 13, this._range.getBegin());
        return this._currentSpan = new Span(rangeStart, Time.cloneAndAdd(rangeStart, 13, this._range.getWidth()));
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        this.setStart(span.getBeginCalendar());
        Span portionSpan = this.nextSpan(pointer);
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        portionSpan = portionSpan.add(direction * (amount - 1) * 86400);
        return portionSpan;
    }
    
    @Override
    public int getWidth() {
        if (this._range == null) {
            throw new IllegalStateException("Range has not been set");
        }
        int width;
        if (this._currentSpan != null) {
            width = (int)this._currentSpan.getWidth();
        }
        else {
            width = this._getWidth(this._range);
        }
        return width;
    }
    
    protected abstract int _getWidth(final Range p0);
    
    protected abstract Range createRange(final T p0);
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-dayportion-" + this.getType();
    }
    
    public static EnumRepeaterDayPortion scan(final Token token) {
        final Map<Pattern, DayPortion> scanner = new HashMap<Pattern, DayPortion>();
        scanner.put(RepeaterDayPortion.AM_PATTERN, DayPortion.AM);
        scanner.put(RepeaterDayPortion.PM_PATTERN, DayPortion.PM);
        scanner.put(RepeaterDayPortion.MORNING_PATTERN, DayPortion.MORNING);
        scanner.put(RepeaterDayPortion.AFTERNOON_PATTERN, DayPortion.AFTERNOON);
        scanner.put(RepeaterDayPortion.EVENING_PATTERN, DayPortion.EVENING);
        scanner.put(RepeaterDayPortion.NIGHT_PATTERN, DayPortion.NIGHT);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new EnumRepeaterDayPortion(scanner.get(scannerItem));
            }
        }
        return null;
    }
    
    public enum DayPortion
    {
        AM("AM", 0), 
        PM("PM", 1), 
        MORNING("MORNING", 2), 
        AFTERNOON("AFTERNOON", 3), 
        EVENING("EVENING", 4), 
        NIGHT("NIGHT", 5);
        
        private DayPortion(final String name, final int ordinal) {
        }
    }
}
