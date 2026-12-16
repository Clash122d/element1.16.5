// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.UUID;

public final class Bits
{
    public static int compareNotNull(final char[] array, final char[] array2) {
        if (array == array2) {
            return 0;
        }
        for (int min = Math.min(array.length, array2.length), i = 0; i < min; ++i) {
            final char c = array[i];
            final char c2 = array2[i];
            if (c != c2) {
                return (c > c2) ? 1 : -1;
            }
        }
        return Integer.signum(array.length - array2.length);
    }
    
    public static int compareNotNullSigned(final byte[] array, final byte[] array2) {
        if (array == array2) {
            return 0;
        }
        for (int min = Math.min(array.length, array2.length), i = 0; i < min; ++i) {
            final byte b = array[i];
            final byte b2 = array2[i];
            if (b != b2) {
                return (b > b2) ? 1 : -1;
            }
        }
        return Integer.signum(array.length - array2.length);
    }
    
    public static int compareNotNullUnsigned(final byte[] array, final byte[] array2) {
        if (array == array2) {
            return 0;
        }
        for (int min = Math.min(array.length, array2.length), i = 0; i < min; ++i) {
            final int n = array[i] & 0xFF;
            final int n2 = array2[i] & 0xFF;
            if (n != n2) {
                return (n > n2) ? 1 : -1;
            }
        }
        return Integer.signum(array.length - array2.length);
    }
    
    public static int readInt(final byte[] array, int n) {
        return (array[n++] << 24) + ((array[n++] & 0xFF) << 16) + ((array[n++] & 0xFF) << 8) + (array[n] & 0xFF);
    }
    
    public static int readIntLE(final byte[] array, int n) {
        return (array[n++] & 0xFF) + ((array[n++] & 0xFF) << 8) + ((array[n++] & 0xFF) << 16) + (array[n] << 24);
    }
    
    public static long readLong(final byte[] array, final int n) {
        return ((long)readInt(array, n) << 32) + ((long)readInt(array, n + 4) & 0xFFFFFFFFL);
    }
    
    public static long readLongLE(final byte[] array, final int n) {
        return ((long)readIntLE(array, n) & 0xFFFFFFFFL) + ((long)readIntLE(array, n + 4) << 32);
    }
    
    public static double readDouble(final byte[] array, final int n) {
        return Double.longBitsToDouble(readLong(array, n));
    }
    
    public static double readDoubleLE(final byte[] array, final int n) {
        return Double.longBitsToDouble(readLongLE(array, n));
    }
    
    public static byte[] uuidToBytes(final long n, final long n2) {
        final byte[] array = new byte[16];
        for (int i = 0; i < 8; ++i) {
            array[i] = (byte)(n >> 8 * (7 - i) & 0xFFL);
            array[8 + i] = (byte)(n2 >> 8 * (7 - i) & 0xFFL);
        }
        return array;
    }
    
    public static byte[] uuidToBytes(final UUID uuid) {
        return uuidToBytes(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }
    
    public static void writeInt(final byte[] array, int n, final int n2) {
        array[n++] = (byte)(n2 >> 24);
        array[n++] = (byte)(n2 >> 16);
        array[n++] = (byte)(n2 >> 8);
        array[n] = (byte)n2;
    }
    
    public static void writeIntLE(final byte[] array, int n, final int n2) {
        array[n++] = (byte)n2;
        array[n++] = (byte)(n2 >> 8);
        array[n++] = (byte)(n2 >> 16);
        array[n] = (byte)(n2 >> 24);
    }
    
    public static void writeLong(final byte[] array, final int n, final long n2) {
        writeInt(array, n, (int)(n2 >> 32));
        writeInt(array, n + 4, (int)n2);
    }
    
    public static void writeLongLE(final byte[] array, final int n, final long n2) {
        writeIntLE(array, n, (int)n2);
        writeIntLE(array, n + 4, (int)(n2 >> 32));
    }
    
    public static void writeDouble(final byte[] array, final int n, final double n2) {
        writeLong(array, n, Double.doubleToRawLongBits(n2));
    }
    
    public static void writeDoubleLE(final byte[] array, final int n, final double n2) {
        writeLongLE(array, n, Double.doubleToRawLongBits(n2));
    }
    
    private Bits() {
    }
}
