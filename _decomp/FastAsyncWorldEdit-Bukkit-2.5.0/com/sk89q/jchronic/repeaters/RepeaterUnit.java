// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.jchronic.utils.Token;
import java.util.regex.Pattern;

public abstract class RepeaterUnit extends Repeater<Object>
{
    private static final Pattern YEAR_PATTERN;
    private static final Pattern SEASON_PATTERN;
    private static final Pattern MONTH_PATTERN;
    private static final Pattern FORTNIGHT_PATTERN;
    private static final Pattern WEEK_PATTERN;
    private static final Pattern WEEKEND_PATTERN;
    private static final Pattern DAY_PATTERN;
    private static final Pattern HOUR_PATTERN;
    private static final Pattern MINUTE_PATTERN;
    private static final Pattern SECOND_PATTERN;
    
    static {
        YEAR_PATTERN = Pattern.compile("^years?$");
        SEASON_PATTERN = Pattern.compile("^seasons?$");
        MONTH_PATTERN = Pattern.compile("^months?$");
        FORTNIGHT_PATTERN = Pattern.compile("^fortnights?$");
        WEEK_PATTERN = Pattern.compile("^weeks?$");
        WEEKEND_PATTERN = Pattern.compile("^weekends?$");
        DAY_PATTERN = Pattern.compile("^days?$");
        HOUR_PATTERN = Pattern.compile("^hours?$");
        MINUTE_PATTERN = Pattern.compile("^minutes?$");
        SECOND_PATTERN = Pattern.compile("^seconds?$");
    }
    
    public RepeaterUnit() {
        super(null);
    }
    
    public static RepeaterUnit scan(final Token token) {
        try {
            final Map<Pattern, UnitName> scanner = new HashMap<Pattern, UnitName>();
            scanner.put(RepeaterUnit.YEAR_PATTERN, UnitName.YEAR);
            scanner.put(RepeaterUnit.SEASON_PATTERN, UnitName.SEASON);
            scanner.put(RepeaterUnit.MONTH_PATTERN, UnitName.MONTH);
            scanner.put(RepeaterUnit.FORTNIGHT_PATTERN, UnitName.FORTNIGHT);
            scanner.put(RepeaterUnit.WEEK_PATTERN, UnitName.WEEK);
            scanner.put(RepeaterUnit.WEEKEND_PATTERN, UnitName.WEEKEND);
            scanner.put(RepeaterUnit.DAY_PATTERN, UnitName.DAY);
            scanner.put(RepeaterUnit.HOUR_PATTERN, UnitName.HOUR);
            scanner.put(RepeaterUnit.MINUTE_PATTERN, UnitName.MINUTE);
            scanner.put(RepeaterUnit.SECOND_PATTERN, UnitName.SECOND);
            for (final Pattern scannerItem : scanner.keySet()) {
                if (scannerItem.matcher(token.getWord()).matches()) {
                    final UnitName unitNameEnum = scanner.get(scannerItem);
                    final String unitName = unitNameEnum.name();
                    final String capitalizedUnitName = String.valueOf(unitName.substring(0, 1)) + unitName.substring(1).toLowerCase();
                    final String repeaterClassName = "com.sk89q.jchronic.repeaters.Repeater" + capitalizedUnitName;
                    final RepeaterUnit repeater = (RepeaterUnit)Class.forName(repeaterClassName).asSubclass(RepeaterUnit.class).newInstance();
                    return repeater;
                }
            }
            return null;
        }
        catch (final Throwable t) {
            throw new RuntimeException("Failed to create RepeaterUnit.", t);
        }
    }
    
    public enum UnitName
    {
        YEAR("YEAR", 0), 
        SEASON("SEASON", 1), 
        MONTH("MONTH", 2), 
        FORTNIGHT("FORTNIGHT", 3), 
        WEEK("WEEK", 4), 
        WEEKEND("WEEKEND", 5), 
        DAY("DAY", 6), 
        HOUR("HOUR", 7), 
        MINUTE("MINUTE", 8), 
        SECOND("SECOND", 9);
        
        private UnitName(final String name, final int ordinal) {
        }
    }
}
