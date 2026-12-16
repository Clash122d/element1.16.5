// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util;

import java.util.function.Supplier;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import io.netty.buffer.ByteBuf;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;

public class Utf8ByteBufCharsetDecoder
{
    private static final int INITIAL_CHAR_BUFFER_SIZE = 1024;
    private static final int UTF_8_MAX_BYTES_PER_CHAR = 4;
    private static final char INVALID_CHAR_REPLACEMENT = '\ufffd';
    private static final ThreadLocal<Utf8ByteBufCharsetDecoder> POOL;
    private final CharsetDecoder decoder;
    protected CharBuffer charBuffer;
    private ByteBuffer splitCharBuffer;
    private int totalSize;
    private int totalNioBuffers;
    private boolean withoutArray;
    
    public Utf8ByteBufCharsetDecoder() {
        this.decoder = configureReplaceCodingErrorActions(StandardCharsets.UTF_8.newDecoder());
        this.charBuffer = this.allocateCharBuffer(1024);
        this.splitCharBuffer = ByteBuffer.allocate(4);
        this.totalSize = 0;
        this.totalNioBuffers = 0;
        this.withoutArray = false;
    }
    
    private static Utf8ByteBufCharsetDecoder pooledDecoder() {
        final Utf8ByteBufCharsetDecoder decoder = Utf8ByteBufCharsetDecoder.POOL.get();
        decoder.reset();
        return decoder;
    }
    
    public static String decodeUtf8(final ByteBuf buf) {
        return pooledDecoder().decode(buf);
    }
    
    public static String decodeUtf8(final ByteBuf... bufs) {
        return pooledDecoder().decode(bufs);
    }
    
    public static char[] decodeUtf8Chars(final ByteBuf buf) {
        return pooledDecoder().decodeChars(buf);
    }
    
    public static char[] decodeUtf8Chars(final ByteBuf... bufs) {
        return pooledDecoder().decodeChars(bufs);
    }
    
    private static CharsetDecoder configureReplaceCodingErrorActions(final CharsetDecoder decoder) {
        return decoder.onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
    }
    
    private static int moreThanOneByteCharSize(final byte firstByte) {
        if (firstByte >> 5 == -2 && (firstByte & 0x1E) != 0x0) {
            return 2;
        }
        if (firstByte >> 4 == -2) {
            return 3;
        }
        if (firstByte >> 3 == -2) {
            return 4;
        }
        return -1;
    }
    
    private static boolean isContinuation(final byte b) {
        return b >> 6 == -2;
    }
    
    protected CharBuffer allocateCharBuffer(final int l) {
        return CharBuffer.allocate(l);
    }
    
    protected void ensureCapacity(final int l) {
        if (this.charBuffer.position() == 0) {
            if (this.charBuffer.capacity() < l) {
                this.charBuffer = this.allocateCharBuffer(l);
            }
        }
        else if (this.charBuffer.remaining() < l) {
            final CharBuffer newCharBuffer = this.allocateCharBuffer(this.charBuffer.position() + l);
            this.charBuffer.flip();
            newCharBuffer.put(this.charBuffer);
            this.charBuffer = newCharBuffer;
        }
    }
    
    public void reset() {
        configureReplaceCodingErrorActions(this.decoder.reset());
        this.charBuffer.clear();
        this.splitCharBuffer.clear();
        this.totalSize = 0;
        this.totalNioBuffers = 0;
        this.withoutArray = false;
    }
    
    private boolean stashContinuationBytes(final ByteBuffer nioBuffer, final int missingBytes) {
        for (int i = 0; i < missingBytes; ++i) {
            final byte b = nioBuffer.get();
            if (!isContinuation(b)) {
                nioBuffer.position();
                this.charBuffer.append('\ufffd');
                this.splitCharBuffer.clear();
                return false;
            }
            this.splitCharBuffer.put(b);
        }
        return true;
    }
    
