// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import ru.elementcraft.commons.__libraries__.okio.Timeout;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.ranges.IntProgression;
import java.util.List;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.logging.Level;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.Source;
import kotlin.jvm.internal.Intrinsics;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0003#$%B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010 \u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader;", "Ljava/io/Closeable;", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "client", "", "(Lokio/BufferedSource;Z)V", "continuation", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$ContinuationSource;", "hpackReader", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Hpack$Reader;", "close", "", "nextFrame", "requireSettings", "handler", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$Handler;", "readConnectionPreface", "readData", "length", "", "flags", "streamId", "readGoAway", "readHeaderBlock", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "padding", "readHeaders", "readPing", "readPriority", "readPushPromise", "readRstStream", "readSettings", "readWindowUpdate", "Companion", "ContinuationSource", "Handler", "okhttp" })
public final class Http2Reader implements Closeable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final BufferedSource source;
    private final boolean client;
    @NotNull
    private final ContinuationSource continuation;
    @NotNull
    private final Hpack.Reader hpackReader;
    @NotNull
    private static final Logger logger;
    
    public Http2Reader(@NotNull final BufferedSource source, final boolean client) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.client = client;
        this.continuation = new ContinuationSource(this.source);
        this.hpackReader = new Hpack.Reader(this.continuation, 4096, 0, 4, null);
    }
    
    public final void readConnectionPreface(@NotNull final Handler handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.client) {
            if (!this.nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
        }
        else {
            final ByteString connectionPreface = this.source.readByteString(Http2.CONNECTION_PREFACE.size());
            if (Http2Reader.logger.isLoggable(Level.FINE)) {
                Http2Reader.logger.fine(Util.format("<< CONNECTION " + connectionPreface.hex(), new Object[0]));
            }
            if (!Intrinsics.areEqual(Http2.CONNECTION_PREFACE, connectionPreface)) {
                throw new IOException("Expected a connection header but was " + connectionPreface.utf8());
            }
        }
    }
    
    public final boolean nextFrame(final boolean requireSettings, @NotNull final Handler handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.source.require(9L);
        }
        catch (final EOFException e) {
            return false;
        }
        final int length = Util.readMedium(this.source);
        if (length > 16384) {
            throw new IOException("FRAME_SIZE_ERROR: " + length);
        }
        final int type = Util.and(this.source.readByte(), 255);
        final int flags = Util.and(this.source.readByte(), 255);
        final int streamId = this.source.readInt() & Integer.MAX_VALUE;
        if (Http2Reader.logger.isLoggable(Level.FINE)) {
            Http2Reader.logger.fine(Http2.INSTANCE.frameLog(true, streamId, length, type, flags));
        }
        if (requireSettings && type != 4) {
            throw new IOException("Expected a SETTINGS frame but was " + Http2.INSTANCE.formattedType$okhttp(type));
        }
        switch (type) {
            case 0: {
                this.readData(handler, length, flags, streamId);
                break;
            }
            case 1: {
                this.readHeaders(handler, length, flags, streamId);
                break;
            }
            case 2: {
                this.readPriority(handler, length, flags, streamId);
                break;
            }
            case 3: {
                this.readRstStream(handler, length, flags, streamId);
                break;
            }
            case 4: {
                this.readSettings(handler, length, flags, streamId);
                break;
            }
            case 5: {
                this.readPushPromise(handler, length, flags, streamId);
                break;
            }
            case 6: {
                this.readPing(handler, length, flags, streamId);
                break;
            }
            case 7: {
                this.readGoAway(handler, length, flags, streamId);
                break;
            }
            case 8: {
                this.readWindowUpdate(handler, length, flags, streamId);
                break;
            }
            default: {
                this.source.skip(length);
                break;
            }
        }
        return true;
    }
    
    private final void readHeaders(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        final boolean endStream = (flags & 0x1) != 0x0;
        final int padding = ((flags & 0x8) != 0x0) ? Util.and(this.source.readByte(), 255) : 0;
        int headerBlockLength = length;
        if ((flags & 0x20) != 0x0) {
            this.readPriority(handler, streamId);
            headerBlockLength -= 5;
        }
        headerBlockLength = Http2Reader.Companion.lengthWithoutPadding(headerBlockLength, flags, padding);
        final List headerBlock = this.readHeaderBlock(headerBlockLength, padding, flags, streamId);
        handler.headers(endStream, streamId, -1, headerBlock);
    }
    
    private final List<Header> readHeaderBlock(final int length, final int padding, final int flags, final int streamId) throws IOException {
        this.continuation.setLeft(length);
        this.continuation.setLength(this.continuation.getLeft());
        this.continuation.setPadding(padding);
        this.continuation.setFlags(flags);
        this.continuation.setStreamId(streamId);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }
    
    private final void readData(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        final boolean inFinished = (flags & 0x1) != 0x0;
        final boolean gzipped = (flags & 0x20) != 0x0;
        if (gzipped) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        final int padding = ((flags & 0x8) != 0x0) ? Util.and(this.source.readByte(), 255) : 0;
        final int dataLength = Http2Reader.Companion.lengthWithoutPadding(length, flags, padding);
        handler.data(inFinished, streamId, this.source, dataLength);
        this.source.skip(padding);
    }
    
    private final void readPriority(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (length != 5) {
            throw new IOException("TYPE_PRIORITY length: " + length + " != 5");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        this.readPriority(handler, streamId);
    }
    
    private final void readPriority(final Handler handler, final int streamId) throws IOException {
        final int w1 = this.source.readInt();
        final boolean exclusive = (w1 & Integer.MIN_VALUE) != 0x0;
        final int streamDependency = w1 & Integer.MAX_VALUE;
        final int weight = Util.and(this.source.readByte(), 255) + 1;
        handler.priority(streamId, streamDependency, weight, exclusive);
    }
    
    private final void readRstStream(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + length + " != 4");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        final int errorCodeInt = this.source.readInt();
        final ErrorCode fromHttp2 = ErrorCode.Companion.fromHttp2(errorCodeInt);
        if (fromHttp2 == null) {
            throw new IOException("TYPE_RST_STREAM unexpected error code: " + errorCodeInt);
        }
        final ErrorCode errorCode = fromHttp2;
        handler.rstStream(streamId, errorCode);
    }
    
    private final void readSettings(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (streamId != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((flags & 0x1) != 0x0) {
            if (length != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.ackSettings();
        }
        else {
            if (length % 6 != 0) {
                throw new IOException("TYPE_SETTINGS length % 6 != 0: " + length);
            }
            final Settings settings = new Settings();
            final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, length), 6);
            int i = step.getFirst();
            final int last = step.getLast();
            final int step2 = step.getStep();
            if ((step2 > 0 && i <= last) || (step2 < 0 && last <= i)) {
                while (true) {
                    int id = Util.and(this.source.readShort(), 65535);
                    final int value = this.source.readInt();
                    switch (id) {
                        case 2: {
                            if (value != 0 && value != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            break;
                        }
                        case 3: {
                            id = 4;
                            break;
                        }
                        case 4: {
                            id = 7;
                            if (value < 0) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                            }
                            break;
                        }
                        case 5: {
                            if (value < 16384 || value > 16777215) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + value);
                            }
                            break;
                        }
                    }
                    settings.set(id, value);
                    if (i == last) {
                        break;
                    }
                    i += step2;
                }
            }
            handler.settings(false, settings);
        }
    }
    
    private final void readPushPromise(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        final int padding = ((flags & 0x8) != 0x0) ? Util.and(this.source.readByte(), 255) : 0;
        final int promisedStreamId = this.source.readInt() & Integer.MAX_VALUE;
        final int headerBlockLength = Http2Reader.Companion.lengthWithoutPadding(length - 4, flags, padding);
        final List headerBlock = this.readHeaderBlock(headerBlockLength, padding, flags, streamId);
        handler.pushPromise(streamId, promisedStreamId, headerBlock);
    }
    
    private final void readPing(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (length != 8) {
            throw new IOException("TYPE_PING length != 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        final int payload1 = this.source.readInt();
        final int payload2 = this.source.readInt();
        final boolean ack = (flags & 0x1) != 0x0;
        handler.ping(ack, payload1, payload2);
    }
    
    private final void readGoAway(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (length < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        final int lastStreamId = this.source.readInt();
        final int errorCodeInt = this.source.readInt();
        final int opaqueDataLength = length - 8;
        final ErrorCode fromHttp2 = ErrorCode.Companion.fromHttp2(errorCodeInt);
        if (fromHttp2 == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + errorCodeInt);
        }
        final ErrorCode errorCode = fromHttp2;
        ByteString debugData = ByteString.EMPTY;
        if (opaqueDataLength > 0) {
            debugData = this.source.readByteString(opaqueDataLength);
        }
        handler.goAway(lastStreamId, errorCode, debugData);
    }
    
    private final void readWindowUpdate(final Handler handler, final int length, final int flags, final int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + length);
        }
        final long increment = Util.and(this.source.readInt(), 2147483647L);
        if (increment == 0L) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.windowUpdate(streamId, increment);
    }
    
    @Override
    public void close() throws IOException {
        this.source.close();
    }
    
    public static final /* synthetic */ Logger access$getLogger$cp() {
        return Http2Reader.logger;
    }
    
    static {
        Companion = new Companion(null);
        final Logger logger2 = Logger.getLogger(Http2.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger2, "getLogger(Http2::class.java.name)");
        logger = logger2;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006!" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$ContinuationSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "(Lokio/BufferedSource;)V", "flags", "", "getFlags", "()I", "setFlags", "(I)V", "left", "getLeft", "setLeft", "length", "getLength", "setLength", "padding", "getPadding", "setPadding", "streamId", "getStreamId", "setStreamId", "close", "", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "readContinuationHeader", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "okhttp" })
    public static final class ContinuationSource implements Source
    {
        @NotNull
        private final BufferedSource source;
        private int length;
        private int flags;
        private int streamId;
        private int left;
        private int padding;
        
        public ContinuationSource(@NotNull final BufferedSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
        }
        
        public final int getLength() {
            return this.length;
        }
        
        public final void setLength(final int <set-?>) {
            this.length = <set-?>;
        }
        
        public final int getFlags() {
            return this.flags;
        }
        
        public final void setFlags(final int <set-?>) {
            this.flags = <set-?>;
        }
        
        public final int getStreamId() {
            return this.streamId;
        }
        
        public final void setStreamId(final int <set-?>) {
            this.streamId = <set-?>;
        }
        
        public final int getLeft() {
            return this.left;
        }
        
        public final void setLeft(final int <set-?>) {
            this.left = <set-?>;
        }
        
        public final int getPadding() {
            return this.padding;
        }
        
        public final void setPadding(final int <set-?>) {
            this.padding = <set-?>;
        }
        
        @Override
        public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            while (this.left == 0) {
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 0x4) != 0x0) {
                    return -1L;
                }
                this.readContinuationHeader();
            }
            final long read = this.source.read(sink, Math.min(byteCount, this.left));
            if (read == -1L) {
                return -1L;
            }
            this.left -= (int)read;
            return read;
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return this.source.timeout();
        }
        
        @Override
        public void close() throws IOException {
        }
        
        private final void readContinuationHeader() throws IOException {
            final int previousStreamId = this.streamId;
            this.left = Util.readMedium(this.source);
            this.length = this.left;
            final int type = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            if (Http2Reader.Companion.getLogger().isLoggable(Level.FINE)) {
                Http2Reader.Companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, type, this.flags));
            }
            this.streamId = (this.source.readInt() & Integer.MAX_VALUE);
            if (type != 9) {
                throw new IOException(type + " != TYPE_CONTINUATION");
            }
            if (this.streamId != previousStreamId) {
                throw new IOException("TYPE_CONTINUATION streamId changed");
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$Companion;", "", "()V", "logger", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "lengthWithoutPadding", "", "length", "flags", "padding", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Logger getLogger() {
            return Http2Reader.access$getLogger$cp();
        }
        
        public final int lengthWithoutPadding(final int length, final int flags, final int padding) throws IOException {
            int result = length;
            if ((flags & 0x8) != 0x0) {
                --result;
            }
            if (padding > result) {
                throw new IOException("PROTOCOL_ERROR padding " + padding + " > remaining length " + result);
            }
            result -= padding;
            return result;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J8\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH&J.\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H&J(\u0010#\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0011H&J&\u0010'\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\u0018\u0010*\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020-H&J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u000eH&¨\u00060" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$Handler;", "", "ackSettings", "", "alternateService", "streamId", "", "origin", "", "protocol", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "host", "port", "maxAge", "", "data", "inFinished", "", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "settings", "clearPrevious", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "windowUpdate", "windowSizeIncrement", "okhttp" })
    public interface Handler
    {
        void data(final boolean p0, final int p1, @NotNull final BufferedSource p2, final int p3) throws IOException;
        
        void headers(final boolean p0, final int p1, final int p2, @NotNull final List<Header> p3);
        
        void rstStream(final int p0, @NotNull final ErrorCode p1);
        
        void settings(final boolean p0, @NotNull final Settings p1);
        
        void ackSettings();
        
        void ping(final boolean p0, final int p1, final int p2);
        
        void goAway(final int p0, @NotNull final ErrorCode p1, @NotNull final ByteString p2);
        
        void windowUpdate(final int p0, final long p1);
        
        void priority(final int p0, final int p1, final int p2, final boolean p3);
        
        void pushPromise(final int p0, final int p1, @NotNull final List<Header> p2) throws IOException;
        
        void alternateService(final int p0, @NotNull final String p1, @NotNull final ByteString p2, @NotNull final String p3, final int p4, final long p5);
    }
}
