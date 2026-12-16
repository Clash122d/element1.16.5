// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests;

public class XofUtils
{
    public static byte[] leftEncode(final long n) {
        byte b = 1;
        long n2 = n;
        while ((n2 >>= 8) != 0L) {
            ++b;
        }
        final byte[] array = new byte[b + 1];
        array[0] = b;
        for (byte b2 = 1; b2 <= b; ++b2) {
            array[b2] = (byte)(n >> 8 * (b - b2));
        }
        return array;
    }
    
    public static byte[] rightEncode(final long n) {
        byte b = 1;
        long n2 = n;
        while ((n2 >>= 8) != 0L) {
            ++b;
        }
        final byte[] array = new byte[b + 1];
        array[b] = b;
        for (byte b2 = 0; b2 < b; ++b2) {
            array[b2] = (byte)(n >> 8 * (b - b2 - 1));
        }
        return array;
    }
}
