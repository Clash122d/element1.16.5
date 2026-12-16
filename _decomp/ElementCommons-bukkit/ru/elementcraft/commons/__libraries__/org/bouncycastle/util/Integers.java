// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util;

public class Integers
{
    public static int numberOfLeadingZeros(final int i) {
        return Integer.numberOfLeadingZeros(i);
    }
    
    public static int numberOfTrailingZeros(final int i) {
        return Integer.numberOfTrailingZeros(i);
    }
    
    public static int reverse(final int i) {
        return Integer.reverse(i);
    }
    
    public static int reverseBytes(final int i) {
        return Integer.reverseBytes(i);
    }
    
    public static int rotateLeft(final int i, final int distance) {
        return Integer.rotateLeft(i, distance);
    }
    
    public static int rotateRight(final int i, final int distance) {
        return Integer.rotateRight(i, distance);
    }
    
    public static Integer valueOf(final int i) {
        return i;
    }
}
