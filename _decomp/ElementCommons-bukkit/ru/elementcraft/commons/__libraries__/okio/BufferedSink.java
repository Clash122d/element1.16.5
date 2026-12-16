// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.Metadata;
import java.nio.channels.WritableByteChannel;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H'J\b\u0010\u0007\u001a\u00020\u0000H&J\b\u0010\b\u001a\u00020\u0000H&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH&J \u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H&J \u0010\r\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&J\u0018\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0015H&J\u0010\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0011H&J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0016H&J\u0010\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0016H&J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0011H&J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0011H&J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0016H&J\u0010\u0010!\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0016H&J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0011H&J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0011H&J\u0018\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H&J(\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H&J\u0010\u0010,\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'H&J \u0010,\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H&J\u0010\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0011H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0004/\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060\u00c0\u0006\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "Ljava/nio/channels/WritableByteChannel;", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getBuffer", "()Lokio/Buffer;", "emit", "emitCompleteSegments", "flush", "", "outputStream", "Ljava/io/OutputStream;", "write", "source", "", "offset", "", "byteCount", "byteString", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "", "writeAll", "writeByte", "b", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "", "charset", "Ljava/nio/charset/Charset;", "beginIndex", "endIndex", "writeUtf8", "writeUtf8CodePoint", "codePoint", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSink;", "ru.elementcraft.commons.__libraries__.okio" })
public interface BufferedSink extends Sink, WritableByteChannel
{
    @Deprecated(message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    Buffer buffer();
    
    @NotNull
    Buffer getBuffer();
    
    @NotNull
    BufferedSink write(@NotNull final ByteString p0) throws IOException;
    
    @NotNull
    BufferedSink write(@NotNull final ByteString p0, final int p1, final int p2) throws IOException;
    
    @NotNull
    BufferedSink write(@NotNull final byte[] p0) throws IOException;
    
    @NotNull
    BufferedSink write(@NotNull final byte[] p0, final int p1, final int p2) throws IOException;
    
    long writeAll(@NotNull final Source p0) throws IOException;
    
    @NotNull
    BufferedSink write(@NotNull final Source p0, final long p1) throws IOException;
    
    @NotNull
    BufferedSink writeUtf8(@NotNull final String p0) throws IOException;
    
    @NotNull
    BufferedSink writeUtf8(@NotNull final String p0, final int p1, final int p2) throws IOException;
    
    @NotNull
    BufferedSink writeUtf8CodePoint(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeString(@NotNull final String p0, @NotNull final Charset p1) throws IOException;
    
    @NotNull
    BufferedSink writeString(@NotNull final String p0, final int p1, final int p2, @NotNull final Charset p3) throws IOException;
    
    @NotNull
    BufferedSink writeByte(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeShort(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeShortLe(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeInt(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeIntLe(final int p0) throws IOException;
    
    @NotNull
    BufferedSink writeLong(final long p0) throws IOException;
    
    @NotNull
    BufferedSink writeLongLe(final long p0) throws IOException;
    
    @NotNull
    BufferedSink writeDecimalLong(final long p0) throws IOException;
    
    @NotNull
    BufferedSink writeHexadecimalUnsignedLong(final long p0) throws IOException;
    
    void flush() throws IOException;
    
    @NotNull
    BufferedSink emit() throws IOException;
    
    @NotNull
    BufferedSink emitCompleteSegments() throws IOException;
    
    @NotNull
    OutputStream outputStream();
}
