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

public class RepeaterDayName extends Repeater<DayName>
{
    private static final Pattern MON_PATTERN;
    private static final Pattern TUE_PATTERN;
    private static final Pattern TUE_PATTERN_1;
    private static final Pattern WED_PATTERN_1;
    private static final Pattern WED_PATTERN_2;
    private static final Pattern THU_PATTERN_1;
    private static final Pattern THU_PATTERN_2;
    private static final Pattern FRI_PATTERN;
    private static final Pattern SAT_PATTERN;
    private static final Pattern SUN_PATTERN;
    public static final int DAY_SECONDS = 86400;
    private Calendar _currentDayStart;
    
    static {
        MON_PATTERN = Pattern.compile("^m[ou]n(day)?$");
        TUE_PATTERN = Pattern.compile("^t(ue|eu|oo|u|)s(day)?$");
        TUE_PATTERN_1 = Pattern.compile("^tue$");
        WED_PATTERN_1 = Pattern.compile("^we(dnes|nds|nns)day$");
        WED_PATTERN_2 = Pattern.compile("^wed$");
        THU_PATTERN_1 = Pattern.compile("^th(urs|ers)day$");
        THU_PATTERN_2 = Pattern.compile("^thu$");
        FRI_PATTERN = Pattern.compile("^fr[iy](day)?$");
        SAT_PATTERN = Pattern.compile("^sat(t?[ue]rday)?$");
        SUN_PATTERN = Pattern.compile("^su[nm](day)?$");
    }
    
    public RepeaterDayName(final DayName type) {
        super(type);
    }
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        final int direction = (pointer == Pointer.PointerType.FUTURE) ? 1 : -1;
        if (this._currentDayStart == null) {
            (this._currentDayStart = Time.ymd(this.getNow())).add(5, direction);
            final int dayNum = this.getType().ordinal();
            while (this._currentDayStart.get(7) - 1 != dayNum) {
                this._currentDayStart.add(5, direction);
            }
        }
        else {
            this._currentDayStart.add(5, direction * 7);
        }
        return new Span(this._currentDayStart, 5, 1L);
    }
    
    @Override
    protected Span _thisSpan(Pointer.PointerType pointer) {
        if (pointer == Pointer.PointerType.NONE) {
            pointer = Pointer.PointerType.FUTURE;
        }
        return super.nextSpan(pointer);
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    public int getWidth() {
        return 86400;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-dayname-" + ((Tag<Object>)this).getType();
    }
    
    public static RepeaterDayName scan(final Token token) {
        final Map<Pattern, DayName> scanner = new HashMap<Pattern, DayName>();
        scanner.put(RepeaterDayName.MON_PATTERN, DayName.MONDAY);
        scanner.put(RepeaterDayName.TUE_PATTERN, DayName.TUESDAY);
        scanner.put(RepeaterDayName.TUE_PATTERN_1, DayName.TUESDAY);
        scanner.put(RepeaterDayName.WED_PATTERN_1, DayName.WEDNESDAY);
        scanner.put(RepeaterDayName.WED_PATTERN_2, DayName.WEDNESDAY);
        scanner.put(RepeaterDayName.THU_PATTERN_1, DayName.THURSDAY);
        scanner.put(RepeaterDayName.THU_PATTERN_2, DayName.THURSDAY);
        scanner.put(RepeaterDayName.FRI_PATTERN, DayName.FRIDAY);
        scanner.put(RepeaterDayName.SAT_PATTERN, DayName.SATURDAY);
        scanner.put(RepeaterDayName.SUN_PATTERN, DayName.SUNDAY);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new RepeaterDayName(scanner.get(scannerItem));
            }
        }
        return null;
    }
    
    public enum DayName
    {
        SUNDAY("SUNDAY", 0), 
        MONDAY("MONDAY", 1), 
        TUESDAY("TUESDAY", 2), 
        WEDNESDAY("WEDNESDAY", 3), 
        THURSDAY("THURSDAY", 4), 
        FRIDAY("FRIDAY", 5), 
        SATURDAY("SATURDAY", 6);
        
        private DayName(final String name, final int ordinal) {
        }
    }
}
