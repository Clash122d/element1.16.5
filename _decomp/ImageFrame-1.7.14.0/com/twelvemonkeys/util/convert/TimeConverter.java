// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

import com.twelvemonkeys.util.Time;
import com.twelvemonkeys.util.TimeFormat;
import com.twelvemonkeys.lang.StringUtil;

public class TimeConverter extends NumberConverter
{
    @Override
    public Object toObject(final String s, final Class clazz, final String s2) throws ConversionException {
        if (StringUtil.isEmpty(s)) {
            return null;
        }
        try {
            TimeFormat timeFormat;
            if (s2 == null) {
                timeFormat = TimeFormat.getInstance();
            }
            else {
                timeFormat = this.getTimeFormat(s2);
            }
            return timeFormat.parse(s);
        }
        catch (final RuntimeException ex) {
            throw new ConversionException(ex);
        }
    }
    
    @Override
    public String toString(final Object o, final String s) throws ConversionException {
        if (o == null) {
            return null;
        }
        if (!(o instanceof Time)) {
            throw new TypeMismathException(o.getClass());
        }
        try {
            if (StringUtil.isEmpty(s)) {
                return o.toString();
            }
            return this.getTimeFormat(s).format((Time)o);
        }
        catch (final RuntimeException ex) {
            throw new ConversionException(ex);
        }
    }
    
    private TimeFormat getTimeFormat(final String s) {
        return (TimeFormat)this.getFormat(TimeFormat.class, s);
    }
}
