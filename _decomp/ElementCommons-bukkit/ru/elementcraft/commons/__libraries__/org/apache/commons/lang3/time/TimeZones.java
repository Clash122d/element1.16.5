// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ObjectUtils;
import java.util.TimeZone;

public class TimeZones
{
    public static final String GMT_ID = "GMT";
    public static final TimeZone GMT;
    
    public static TimeZone toTimeZone(final TimeZone timeZone) {
        return ObjectUtils.getIfNull(timeZone, TimeZone::getDefault);
    }
    
    private TimeZones() {
    }
    
    static {
        GMT = TimeZone.getTimeZone("GMT");
    }
}
