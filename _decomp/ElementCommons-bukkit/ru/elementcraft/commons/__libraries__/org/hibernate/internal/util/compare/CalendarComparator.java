// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare;

import java.util.Calendar;
import java.util.Comparator;

public class CalendarComparator implements Comparator<Calendar>
{
    public static final CalendarComparator INSTANCE;
    
    @Override
    public int compare(final Calendar x, final Calendar y) {
        if (x.before(y)) {
            return -1;
        }
        if (x.after(y)) {
            return 1;
        }
        return 0;
    }
    
    static {
        INSTANCE = new CalendarComparator();
    }
}
