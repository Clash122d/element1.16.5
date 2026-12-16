// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.tags.Tag;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.jchronic.utils.Token;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Calendar;
import java.util.regex.Pattern;

public class RepeaterMonthName extends Repeater<MonthName>
{
    private static final Pattern JAN_PATTERN;
    private static final Pattern FEB_PATTERN;
    private static final Pattern MAR_PATTERN;
    private static final Pattern APR_PATTERN;
    private static final Pattern MAY_PATTERN;
    private static final Pattern JUN_PATTERN;
    private static final Pattern JUL_PATTERN;
    private static final Pattern AUG_PATTERN;
    private static final Pattern SEP_PATTERN;
    private static final Pattern OCT_PATTERN;
    private static final Pattern NOV_PATTERN;
    private static final Pattern DEC_PATTERN;
    private static final int MONTH_SECONDS = 2592000;
    private Calendar _currentMonthBegin;
    
    static {
        JAN_PATTERN = Pattern.compile("^jan\\.?(uary)?$");
        FEB_PATTERN = Pattern.compile("^feb\\.?(ruary)?$");
        MAR_PATTERN = Pattern.compile("^mar\\.?(ch)?$");
        APR_PATTERN = Pattern.compile("^apr\\.?(il)?$");
        MAY_PATTERN = Pattern.compile("^may$");
        JUN_PATTERN = Pattern.compile("^jun\\.?e?$");
        JUL_PATTERN = Pattern.compile("^jul\\.?y?$");
        AUG_PATTERN = Pattern.compile("^aug\\.?(ust)?$");
        SEP_PATTERN = Pattern.compile("^sep\\.?(t\\.?|tember)?$");
        OCT_PATTERN = Pattern.compile("^oct\\.?(ober)?$");
        NOV_PATTERN = Pattern.compile("^nov\\.?(ember)?$");
        DEC_PATTERN = Pattern.compile("^dec\\.?(ember)?$");
    }
    
    public RepeaterMonthName(final MonthName type) {
        super(type);
    }
    
    public int getIndex() {
        return this.getType().ordinal();
    }
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        if (this._currentMonthBegin == null) {
            final int targetMonth = this.getType().ordinal();
            final int nowMonth = this.getNow().get(2) + 1;
            if (pointer == Pointer.PointerType.FUTURE) {
                if (nowMonth < targetMonth) {
                    this._currentMonthBegin = Time.y(this.getNow(), targetMonth);
                }
                else if (nowMonth > targetMonth) {
                    this._currentMonthBegin = Time.cloneAndAdd(Time.y(this.getNow(), targetMonth), 1, 1L);
                }
            }
            else if (pointer == Pointer.PointerType.NONE) {
                if (nowMonth <= targetMonth) {
                    this._currentMonthBegin = Time.y(this.getNow(), targetMonth);
                }
                else if (nowMonth > targetMonth) {
                    this._currentMonthBegin = Time.cloneAndAdd(Time.y(this.getNow(), targetMonth), 1, 1L);
                }
            }
            else {
                if (pointer != Pointer.PointerType.PAST) {
                    throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
                }
                if (nowMonth > targetMonth) {
                    this._currentMonthBegin = Time.y(this.getNow(), targetMonth);
                }
                else if (nowMonth < targetMonth) {
                    this._currentMonthBegin = Time.cloneAndAdd(Time.y(this.getNow(), targetMonth), 1, -1L);
                }
            }
            if (this._currentMonthBegin == null) {
                throw new IllegalStateException("Current month should be set by now.");
            }
        }
        else if (pointer == Pointer.PointerType.FUTURE) {
            this._currentMonthBegin = Time.cloneAndAdd(this._currentMonthBegin, 1, 1L);
        }
        else {
            if (pointer != Pointer.PointerType.PAST) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            this._currentMonthBegin = Time.cloneAndAdd(this._currentMonthBegin, 1, -1L);
        }
        return new Span(this._currentMonthBegin, 2, 1L);
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        Span span;
        if (pointer == Pointer.PointerType.PAST) {
            span = this.nextSpan(pointer);
        }
        else {
            if (pointer != Pointer.PointerType.FUTURE && pointer != Pointer.PointerType.NONE) {
                throw new IllegalArgumentException("Unable to handle pointer " + pointer + ".");
            }
            span = this.nextSpan(Pointer.PointerType.NONE);
        }
        return span;
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    public int getWidth() {
        return 2592000;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-monthname-" + ((Tag<Object>)this).getType();
    }
    
    public static RepeaterMonthName scan(final Token token) {
        final Map<Pattern, MonthName> scanner = new HashMap<Pattern, MonthName>();
        scanner.put(RepeaterMonthName.JAN_PATTERN, MonthName.JANUARY);
        scanner.put(RepeaterMonthName.FEB_PATTERN, MonthName.FEBRUARY);
        scanner.put(RepeaterMonthName.MAR_PATTERN, MonthName.MARCH);
        scanner.put(RepeaterMonthName.APR_PATTERN, MonthName.APRIL);
        scanner.put(RepeaterMonthName.MAY_PATTERN, MonthName.MAY);
        scanner.put(RepeaterMonthName.JUN_PATTERN, MonthName.JUNE);
        scanner.put(RepeaterMonthName.JUL_PATTERN, MonthName.JULY);
        scanner.put(RepeaterMonthName.AUG_PATTERN, MonthName.AUGUST);
        scanner.put(RepeaterMonthName.SEP_PATTERN, MonthName.SEPTEMBER);
        scanner.put(RepeaterMonthName.OCT_PATTERN, MonthName.OCTOBER);
        scanner.put(RepeaterMonthName.NOV_PATTERN, MonthName.NOVEMBER);
        scanner.put(RepeaterMonthName.DEC_PATTERN, MonthName.DECEMBER);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new RepeaterMonthName(scanner.get(scannerItem));
            }
        }
        return null;
    }
    
    public enum MonthName
    {
        _ZERO_MONTH("_ZERO_MONTH", 0), 
        JANUARY("JANUARY", 1), 
        FEBRUARY("FEBRUARY", 2), 
        MARCH("MARCH", 3), 
        APRIL("APRIL", 4), 
        MAY("MAY", 5), 
        JUNE("JUNE", 6), 
        JULY("JULY", 7), 
        AUGUST("AUGUST", 8), 
        SEPTEMBER("SEPTEMBER", 9), 
        OCTOBER("OCTOBER", 10), 
        NOVEMBER("NOVEMBER", 11), 
        DECEMBER("DECEMBER", 12);
        
        private MonthName(final String name, final int ordinal) {
        }
    }
}
