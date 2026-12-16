// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util;

import java.nio.charset.CoderResult;
import java.nio.charset.CharacterCodingException;
import java.nio.ByteBuffer;
import io.netty.buffer.Unpooled;
import java.nio.charset.CharsetDecoder;
import io.netty.util.CharsetUtil;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import io.netty.buffer.ByteBuf;
import java.nio.CharBuffer;

public final class ByteBufUtils
{
    private static final char[] EMPTY_CHARS;
    private static final ThreadLocal<CharBuffer> CHAR_BUFFERS;
    
    private ByteBufUtils() {
    }
    
    public static byte[] byteBuf2Bytes(final ByteBuf buf) {
        final int readable = buf.readableBytes();
        final int readerIndex = buf.readerIndex();
        if (buf.hasArray()) {
            final byte[] array = buf.array();
            if (buf.arrayOffset() == 0 && readerIndex == 0 && array.length == readable) {
                return array;
            }
        }
        final byte[] array = new byte[readable];
        buf.getBytes(readerIndex, array);
        return array;
    }
    
    public static String byteBuf2String(final Charset charset, final ByteBuf buf) {
        return isUtf8OrUsAscii(charset) ? Utf8ByteBufCharsetDecoder.decodeUtf8(buf) : buf.toString(charset);
    }
    
    public static String byteBuf2String(final Charset charset, final ByteBuf... bufs) {
        return isUtf8OrUsAscii(charset) ? Utf8ByteBufCharsetDecoder.decodeUtf8(bufs) : byteBuf2String0(charset, bufs);
    }
    
    public static char[] byteBuf2Chars(final Charset charset, final ByteBuf buf) {
        return isUtf8OrUsAscii(charset) ? Utf8ByteBufCharsetDecoder.decodeUtf8Chars(buf) : decodeChars(buf, charset);
    }
    
    public static char[] byteBuf2Chars(final Charset charset, final ByteBuf... bufs) {
        return isUtf8OrUsAscii(charset) ? Utf8ByteBufCharsetDecoder.decodeUtf8Chars(bufs) : byteBuf2Chars0(charset, bufs);
    }
    
    private static boolean isUtf8OrUsAscii(final Charset charset) {
        return charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII);
    }
    
    private static char[] decodeChars(final ByteBuf src, final Charset charset) {
        final int readerIndex = src.readerIndex();
        final int len = src.readableBytes();
        if (len == 0) {
            return ByteBufUtils.EMPTY_CHARS;
        }
        final CharsetDecoder decoder = CharsetUtil.decoder(charset);
        final int maxLength = (int)(len * (double)decoder.maxCharsPerByte());
        CharBuffer dst = ByteBufUtils.CHAR_BUFFERS.get();
        if (dst.length() < maxLength) {
            dst = CharBuffer.allocate(maxLength);
            ByteBufUtils.CHAR_BUFFERS.set(dst);
        }
        else {
            dst.clear();
        }
        if (src.nioBufferCount() == 1) {
            decode(decoder, src.internalNioBuffer(readerIndex, len), dst);
        }
        else {
            final ByteBuf buffer = src.alloc().heapBuffer(len);
            try {
                buffer.writeBytes(src, readerIndex, len);
                decode(decoder, buffer.internalNioBuffer(buffer.readerIndex(), len), dst);
            }
            finally {
                buffer.release();
            }
        }
        dst.flip();
        return toCharArray(dst);
    }
    
    static String byteBuf2String0(final Charset charset, final ByteBuf... bufs) {
        if (bufs.length == 1) {
            return bufs[0].toString(charset);
        }
        final ByteBuf composite = composite(bufs);
        try {
            return composite.toString(charset);
        }
        finally {
            composite.release();
        }
    }
    
    static char[] byteBuf2Chars0(final Charset charset, final ByteBuf... bufs) {
        if (bufs.length == 1) {
            return decodeChars(bufs[0], charset);
        }
        final ByteBuf composite = composite(bufs);
        try {
            return decodeChars(composite, charset);
        }
        finally {
            composite.release();
        }
    }
    
    private static ByteBuf composite(final ByteBuf[] bufs) {
        for (final ByteBuf buf : bufs) {
            buf.retain();
        }
        return Unpooled.wrappedBuffer(bufs);
    }
    
    private static void decode(final CharsetDecoder decoder, final ByteBuffer src, final CharBuffer dst) {
        try {
            CoderResult cr = decoder.decode(src, dst, true);
            if (!cr.isUnderflow()) {
                cr.throwException();
            }
            cr = decoder.flush(dst);
            if (!cr.isUnderflow()) {
                cr.throwException();
            }
        }
        catch (final CharacterCodingException x) {
            throw new IllegalStateException(x);
        }
    }
    
    static char[] toCharArray(final CharBuffer charBuffer) {
        final char[] chars = new char[charBuffer.remaining()];
        charBuffer.get(chars);
        return chars;
    }
    
    static {
        EMPTY_CHARS = new char[0];
        CHAR_BUFFERS = ThreadLocal.withInitial(() -> CharBuffer.allocate(1024));
    }
}