    private void handlePendingSplitCharBuffer(final ByteBuffer nioBuffer, final boolean endOfInput) {
        final int charSize = moreThanOneByteCharSize(this.splitCharBuffer.get(0));
        if (charSize > 0) {
            final int missingBytes = charSize - this.splitCharBuffer.position();
            if (nioBuffer.remaining() < missingBytes) {
                if (endOfInput) {
                    this.charBuffer.append('\ufffd');
                }
                else {
                    this.stashContinuationBytes(nioBuffer, nioBuffer.remaining());
                }
            }
            else if (this.stashContinuationBytes(nioBuffer, missingBytes)) {
                this.splitCharBuffer.flip();
                this.decoder.decode(this.splitCharBuffer, this.charBuffer, endOfInput && !nioBuffer.hasRemaining());
                this.splitCharBuffer.clear();
            }
        }
        else {
            this.charBuffer.append('\ufffd');
            this.splitCharBuffer.clear();
        }
    }
    
    protected void decodePartial(final ByteBuffer nioBuffer, final boolean endOfInput) {
        if (this.splitCharBuffer.position() > 0 && nioBuffer.hasRemaining()) {
            this.handlePendingSplitCharBuffer(nioBuffer, endOfInput);
        }
        if (nioBuffer.hasRemaining()) {
            final CoderResult res = this.decoder.decode(nioBuffer, this.charBuffer, endOfInput);
            if (res.isUnderflow() && nioBuffer.remaining() > 0) {
                this.splitCharBuffer.put(nioBuffer);
            }
        }
    }
    
    private void decode(final ByteBuffer[] nioBuffers) {
        for (int count = nioBuffers.length, i = 0; i < count; ++i) {
            this.decodePartial(nioBuffers[i].duplicate(), i == count - 1);
        }
    }
    
    private void decodeSingleNioBuffer(final ByteBuffer nioBuffer) {
        this.decoder.decode(nioBuffer, this.charBuffer, true);
    }
    
    public String decode(final ByteBuf buf) {
        if (buf.isDirect()) {
            return buf.toString(StandardCharsets.UTF_8);
        }
        this.decodeHeap0(buf);
        return this.charBuffer.toString();
    }
    
    public char[] decodeChars(final ByteBuf buf) {
        if (buf.isDirect()) {
            return buf.toString(StandardCharsets.UTF_8).toCharArray();
        }
        this.decodeHeap0(buf);
        return ByteBufUtils.toCharArray(this.charBuffer);
    }
    
    public String decode(final ByteBuf... bufs) {
        if (bufs.length == 1) {
            return this.decode(bufs[0]);
        }
        this.inspectByteBufs(bufs);
        if (this.withoutArray) {
            return ByteBufUtils.byteBuf2String0(StandardCharsets.UTF_8, bufs);
        }
        this.decodeHeap0(bufs);
        return this.charBuffer.toString();
    }
    
    public char[] decodeChars(final ByteBuf... bufs) {
        if (bufs.length == 1) {
            return this.decodeChars(bufs[0]);
        }
        this.inspectByteBufs(bufs);
        if (this.withoutArray) {
            return ByteBufUtils.byteBuf2Chars0(StandardCharsets.UTF_8, bufs);
        }
        this.decodeHeap0(bufs);
        return ByteBufUtils.toCharArray(this.charBuffer);
    }
    
    private void decodeHeap0(final ByteBuf buf) {
        final int length = buf.readableBytes();
        this.ensureCapacity(length);
        if (buf.nioBufferCount() == 1) {
            this.decodeSingleNioBuffer(buf.internalNioBuffer(buf.readerIndex(), length).duplicate());
        }
        else {
            this.decode(buf.nioBuffers());
        }
        this.charBuffer.flip();
    }
    
    private void decodeHeap0(final ByteBuf[] bufs) {
        final ByteBuffer[] nioBuffers = new ByteBuffer[this.totalNioBuffers];
        int i = 0;
        for (final ByteBuf buf : bufs) {
            for (final ByteBuffer nioBuffer : buf.nioBuffers()) {
                nioBuffers[i++] = nioBuffer;
            }
        }
        this.ensureCapacity(this.totalSize);
        this.decode(nioBuffers);
        this.charBuffer.flip();
    }
    
    private void inspectByteBufs(final ByteBuf[] bufs) {
        for (final ByteBuf buf : bufs) {
            if (!buf.hasArray()) {
                this.withoutArray = true;
                break;
            }
            this.totalSize += buf.readableBytes();
            this.totalNioBuffers += buf.nioBufferCount();
        }
    }
    
    static {
        POOL = ThreadLocal.withInitial((Supplier<? extends Utf8ByteBufCharsetDecoder>)Utf8ByteBufCharsetDecoder::new);
    }
}
