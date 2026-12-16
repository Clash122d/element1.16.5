// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import java.util.Calendar;
import java.text.ParsePosition;
import java.text.ParseException;
import java.util.Date;
import java.util.TimeZone;
import java.util.Locale;

public interface DateParser
{
    Locale getLocale();
    
    String getPattern();
    
    TimeZone getTimeZone();
    
    Date parse(final String p0) throws ParseException;
    
    Date parse(final String p0, final ParsePosition p1);
    
    boolean parse(final String p0, final ParsePosition p1, final Calendar p2);
    
    Object parseObject(final String p0) throws ParseException;
    
    Object parseObject(final String p0, final ParsePosition p1);
}
