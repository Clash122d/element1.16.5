// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import sun.misc.Unsafe;
import java.lang.reflect.Field;

public class UnsafeAccessor
{
    private static final Field unsafeField;
    private static Unsafe unsafe;
    
    public static Unsafe getUnsafe() {
        if (UnsafeAccessor.unsafe != null) {
            return UnsafeAccessor.unsafe;
        }
        try {
            UnsafeAccessor.unsafeField.setAccessible(true);
            return UnsafeAccessor.unsafe = (Unsafe)UnsafeAccessor.unsafeField.get(null);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            unsafeField = Unsafe.class.getDeclaredField("theUnsafe");
        }
        catch (final NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }
}
