// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public class Bits
{
    public static boolean getBoolean(final byte[] b, final int off) {
        return b[off] != 0;
    }
    
    public static char getChar(final byte[] b, final int off) {
        return (char)((b[off + 1] & 0xFF) + (b[off] << 8));
    }
    
    public static short getShort(final byte[] b, final int off) {
        return (short)((b[off + 1] & 0xFF) + (b[off] << 8));
    }
    
    public static int getInt(final byte[] b, final int off) {
        return (b[off + 3] & 0xFF) + ((b[off + 2] & 0xFF) << 8) + ((b[off + 1] & 0xFF) << 16) + (b[off] << 24);
    }
    
    public static float getFloat(final byte[] b, final int off) {
        final int i = getInt(b, off);
        return Float.intBitsToFloat(i);
    }
    
    public static long getLong(final byte[] b, final int off) {
        return ((long)b[off + 7] & 0xFFL) + (((long)b[off + 6] & 0xFFL) << 8) + (((long)b[off + 5] & 0xFFL) << 16) + (((long)b[off + 4] & 0xFFL) << 24) + (((long)b[off + 3] & 0xFFL) << 32) + (((long)b[off + 2] & 0xFFL) << 40) + (((long)b[off + 1] & 0xFFL) << 48) + ((long)b[off] << 56);
    }
    
    public static double getDouble(final byte[] b, final int off) {
        final long j = getLong(b, off);
        return Double.longBitsToDouble(j);
    }
    
    public static void putBoolean(final byte[] b, final int off, final boolean val) {
        b[off] = (byte)(val ? 1 : 0);
    }
    
    public static void putChar(final byte[] b, final int off, final char val) {
        b[off + 1] = (byte)val;
        b[off] = (byte)(val >>> 8);
    }
    
    public static void putShort(final byte[] b, final int off, final short val) {
        b[off + 1] = (byte)val;
        b[off] = (byte)(val >>> 8);
    }
    
    public static void putInt(final byte[] b, final int off, final int val) {
        b[off + 3] = (byte)val;
        b[off + 2] = (byte)(val >>> 8);
        b[off + 1] = (byte)(val >>> 16);
        b[off] = (byte)(val >>> 24);
    }
    
    public static void putFloat(final byte[] b, final int off, final float val) {
        final int i = Float.floatToIntBits(val);
        putInt(b, off, i);
    }
    
    public static void putLong(final byte[] b, final int off, final long val) {
        b[off + 7] = (byte)val;
        b[off + 6] = (byte)(val >>> 8);
        b[off + 5] = (byte)(val >>> 16);
        b[off + 4] = (byte)(val >>> 24);
        b[off + 3] = (byte)(val >>> 32);
        b[off + 2] = (byte)(val >>> 40);
        b[off + 1] = (byte)(val >>> 48);
        b[off] = (byte)(val >>> 56);
    }
    
    public static void putDouble(final byte[] b, final int off, final double val) {
        final long j = Double.doubleToLongBits(val);
        putLong(b, off, j);
    }
    
    public static boolean isSet(final byte value, final byte mask) {
        return (value & mask) == mask;
    }
    
    public static boolean isSet(final int value, final int mask) {
        return (value & mask) == mask;
    }
    
    public static boolean notSet(final int value, final int mask) {
        return (value & mask) != mask;
    }
    
    public static int set(final int value, final int mask, final boolean setBit) {
        return setBit ? (value | mask) : (value & ~mask);
    }
    
    public static byte set(final byte value, final byte mask, final boolean setBit) {
        return (byte)(setBit ? (value | mask) : (value & ~mask));
    }
}
