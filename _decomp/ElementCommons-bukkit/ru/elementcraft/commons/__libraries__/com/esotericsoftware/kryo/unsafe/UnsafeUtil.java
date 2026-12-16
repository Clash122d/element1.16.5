// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe;

import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import sun.nio.ch.DirectBuffer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;

public class UnsafeUtil
{
    public static final Unsafe unsafe;
    public static final long byteArrayBaseOffset;
    public static final long floatArrayBaseOffset;
    public static final long doubleArrayBaseOffset;
    public static final long intArrayBaseOffset;
    public static final long longArrayBaseOffset;
    public static final long shortArrayBaseOffset;
    public static final long charArrayBaseOffset;
    public static final long booleanArrayBaseOffset;
    
    public static ByteBuffer newDirectBuffer(final long address, final int size) {
        if (!isNewDirectBufferAvailable()) {
            throw new UnsupportedOperationException("No direct ByteBuffer constructor is available.");
        }
        try {
            return DirectBuffers.directByteBufferConstructor.newInstance(address, size);
        }
        catch (final Exception ex) {
            throw new KryoException("Error creating a ByteBuffer at address: " + address, ex);
        }
    }
    
    public static boolean isNewDirectBufferAvailable() {
        return DirectBuffers.directByteBufferConstructor != null;
    }
    
    public static void dispose(final ByteBuffer buffer) {
        if (!(buffer instanceof DirectBuffer)) {
            return;
        }
        if (DirectBuffers.cleanerMethod != null) {
            try {
                DirectBuffers.cleanMethod.invoke(DirectBuffers.cleanerMethod.invoke(buffer, new Object[0]), new Object[0]);
            }
            catch (final Throwable t) {}
        }
    }
    
    static {
        Unsafe tempUnsafe = null;
        long tempByteArrayBaseOffset = 0L;
        long tempFloatArrayBaseOffset = 0L;
        long tempDoubleArrayBaseOffset = 0L;
        long tempIntArrayBaseOffset = 0L;
        long tempLongArrayBaseOffset = 0L;
        long tempShortArrayBaseOffset = 0L;
        long tempCharArrayBaseOffset = 0L;
        long tempBooleanArrayBaseOffset = 0L;
        try {
            if (!Util.isAndroid) {
                final Field field = Unsafe.class.getDeclaredField("theUnsafe");
                field.setAccessible(true);
                tempUnsafe = (Unsafe)field.get(null);
                tempByteArrayBaseOffset = tempUnsafe.arrayBaseOffset(byte[].class);
                tempCharArrayBaseOffset = tempUnsafe.arrayBaseOffset(char[].class);
                tempShortArrayBaseOffset = tempUnsafe.arrayBaseOffset(short[].class);
                tempIntArrayBaseOffset = tempUnsafe.arrayBaseOffset(int[].class);
                tempFloatArrayBaseOffset = tempUnsafe.arrayBaseOffset(float[].class);
                tempLongArrayBaseOffset = tempUnsafe.arrayBaseOffset(long[].class);
                tempDoubleArrayBaseOffset = tempUnsafe.arrayBaseOffset(double[].class);
                tempBooleanArrayBaseOffset = tempUnsafe.arrayBaseOffset(boolean[].class);
            }
            else if (Log.DEBUG) {
                Log.debug("kryo", "Unsafe is not available on Android.");
            }
        }
        catch (final Exception ex) {
            if (Log.DEBUG) {
                Log.debug("kryo", "Unsafe is not available.", ex);
            }
        }
        byteArrayBaseOffset = tempByteArrayBaseOffset;
        charArrayBaseOffset = tempCharArrayBaseOffset;
        shortArrayBaseOffset = tempShortArrayBaseOffset;
        intArrayBaseOffset = tempIntArrayBaseOffset;
        floatArrayBaseOffset = tempFloatArrayBaseOffset;
        longArrayBaseOffset = tempLongArrayBaseOffset;
        doubleArrayBaseOffset = tempDoubleArrayBaseOffset;
        booleanArrayBaseOffset = tempBooleanArrayBaseOffset;
        unsafe = tempUnsafe;
    }
    
    private static final class DirectBuffers
    {
        private static Constructor<? extends ByteBuffer> directByteBufferConstructor;
        private static Method cleanerMethod;
        private static Method cleanMethod;
        
        static {
            final ByteBuffer buffer = ByteBuffer.allocateDirect(1);
            try {
                (DirectBuffers.directByteBufferConstructor = buffer.getClass().getDeclaredConstructor(Long.TYPE, Integer.TYPE)).setAccessible(true);
            }
            catch (final Exception ex) {
                if (Log.DEBUG) {
                    Log.debug("kryo", "No direct ByteBuffer constructor is available.", ex);
                }
                DirectBuffers.directByteBufferConstructor = null;
            }
            try {
                (DirectBuffers.cleanerMethod = DirectBuffer.class.getMethod("cleaner", (Class<?>[])new Class[0])).setAccessible(true);
                DirectBuffers.cleanMethod = DirectBuffers.cleanerMethod.getReturnType().getMethod("clean", (Class<?>[])new Class[0]);
            }
            catch (final Exception ex2) {
                if (Log.DEBUG) {
                    Log.debug("kryo", "No direct ByteBuffer clean method is available.", ex2);
                }
                DirectBuffers.cleanerMethod = null;
            }
        }
    }
}
