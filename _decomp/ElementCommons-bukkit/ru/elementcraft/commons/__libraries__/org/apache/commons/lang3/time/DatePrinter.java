// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time;

import java.util.TimeZone;
import java.util.Locale;
import java.text.FieldPosition;
import java.util.Date;
import java.util.Calendar;

public interface DatePrinter
{
    String format(final Calendar p0);
    
     <B extends Appendable> B format(final Calendar p0, final B p1);
    
    @Deprecated
    StringBuffer format(final Calendar p0, final StringBuffer p1);
    
    String format(final Date p0);
    
     <B extends Appendable> B format(final Date p0, final B p1);
    
    @Deprecated
    StringBuffer format(final Date p0, final StringBuffer p1);
    
    String format(final long p0);
    
     <B extends Appendable> B format(final long p0, final B p1);
    
    @Deprecated
    StringBuffer format(final long p0, final StringBuffer p1);
    
    StringBuffer format(final Object p0, final StringBuffer p1, final FieldPosition p2);
    
    Locale getLocale();
    
    String getPattern();
    
    TimeZone getTimeZone();
}
