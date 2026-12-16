// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils
{
    private DateUtils() {
    }
    
    public static String formatDateAsIsoString(final Date date) {
        if (date == null) {
            return "";
        }
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
    }
}
