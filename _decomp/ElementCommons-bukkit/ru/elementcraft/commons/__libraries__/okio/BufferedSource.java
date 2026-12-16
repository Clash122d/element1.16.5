// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.InputStream;
import java.nio.charset.Charset;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.Metadata;
import java.nio.channels.ReadableByteChannel;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H'J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH&J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\nH&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\nH&J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0000H&J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&J(\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH&J \u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020\fH&J\b\u0010!\u001a\u00020\u001dH&J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\nH&J\b\u0010\"\u001a\u00020\u0010H&J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\nH&J\b\u0010#\u001a\u00020\nH&J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH&J\b\u0010&\u001a\u00020\nH&J\b\u0010'\u001a\u00020\u0019H&J\b\u0010(\u001a\u00020\u0019H&J\b\u0010)\u001a\u00020\nH&J\b\u0010*\u001a\u00020\nH&J\b\u0010+\u001a\u00020,H&J\b\u0010-\u001a\u00020,H&J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H&J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u00100\u001a\u000201H&J\b\u00102\u001a\u00020/H&J\u0010\u00102\u001a\u00020/2\u0006\u0010\u001a\u001a\u00020\nH&J\b\u00103\u001a\u00020\u0019H&J\n\u00104\u001a\u0004\u0018\u00010/H&J\b\u00105\u001a\u00020/H&J\u0010\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020\nH&J\u0010\u00107\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\nH&J\u0010\u00108\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\nH&J\u0010\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020;H&J\u0010\u0010<\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\nH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0004=\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006>\u00c0\u0006\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "Ljava/nio/channels/ReadableByteChannel;", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getBuffer", "()Lokio/Buffer;", "exhausted", "", "indexOf", "", "b", "", "fromIndex", "toIndex", "bytes", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "peek", "rangeEquals", "offset", "bytesOffset", "", "byteCount", "read", "sink", "", "readAll", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFully", "", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "", "charset", "Ljava/nio/charset/Charset;", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lru/elementcraft/commons/__libraries__/okio/Options;", "skip", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;", "ru.elementcraft.commons.__libraries__.okio" })
public interface BufferedSource extends Source, ReadableByteChannel
{
    @Deprecated(message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    Buffer buffer();
    
    @NotNull
    Buffer getBuffer();
    
    boolean exhausted() throws IOException;
    
    void require(final long p0) throws IOException;
    
    boolean request(final long p0) throws IOException;
    
    byte readByte() throws IOException;
    
    short readShort() throws IOException;
    
    short readShortLe() throws IOException;
    
    int readInt() throws IOException;
    
    int readIntLe() throws IOException;
    
    long readLong() throws IOException;
    
    long readLongLe() throws IOException;
    
    long readDecimalLong() throws IOException;
    
    long readHexadecimalUnsignedLong() throws IOException;
    
    void skip(final long p0) throws IOException;
    
    @NotNull
    ByteString readByteString() throws IOException;
    
    @NotNull
    ByteString readByteString(final long p0) throws IOException;
    
    int select(@NotNull final Options p0) throws IOException;
    
    @NotNull
    byte[] readByteArray() throws IOException;
    
    @NotNull
    byte[] readByteArray(final long p0) throws IOException;
    
    int read(@NotNull final byte[] p0) throws IOException;
    
    void readFully(@NotNull final byte[] p0) throws IOException;
    
    int read(@NotNull final byte[] p0, final int p1, final int p2) throws IOException;
    
    void readFully(@NotNull final Buffer p0, final long p1) throws IOException;
    
    long readAll(@NotNull final Sink p0) throws IOException;
    
    @NotNull
    String readUtf8() throws IOException;
    
    @NotNull
    String readUtf8(final long p0) throws IOException;
    
    @Nullable
    String readUtf8Line() throws IOException;
    
    @NotNull
    String readUtf8LineStrict() throws IOException;
    
    @NotNull
    String readUtf8LineStrict(final long p0) throws IOException;
    
    int readUtf8CodePoint() throws IOException;
    
    @NotNull
    String readString(@NotNull final Charset p0) throws IOException;
    
    @NotNull
    String readString(final long p0, @NotNull final Charset p1) throws IOException;
    
    long indexOf(final byte p0) throws IOException;
    
    long indexOf(final byte p0, final long p1) throws IOException;
    
    long indexOf(final byte p0, final long p1, final long p2) throws IOException;
    
    long indexOf(@NotNull final ByteString p0) throws IOException;
    
    long indexOf(@NotNull final ByteString p0, final long p1) throws IOException;
    
    long indexOfElement(@NotNull final ByteString p0) throws IOException;
    
    long indexOfElement(@NotNull final ByteString p0, final long p1) throws IOException;
    
    boolean rangeEquals(final long p0, @NotNull final ByteString p1) throws IOException;
    
    boolean rangeEquals(final long p0, @NotNull final ByteString p1, final int p2, final int p3) throws IOException;
    
    @NotNull
    BufferedSource peek();
    
    @NotNull
    InputStream inputStream();
}
