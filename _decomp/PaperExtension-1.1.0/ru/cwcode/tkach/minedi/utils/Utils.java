// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.utils;

public class Utils
{
    public static String getClassNameWithHash(final Object object) {
        if (object == null) {
            return "null";
        }
        return object.getClass().getSimpleName() + "@" + object.hashCode();
    }
}
