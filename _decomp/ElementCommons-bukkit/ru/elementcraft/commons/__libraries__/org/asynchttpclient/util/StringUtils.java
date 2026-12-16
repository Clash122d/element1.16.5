// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import java.nio.CharBuffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class StringUtils
{
    private StringUtils() {
    }
    
    public static ByteBuffer charSequence2ByteBuffer(final CharSequence cs, final Charset charset) {
        return charset.encode(CharBuffer.wrap(cs));
    }
    
    public static byte[] byteBuffer2ByteArray(final ByteBuffer bb) {
        final byte[] rawBase = new byte[bb.remaining()];
        bb.get(rawBase);
        return rawBase;
    }
    
    public static byte[] charSequence2Bytes(final CharSequence sb, final Charset charset) {
        final ByteBuffer bb = charSequence2ByteBuffer(sb, charset);
        return byteBuffer2ByteArray(bb);
    }
    
    public static String toHexString(final byte[] data) {
        final StringBuilder buffer = StringBuilderPool.DEFAULT.stringBuilder();
        for (final byte aData : data) {
            buffer.append(Integer.toHexString((aData & 0xF0) >>> 4));
            buffer.append(Integer.toHexString(aData & 0xF));
        }
        return buffer.toString();
    }
    
    public static void appendBase16(final StringBuilder buf, final byte[] bytes) {
        final int base = 16;
        for (final byte b : bytes) {
            final int bi = 0xFF & b;
            int c = 48 + bi / base % base;
            if (c > 57) {
                c = 97 + (c - 48 - 10);
            }
            buf.append((char)c);
            c = 48 + bi % base;
            if (c > 57) {
                c = 97 + (c - 48 - 10);
            }
            buf.append((char)c);
        }
    }
}
