// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.conditions;

public class Conditions
{
    public static <T> T checkNull(final T toCheck, final T ifNull) {
        return (toCheck == null) ? ifNull : toCheck;
    }
    
    public static <T> T selectNotNull(final T[] values) {
        for (final T value : values) {
            if (value != null) {
                return value;
            }
        }
        return null;
    }
}
