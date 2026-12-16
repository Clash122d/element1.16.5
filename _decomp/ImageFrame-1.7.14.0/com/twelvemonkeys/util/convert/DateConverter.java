// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

import java.util.Locale;
import java.text.SimpleDateFormat;
import java.lang.reflect.InvocationTargetException;
import com.twelvemonkeys.lang.BeanUtil;
import java.util.Date;
import java.text.DateFormat;
import com.twelvemonkeys.lang.StringUtil;

public class DateConverter extends NumberConverter
{
    @Override
    public Object toObject(final String s, final Class clazz, final String s2) throws ConversionException {
        if (StringUtil.isEmpty(s)) {
            return null;
        }
        try {
            DateFormat dateFormat;
            if (s2 == null) {
                dateFormat = DateFormat.getDateTimeInstance();
            }
            else {
                dateFormat = this.getDateFormat(s2);
            }
            Date date = StringUtil.toDate(s, dateFormat);
            if (clazz != Date.class) {
                try {
                    date = BeanUtil.createInstance((Class<Date>)clazz, new Long(date.getTime()));
                }
                catch (final ClassCastException ex) {
                    throw new TypeMismathException(clazz);
                }
                catch (final InvocationTargetException ex2) {
                    throw new ConversionException(ex2);
                }
            }
            return date;
        }
        catch (final RuntimeException ex3) {
            throw new ConversionException(ex3);
        }
    }
    
    @Override
    public String toString(final Object o, final String s) throws ConversionException {
        if (o == null) {
            return null;
        }
        if (!(o instanceof Date)) {
            throw new TypeMismathException(o.getClass());
        }
        try {
            if (StringUtil.isEmpty(s)) {
                return DateFormat.getDateTimeInstance().format(o);
            }
            return this.getDateFormat(s).format(o);
        }
        catch (final RuntimeException ex) {
            throw new ConversionException(ex);
        }
    }
    
    private DateFormat getDateFormat(final String s) {
        return (DateFormat)this.getFormat(SimpleDateFormat.class, s, Locale.US);
    }
}
