// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.utils;

public final class NumberConversions
{
    private NumberConversions() {
    }
    
    public static int floor(final double num) {
        final int floor = (int)num;
        return (floor == num) ? floor : (floor - (int)(Double.doubleToRawLongBits(num) >>> 63));
    }
    
    public static int ceil(final double num) {
        final int floor = (int)num;
        return (floor == num) ? floor : (floor + (int)(~Double.doubleToRawLongBits(num) >>> 63));
    }
    
    public static int round(final double num) {
        return floor(num + 0.5);
    }
    
    public static double square(final double num) {
        return num * num;
    }
    
    public static int toInt(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).intValue();
        }
        try {
            return Integer.parseInt(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0;
        }
    }
    
    public static float toFloat(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).floatValue();
        }
        try {
            return Float.parseFloat(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0.0f;
        }
    }
    
    public static double toDouble(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).doubleValue();
        }
        try {
            return Double.parseDouble(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0.0;
        }
    }
    
    public static long toLong(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).longValue();
        }
        try {
            return Long.parseLong(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0L;
        }
    }
    
    public static short toShort(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).shortValue();
        }
        try {
            return Short.parseShort(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0;
        }
    }
    
    public static byte toByte(final Object object) {
        if (object instanceof Number) {
            return ((Number)object).byteValue();
        }
        try {
            return Byte.parseByte(object.toString());
        }
        catch (final NumberFormatException | NullPointerException ex) {
            return 0;
        }
    }
}
