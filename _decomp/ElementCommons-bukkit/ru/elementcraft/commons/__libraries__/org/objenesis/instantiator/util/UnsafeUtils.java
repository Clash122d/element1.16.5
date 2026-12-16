// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.util;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import sun.misc.Unsafe;

public final class UnsafeUtils
{
    private static final Unsafe unsafe;
    
    private UnsafeUtils() {
    }
    
    public static Unsafe getUnsafe() {
        return UnsafeUtils.unsafe;
    }
    
    static {
        Field f;
        try {
            f = Unsafe.class.getDeclaredField("theUnsafe");
        }
        catch (final NoSuchFieldException e) {
            throw new ObjenesisException(e);
        }
        f.setAccessible(true);
        try {
            unsafe = (Unsafe)f.get(null);
        }
        catch (final IllegalAccessException e2) {
            throw new ObjenesisException(e2);
        }
    }
}
