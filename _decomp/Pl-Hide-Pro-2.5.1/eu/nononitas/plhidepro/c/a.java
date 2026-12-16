// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.c;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;

public final class a
{
    public static byte[] a(final String s) {
        final ByteBuf buffer = Unpooled.buffer(s.getBytes(StandardCharsets.UTF_8).length + 1);
        a(buffer, s);
        final byte[] array = buffer.array();
        buffer.release();
        return array;
    }
    
    private static void a(final ByteBuf byteBuf, final String s) {
        if (s.length() > 32767) {
            throw new IllegalArgumentException(String.format("Cannot send string longer than 32767 (got %s characters)", s.length()));
        }
        a(byteBuf, s.getBytes(StandardCharsets.UTF_8).length);
        byteBuf.writeBytes(s.getBytes(StandardCharsets.UTF_8));
    }
    
    private static void a(final ByteBuf byteBuf, int i) {
        do {
            int n = i & 0x7F;
            i >>>= 7;
            if (i != 0) {
                n |= 0x80;
            }
            byteBuf.writeByte(n);
        } while (i != 0);
    }
}
