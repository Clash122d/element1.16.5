// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import java.util.Objects;
import java.util.Calendar;

public class CalendarUtils
{
    public static final CalendarUtils INSTANCE;
    private final Calendar calendar;
    
    public CalendarUtils(final Calendar obj) {
        this.calendar = Objects.requireNonNull(obj, "calendar");
    }
    
    public int getDayOfMonth() {
        return this.calendar.get(5);
    }
    
    public int getMonth() {
        return this.calendar.get(2);
    }
    
    public int getYear() {
        return this.calendar.get(1);
    }
    
    static {
        INSTANCE = new CalendarUtils(Calendar.getInstance());
    }
}
