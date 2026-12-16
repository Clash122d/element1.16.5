// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.utils;

import java.text.DateFormat;
import java.util.Calendar;

public class Span extends Range
{
    public Span(final Calendar begin, final int field, final long amount) {
        this(begin, Time.cloneAndAdd(begin, field, amount));
    }
    
    public Span(final Calendar begin, final Calendar end) {
        this(begin.getTimeInMillis() / 1000L, end.getTimeInMillis() / 1000L);
    }
    
    public Span(final long begin, final long end) {
        super(begin, end);
    }
    
    public Calendar getBeginCalendar() {
        final Calendar cal = Calendar.getInstance(Time.getTimeZone());
        cal.setTimeInMillis(this.getBegin() * 1000L);
        return cal;
    }
    
    public Calendar getEndCalendar() {
        final Calendar cal = Calendar.getInstance(Time.getTimeZone());
        cal.setTimeInMillis(this.getEnd() * 1000L);
        return cal;
    }
    
    public Span add(final long seconds) {
        return new Span(this.getBegin() + seconds, this.getEnd() + seconds);
    }
    
    public Span subtract(final long seconds) {
        return this.add(-seconds);
    }
    
    @Override
    public String toString() {
        return "(" + DateFormat.getDateTimeInstance().format(this.getBeginCalendar().getTime()) + ".." + DateFormat.getDateTimeInstance().format(this.getEndCalendar().getTime()) + ")";
    }
}
