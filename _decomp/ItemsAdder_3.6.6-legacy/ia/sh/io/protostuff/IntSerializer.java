// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;

public final class IntSerializer
{
    private IntSerializer() {
    }
    
    public static void writeInt16(final int n, final byte[] array, int n2) {
        array[n2++] = (byte)(n >>> 8 & 0xFF);
        array[n2] = (byte)n;
    }
    
    public static void writeInt16LE(final int n, final byte[] array, int n2) {
        array[n2++] = (byte)n;
        array[n2] = (byte)(n >>> 8 & 0xFF);
    }
    
    public static void writeInt16LE(final int n, final ByteBuffer byteBuffer) {
        byteBuffer.put((byte)n);
        byteBuffer.put((byte)(n >>> 8 & 0xFF));
    }
    
    public static void writeInt32(final int n, final byte[] array, int n2) {
        array[n2++] = (byte)(n >>> 24 & 0xFF);
        array[n2++] = (byte)(n >>> 16 & 0xFF);
        array[n2++] = (byte)(n >>> 8 & 0xFF);
        array[n2] = (byte)(n >>> 0 & 0xFF);
    }
    
    public static void writeInt32LE(final int n, final byte[] array, int n2) {
        array[n2++] = (byte)(n >>> 0 & 0xFF);
        array[n2++] = (byte)(n >>> 8 & 0xFF);
        array[n2++] = (byte)(n >>> 16 & 0xFF);
        array[n2] = (byte)(n >>> 24 & 0xFF);
    }
    
    public static void writeInt32LE(final int n, final ByteBuffer byteBuffer) {
        byteBuffer.put((byte)(n >>> 0 & 0xFF));
        byteBuffer.put((byte)(n >>> 8 & 0xFF));
        byteBuffer.put((byte)(n >>> 16 & 0xFF));
        byteBuffer.put((byte)(n >>> 24 & 0xFF));
    }
    
    public static void writeInt64(final long n, final byte[] array, int n2) {
        array[n2++] = (byte)(n >>> 56);
        array[n2++] = (byte)(n >>> 48);
        array[n2++] = (byte)(n >>> 40);
        array[n2++] = (byte)(n >>> 32);
        array[n2++] = (byte)(n >>> 24);
        array[n2++] = (byte)(n >>> 16);
        array[n2++] = (byte)(n >>> 8);
        array[n2] = (byte)(n >>> 0);
    }
    
    public static void writeInt64LE(final long n, final byte[] array, int n2) {
        array[n2++] = (byte)(n >>> 0);
        array[n2++] = (byte)(n >>> 8);
        array[n2++] = (byte)(n >>> 16);
        array[n2++] = (byte)(n >>> 24);
        array[n2++] = (byte)(n >>> 32);
        array[n2++] = (byte)(n >>> 40);
        array[n2++] = (byte)(n >>> 48);
        array[n2] = (byte)(n >>> 56);
    }
    
    public static void writeInt64LE(final long n, final ByteBuffer byteBuffer) {
        byteBuffer.put((byte)(n >>> 0));
        byteBuffer.put((byte)(n >>> 8));
        byteBuffer.put((byte)(n >>> 16));
        byteBuffer.put((byte)(n >>> 24));
        byteBuffer.put((byte)(n >>> 32));
        byteBuffer.put((byte)(n >>> 40));
        byteBuffer.put((byte)(n >>> 48));
        byteBuffer.put((byte)(n >>> 56));
    }
}
