// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

import com.twelvemonkeys.util.LRUHashMap;
import java.util.Locale;
import com.twelvemonkeys.lang.BeanUtil;
import java.util.Arrays;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.math.BigDecimal;
import java.math.BigInteger;
import com.twelvemonkeys.lang.StringUtil;
import java.text.Format;
import java.util.Map;
import java.text.NumberFormat;
import java.text.DecimalFormatSymbols;

public class NumberConverter implements PropertyConverter
{
    private static final DecimalFormatSymbols SYMBOLS;
    private static final NumberFormat sDefaultFormat;
    private static final Map<String, Format> sFormats;
    
    @Override
    public Object toObject(final String source, final Class clazz, final String s) throws ConversionException {
        if (StringUtil.isEmpty(source)) {
            return null;
        }
        try {
            if (clazz.equals(BigInteger.class)) {
                return new BigInteger(source);
            }
            if (clazz.equals(BigDecimal.class)) {
                return new BigDecimal(source);
            }
            NumberFormat numberFormat;
            if (s == null) {
                numberFormat = NumberConverter.sDefaultFormat;
            }
            else {
                numberFormat = this.getNumberFormat(s);
            }
            final Number parse;
            synchronized (numberFormat) {
                parse = numberFormat.parse(source);
            }
            if (clazz == Integer.TYPE || clazz == Integer.class) {
                return parse.intValue();
            }
            if (clazz == Long.TYPE || clazz == Long.class) {
                return parse.longValue();
            }
            if (clazz == Double.TYPE || clazz == Double.class) {
                return parse.doubleValue();
            }
            if (clazz == Float.TYPE || clazz == Float.class) {
                return parse.floatValue();
            }
            if (clazz == Byte.TYPE || clazz == Byte.class) {
                return parse.byteValue();
            }
            if (clazz == Short.TYPE || clazz == Short.class) {
                return parse.shortValue();
            }
            return parse;
        }
        catch (final ParseException ex) {
            throw new ConversionException(ex);
        }
        catch (final RuntimeException ex2) {
            throw new ConversionException(ex2);
        }
    }
    
    @Override
    public String toString(final Object o, final String s) throws ConversionException {
        if (o == null) {
            return null;
        }
        if (!(o instanceof Number)) {
            throw new TypeMismathException(o.getClass());
        }
        try {
            if (StringUtil.isEmpty(s)) {
                return NumberConverter.sDefaultFormat.format(o);
            }
            final NumberFormat numberFormat = this.getNumberFormat(s);
            synchronized (numberFormat) {
                return numberFormat.format(o);
            }
        }
        catch (final RuntimeException ex) {
            throw new ConversionException(ex);
        }
    }
    
    private NumberFormat getNumberFormat(final String s) {
        return (NumberFormat)this.getFormat(DecimalFormat.class, s, NumberConverter.SYMBOLS);
    }
    
    protected final Format getFormat(final Class clazz, final Object... a) {
        synchronized (NumberConverter.sFormats) {
            final String string = clazz.getName() + ":" + Arrays.toString(a);
            Format format = NumberConverter.sFormats.get(string);
            if (format == null) {
                try {
                    format = BeanUtil.createInstance((Class<Format>)clazz, a);
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                    return null;
                }
                NumberConverter.sFormats.put(string, format);
            }
            return format;
        }
    }
    
    static {
        SYMBOLS = new DecimalFormatSymbols(Locale.US);
        sDefaultFormat = new DecimalFormat("#0.#", NumberConverter.SYMBOLS);
        sFormats = new LRUHashMap<String, Format>(50);
    }
}
