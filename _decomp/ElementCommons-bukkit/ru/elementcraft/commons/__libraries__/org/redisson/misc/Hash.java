// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import io.netty.util.CharsetUtil;
import io.netty.handler.codec.base64.Base64;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;

public final class Hash
{
    private static final long[] KEY;
    
    private Hash() {
    }
    
    public static byte[] hash128toArray(final ByteBuf objectState) {
        final long[] hash = hash128(objectState);
        final ByteBuf buf = Unpooled.copyLong(new long[] { hash[0], hash[1] });
        try {
            final byte[] dst = new byte[buf.readableBytes()];
            buf.readBytes(dst);
            return dst;
        }
        finally {
            buf.release();
        }
    }
    
    public static long hash64(final ByteBuf objectState) {
        final HighwayHash h = calcHash(objectState);
        return h.finalize64();
    }
    
    public static long[] hash128(final ByteBuf objectState) {
        final HighwayHash h = calcHash(objectState);
        return h.finalize128();
    }
    
    protected static HighwayHash calcHash(final ByteBuf objectState) {
        final HighwayHash h = new HighwayHash(Hash.KEY);
        final int length = objectState.readableBytes();
        final int offset = objectState.readerIndex();
        byte[] data = new byte[32];
        int i;
        for (i = 0; i + 32 <= length; i += 32) {
            objectState.getBytes(offset + i, data);
            h.updatePacket(data, 0);
        }
        if ((length & 0x1F) != 0x0) {
            data = new byte[length & 0x1F];
            objectState.getBytes(offset + i, data);
            h.updateRemainder(data, 0, length & 0x1F);
        }
        return h;
    }
    
    public static String hash128toBase64(final ByteBuf objectState) {
        final long[] hash = hash128(objectState);
        final ByteBuf buf = Unpooled.copyLong(new long[] { hash[0], hash[1] });
        try {
            final ByteBuf b = Base64.encode(buf);
            try {
                final String s = b.toString(CharsetUtil.UTF_8);
                return s.substring(0, s.length() - 2);
            }
            finally {
                b.release();
            }
        }
        finally {
            buf.release();
        }
    }
    
    static {
        KEY = new long[] { -7046029254386353131L, -892627106017720268L, 1189556596181725777L, -545944830069338475L };
    }
}
