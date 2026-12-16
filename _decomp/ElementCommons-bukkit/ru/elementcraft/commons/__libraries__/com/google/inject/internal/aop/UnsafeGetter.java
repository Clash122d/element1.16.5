// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

final class UnsafeGetter
{
    private UnsafeGetter() {
    }
    
    static Unsafe getUnsafe() throws ReflectiveOperationException {
        try {
            return Unsafe.getUnsafe();
        }
        catch (final SecurityException ex) {
            final Class<Unsafe> k = Unsafe.class;
            for (final Field f : k.getDeclaredFields()) {
                f.setAccessible(true);
                final Object x = f.get(null);
                if (k.isInstance(x)) {
                    return k.cast(x);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }
}
