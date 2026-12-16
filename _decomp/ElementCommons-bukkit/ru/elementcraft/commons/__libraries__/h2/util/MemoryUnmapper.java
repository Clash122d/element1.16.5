// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.nio.ByteBuffer;
import java.lang.reflect.Method;

public final class MemoryUnmapper
{
    private static final boolean ENABLED;
    private static final Object UNSAFE;
    private static final Method INVOKE_CLEANER;
    
    public static boolean unmap(final ByteBuffer obj) {
        if (!MemoryUnmapper.ENABLED) {
            return false;
        }
        try {
            if (MemoryUnmapper.INVOKE_CLEANER != null) {
                MemoryUnmapper.INVOKE_CLEANER.invoke(MemoryUnmapper.UNSAFE, obj);
                return true;
            }
            final Method method = obj.getClass().getMethod("cleaner", (Class<?>[])new Class[0]);
            method.setAccessible(true);
            final Object invoke = method.invoke(obj, new Object[0]);
            if (invoke != null) {
                invoke.getClass().getMethod("clean", (Class<?>[])new Class[0]).invoke(invoke, new Object[0]);
            }
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    private MemoryUnmapper() {
    }
    
    static {
        boolean nio_CLEANER_HACK = SysProperties.NIO_CLEANER_HACK;
        Object value = null;
        Method method = null;
        if (nio_CLEANER_HACK) {
            try {
                final Class<?> forName = Class.forName("sun.misc.Unsafe");
                final Field declaredField = forName.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                value = declaredField.get(null);
                method = forName.getMethod("invokeCleaner", ByteBuffer.class);
            }
            catch (final ReflectiveOperationException ex) {
                value = null;
            }
            catch (final Throwable t) {
                nio_CLEANER_HACK = false;
                value = null;
            }
        }
        ENABLED = nio_CLEANER_HACK;
        UNSAFE = value;
        INVOKE_CLEANER = method;
    }
}
