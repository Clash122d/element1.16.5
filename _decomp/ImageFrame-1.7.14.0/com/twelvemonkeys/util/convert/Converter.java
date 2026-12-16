// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

import com.twelvemonkeys.util.Time;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

public abstract class Converter implements PropertyConverter
{
    protected static final Converter sInstance;
    protected final Map<Class, PropertyConverter> converters;
    
    protected Converter() {
        this.converters = new Hashtable<Class, PropertyConverter>();
    }
    
    public static Converter getInstance() {
        return Converter.sInstance;
    }
    
    public static void registerConverter(final Class<?> clazz, final PropertyConverter propertyConverter) {
        getInstance().converters.put(clazz, propertyConverter);
    }
    
    public static void unregisterConverter(final Class<?> clazz) {
        getInstance().converters.remove(clazz);
    }
    
    public Object toObject(final String s, final Class clazz) throws ConversionException {
        return this.toObject(s, clazz, null);
    }
    
    @Override
    public abstract Object toObject(final String p0, final Class p1, final String p2) throws ConversionException;
    
    public String toString(final Object o) throws ConversionException {
        return this.toString(o, null);
    }
    
    @Override
    public abstract String toString(final Object p0, final String p1) throws ConversionException;
    
    static {
        sInstance = new ConverterImpl();
        final DefaultConverter defaultConverter = new DefaultConverter();
        registerConverter(Object.class, defaultConverter);
        registerConverter(Boolean.TYPE, defaultConverter);
        final NumberConverter numberConverter = new NumberConverter();
        registerConverter(Number.class, numberConverter);
        registerConverter(Byte.TYPE, numberConverter);
        registerConverter(Double.TYPE, numberConverter);
        registerConverter(Float.TYPE, numberConverter);
        registerConverter(Integer.TYPE, numberConverter);
        registerConverter(Long.TYPE, numberConverter);
        registerConverter(Short.TYPE, numberConverter);
        registerConverter(Date.class, new DateConverter());
        registerConverter(Time.class, new TimeConverter());
    }
}
