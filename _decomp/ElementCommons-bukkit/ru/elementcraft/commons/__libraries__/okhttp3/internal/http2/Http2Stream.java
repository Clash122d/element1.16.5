// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import java.net.SocketTimeoutException;
import ru.elementcraft.commons.__libraries__.okio.AsyncTimeout;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.io.InterruptedIOException;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okio.Timeout;
import kotlin.Unit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import java.io.IOException;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import java.util.ArrayDeque;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0004_`abB1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020#J\r\u0010C\u001a\u00020AH\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020AH\u0000¢\u0006\u0002\bFJ\u0018\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001a\u0010I\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010J\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020\nJ\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020PJ\u0006\u0010,\u001a\u00020QJ\u0016\u0010R\u001a\u00020A2\u0006\u00104\u001a\u00020S2\u0006\u0010T\u001a\u00020\u0003J\u0016\u0010U\u001a\u00020A2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010W\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\r\u0010X\u001a\u00020AH\u0000¢\u0006\u0002\bYJ$\u0010Z\u001a\u00020A2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020QR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u0018\u0010,\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u00100\u001a\u000601R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u00104\u001a\u000605R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R$\u00108\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010&\"\u0004\b:\u0010(R$\u0010;\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010&\"\u0004\b=\u0010(R\u0018\u0010>\u001a\u00060-R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/¨\u0006c" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;", "", "id", "", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "outFinished", "", "inFinished", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "(ILokhttp3/internal/http2/Http2Connection;ZZLokhttp3/Headers;)V", "getConnection", "()Lokhttp3/internal/http2/Http2Connection;", "errorCode", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "getErrorCode$okhttp", "()Lokhttp3/internal/http2/ErrorCode;", "setErrorCode$okhttp", "(Lokhttp3/internal/http2/ErrorCode;)V", "errorException", "Ljava/io/IOException;", "getErrorException$okhttp", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "hasResponseHeaders", "headersQueue", "Ljava/util/ArrayDeque;", "getId", "()I", "isLocallyInitiated", "()Z", "isOpen", "<set-?>", "", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "setReadBytesAcknowledged$okhttp", "(J)V", "readBytesTotal", "getReadBytesTotal", "setReadBytesTotal$okhttp", "readTimeout", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$StreamTimeout;", "getReadTimeout$okhttp", "()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "sink", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$FramingSink;", "getSink$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSink;", "source", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$FramingSource;", "getSource$okhttp", "()Lokhttp3/internal/http2/Http2Stream$FramingSource;", "writeBytesMaximum", "getWriteBytesMaximum", "setWriteBytesMaximum$okhttp", "writeBytesTotal", "getWriteBytesTotal", "setWriteBytesTotal$okhttp", "writeTimeout", "getWriteTimeout$okhttp", "addBytesToWriteWindow", "", "delta", "cancelStreamIfNecessary", "cancelStreamIfNecessary$okhttp", "checkOutNotClosed", "checkOutNotClosed$okhttp", "close", "rstStatusCode", "closeInternal", "closeLater", "enqueueTrailers", "trailers", "getSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "getSource", "Lru/elementcraft/commons/__libraries__/okio/Source;", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "receiveData", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "length", "receiveHeaders", "receiveRstStream", "takeHeaders", "waitForIo", "waitForIo$okhttp", "writeHeaders", "responseHeaders", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "flushHeaders", "Companion", "FramingSink", "FramingSource", "StreamTimeout", "okhttp" })
@SourceDebugExtension({ "SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n1#2:689\n615#3,4:690\n615#3,4:694\n563#3:698\n615#3,4:699\n615#3,4:703\n563#3:707\n563#3:708\n615#3,4:709\n563#3:713\n557#3:714\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream\n*L\n176#1:690,4\n255#1:694,4\n263#1:698\n274#1:699,4\n281#1:703,4\n295#1:707\n305#1:708\n491#1:709,4\n637#1:713\n657#1:714\n*E\n" })
public final class Http2Stream
{
    @NotNull
    public static final Companion Companion;
    private final int id;
    @NotNull
    private final Http2Connection connection;
    private long readBytesTotal;
    private long readBytesAcknowledged;
    private long writeBytesTotal;
    private long writeBytesMaximum;
    @NotNull
    private final ArrayDeque<Headers> headersQueue;
    private boolean hasResponseHeaders;
    @NotNull
    private final FramingSource source;
    @NotNull
    private final FramingSink sink;
    @NotNull
    private final StreamTimeout readTimeout;
    @NotNull
    private final StreamTimeout writeTimeout;
    @Nullable
    private ErrorCode errorCode;
    @Nullable
    private IOException errorException;
    public static final long EMIT_BUFFER_SIZE = 16384L;
    
    public Http2Stream(final int id, @NotNull final Http2Connection connection, final boolean outFinished, final boolean inFinished, @Nullable final Headers headers) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.id = id;
        this.connection = connection;
        this.writeBytesMaximum = this.connection.getPeerSettings().getInitialWindowSize();
        this.headersQueue = new ArrayDeque<Headers>();
        this.source = new FramingSource(this.connection.getOkHttpSettings().getInitialWindowSize(), inFinished);
        this.sink = new FramingSink(outFinished);
        this.readTimeout = new StreamTimeout();
        this.writeTimeout = new StreamTimeout();
        if (headers != null) {
            if (this.isLocallyInitiated()) {
                final int n = 0;
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            this.headersQueue.add(headers);
        }
        else if (!this.isLocallyInitiated()) {
            final int n2 = 0;
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }
    
    public final int getId() {
        return this.id;
    }
    
    @NotNull
    public final Http2Connection getConnection() {
        return this.connection;
    }
    
    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }
    
    public final void setReadBytesTotal$okhttp(final long <set-?>) {
        this.readBytesTotal = <set-?>;
    }
    
    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }
    
    public final void setReadBytesAcknowledged$okhttp(final long <set-?>) {
        this.readBytesAcknowledged = <set-?>;
    }
    
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }
    
    public final void setWriteBytesTotal$okhttp(final long <set-?>) {
        this.writeBytesTotal = <set-?>;
    }
    
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }
    
    public final void setWriteBytesMaximum$okhttp(final long <set-?>) {
        this.writeBytesMaximum = <set-?>;
    }
    
    @NotNull
    public final FramingSource getSource$okhttp() {
        return this.source;
    }
    
    @NotNull
    public final FramingSink getSink$okhttp() {
        return this.sink;
    }
    
    @NotNull
    public final StreamTimeout getReadTimeout$okhttp() {
        return this.readTimeout;
    }
    
    @NotNull
    public final StreamTimeout getWriteTimeout$okhttp() {
        return this.writeTimeout;
    }
    
    @Nullable
    public final synchronized ErrorCode getErrorCode$okhttp() {
        return this.errorCode;
    }
    
    public final void setErrorCode$okhttp(@Nullable final ErrorCode <set-?>) {
        this.errorCode = <set-?>;
    }
    
    @Nullable
    public final IOException getErrorException$okhttp() {
        return this.errorException;
    }
    
    public final void setErrorException$okhttp(@Nullable final IOException <set-?>) {
        this.errorException = <set-?>;
    }
    
    public final synchronized boolean isOpen() {
        return this.errorCode == null && ((!this.source.getFinished$okhttp() && !this.source.getClosed$okhttp()) || (!this.sink.getFinished() && !this.sink.getClosed()) || !this.hasResponseHeaders);
    }
    
    public final boolean isLocallyInitiated() {
        final boolean streamIsClient = (this.id & 0x1) == 0x1;
        return this.connection.getClient$okhttp() == streamIsClient;
    }
    
    @NotNull
    public final synchronized Headers takeHeaders() throws IOException {
        this.readTimeout.enter();
        try {
            while (this.headersQueue.isEmpty() && this.errorCode == null) {
                this.waitForIo$okhttp();
            }
        }
        finally {
            this.readTimeout.exitAndThrowIfTimedOut();
        }
        if (!this.headersQueue.isEmpty()) {
            final Headers removeFirst = this.headersQueue.removeFirst();
            Intrinsics.checkNotNullExpressionValue(removeFirst, "headersQueue.removeFirst()");
            return removeFirst;
        }
        final IOException errorException = this.errorException;
        Throwable t;
        if (errorException != null) {
            t = errorException;
        }
        else {
            final ErrorCode errorCode = this.errorCode;
            Intrinsics.checkNotNull(errorCode);
            t = new StreamResetException(errorCode);
        }
        throw t;
    }
    
    @NotNull
    public final synchronized Headers trailers() throws IOException {
        if (this.source.getFinished$okhttp() && this.source.getReceiveBuffer().exhausted() && this.source.getReadBuffer().exhausted()) {
            Headers headers;
            if ((headers = this.source.getTrailers()) == null) {
                headers = Util.EMPTY_HEADERS;
            }
            return headers;
        }
        if (this.errorCode != null) {
            final IOException errorException = this.errorException;
            Throwable t;
            if (errorException != null) {
                t = errorException;
            }
            else {
                final ErrorCode errorCode = this.errorCode;
                Intrinsics.checkNotNull(errorCode);
                t = new StreamResetException(errorCode);
            }
            throw t;
        }
        throw new IllegalStateException("too early; can't read the trailers yet");
    }
    
    public final void writeHeaders(@NotNull final List<Header> responseHeaders, final boolean outFinished, final boolean flushHeaders) throws IOException {
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        boolean flushHeaders2 = false;
        flushHeaders2 = flushHeaders;
        synchronized (this) {
            final int n = 0;
            this.hasResponseHeaders = true;
            if (outFinished) {
                this.sink.setFinished(true);
            }
            final Unit instance = Unit.INSTANCE;
        }
        if (!flushHeaders2) {
            synchronized (this.connection) {
                final int n2 = 0;
                flushHeaders2 = (this.connection.getWriteBytesTotal() >= this.connection.getWriteBytesMaximum());
                final Unit instance2 = Unit.INSTANCE;
            }
        }
        this.connection.writeHeaders$okhttp(this.id, outFinished, responseHeaders);
        if (flushHeaders2) {
            this.connection.flush();
        }
    }
    
    public final void enqueueTrailers(@NotNull final Headers trailers) {
        Intrinsics.checkNotNullParameter(trailers, "trailers");
        synchronized (this) {
            final int n = 0;
            if (this.sink.getFinished()) {
                final int n2 = 0;
                throw new IllegalStateException("already finished".toString());
            }
            if (trailers.size() == 0) {
                final int n3 = 0;
                throw new IllegalArgumentException("trailers.size() == 0".toString());
            }
            this.sink.setTrailers(trailers);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @NotNull
    public final Timeout readTimeout() {
        return this.readTimeout;
    }
    
    @NotNull
    public final Timeout writeTimeout() {
        return this.writeTimeout;
    }
    
    @NotNull
    public final Source getSource() {
        return this.source;
    }
    
    @NotNull
    public final Sink getSink() {
        synchronized (this) {
            final int n = 0;
            if (!this.hasResponseHeaders && !this.isLocallyInitiated()) {
                final int n2 = 0;
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        return this.sink;
    }
    
    public final void close(@NotNull final ErrorCode rstStatusCode, @Nullable final IOException errorException) throws IOException {
        Intrinsics.checkNotNullParameter(rstStatusCode, "rstStatusCode");
        if (!this.closeInternal(rstStatusCode, errorException)) {
            return;
        }
        this.connection.writeSynReset$okhttp(this.id, rstStatusCode);
    }
    
    public final void closeLater(@NotNull final ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (!this.closeInternal(errorCode, null)) {
            return;
        }
        this.connection.writeSynResetLater$okhttp(this.id, errorCode);
    }
    
    private final boolean closeInternal(final ErrorCode errorCode, final IOException errorException) {
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        synchronized (this) {
            final int n = 0;
            if (this.errorCode != null) {
                return false;
            }
            this.errorCode = errorCode;
            this.errorException = errorException;
            final Object $this$notifyAll$iv = this;
            final int $i$f$notifyAll = 0;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            this.notifyAll();
            if (this.source.getFinished$okhttp() && this.sink.getFinished()) {
                return false;
            }
            final Unit instance = Unit.INSTANCE;
        }
        this.connection.removeStream$okhttp(this.id);
        return true;
    }
    
    public final void receiveData(@NotNull final BufferedSource source, final int length) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        this.source.receive$okhttp(source, length);
    }
    
    public final void receiveHeaders(@NotNull final Headers headers, final boolean inFinished) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        boolean open = false;
        synchronized (this) {
            final int n = 0;
            if (!this.hasResponseHeaders || !inFinished) {
                this.hasResponseHeaders = true;
                this.headersQueue.add(headers);
            }
            else {
                this.source.setTrailers(headers);
            }
            if (inFinished) {
                this.source.setFinished$okhttp(true);
            }
            open = this.isOpen();
            final Object $this$notifyAll$iv = this;
            final int $i$f$notifyAll = 0;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            this.notifyAll();
            final Unit instance = Unit.INSTANCE;
        }
        if (!open) {
            this.connection.removeStream$okhttp(this.id);
        }
    }
    
    public final synchronized void receiveRstStream(@NotNull final ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            final Object $this$notifyAll$iv = this;
            final int $i$f$notifyAll = 0;
            Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
            $this$notifyAll$iv.notifyAll();
        }
    }
    
    public final void cancelStreamIfNecessary$okhttp() throws IOException {
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        boolean open = false;
        boolean cancel = false;
        synchronized (this) {
            final int n = 0;
            cancel = (!this.source.getFinished$okhttp() && this.source.getClosed$okhttp() && (this.sink.getFinished() || this.sink.getClosed()));
            open = this.isOpen();
            final Unit instance = Unit.INSTANCE;
        }
        if (cancel) {
            this.close(ErrorCode.CANCEL, null);
        }
        else if (!open) {
            this.connection.removeStream$okhttp(this.id);
        }
    }
    
    public final void addBytesToWriteWindow(final long delta) {
        this.writeBytesMaximum += delta;
        if (delta > 0L) {
            final Object $this$notifyAll$iv = this;
            final int $i$f$notifyAll = 0;
            Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
            $this$notifyAll$iv.notifyAll();
        }
    }
    
    public final void checkOutNotClosed$okhttp() throws IOException {
        if (this.sink.getClosed()) {
            throw new IOException("stream closed");
        }
        if (this.sink.getFinished()) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            final IOException errorException = this.errorException;
            Throwable t;
            if (errorException != null) {
                t = errorException;
            }
            else {
                final ErrorCode errorCode = this.errorCode;
                Intrinsics.checkNotNull(errorCode);
                t = new StreamResetException(errorCode);
            }
            throw t;
        }
    }
    
    public final void waitForIo$okhttp() throws InterruptedIOException {
        try {
            final Object $this$wait$iv = this;
            final int $i$f$wait = 0;
            Intrinsics.checkNotNull($this$wait$iv, "null cannot be cast to non-null type java.lang.Object");
            $this$wait$iv.wait();
        }
        catch (final InterruptedException _) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$FramingSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "maxByteCount", "", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;JZ)V", "closed", "getClosed$okhttp", "()Z", "setClosed$okhttp", "(Z)V", "getFinished$okhttp", "setFinished$okhttp", "readBuffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getReadBuffer", "()Lokio/Buffer;", "receiveBuffer", "getReceiveBuffer", "trailers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "read", "sink", "byteCount", "receive", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "receive$okhttp", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "updateConnectionFlowControl", "okhttp" })
    @SourceDebugExtension({ "SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n1#2:689\n615#3,4:690\n615#3,4:694\n563#3:698\n563#3:699\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSource\n*L\n407#1:690,4\n418#1:694,4\n458#1:698\n480#1:699\n*E\n" })
    public final class FramingSource implements Source
    {
        private final long maxByteCount;
        private boolean finished;
        @NotNull
        private final Buffer receiveBuffer;
        @NotNull
        private final Buffer readBuffer;
        @Nullable
        private Headers trailers;
        private boolean closed;
        
        public FramingSource(final long maxByteCount, final boolean finished) {
            this.maxByteCount = maxByteCount;
            this.finished = finished;
            this.receiveBuffer = new Buffer();
            this.readBuffer = new Buffer();
        }
        
        public final boolean getFinished$okhttp() {
            return this.finished;
        }
        
        public final void setFinished$okhttp(final boolean <set-?>) {
            this.finished = <set-?>;
        }
        
        @NotNull
        public final Buffer getReceiveBuffer() {
            return this.receiveBuffer;
        }
        
        @NotNull
        public final Buffer getReadBuffer() {
            return this.readBuffer;
        }
        
        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }
        
        public final void setTrailers(@Nullable final Headers <set-?>) {
            this.trailers = <set-?>;
        }
        
        public final boolean getClosed$okhttp() {
            return this.closed;
        }
        
        public final void setClosed$okhttp(final boolean <set-?>) {
            this.closed = <set-?>;
        }
        
        @Override
        public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0L) {
                final int n = 0;
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            boolean tryAgain;
            long readBytesDelivered;
            Object errorExceptionToDeliver;
            do {
                tryAgain = false;
                readBytesDelivered = 0L;
                readBytesDelivered = -1L;
                errorExceptionToDeliver = null;
                final Http2Stream this$0 = Http2Stream.this;
                final Http2Stream this$2 = Http2Stream.this;
                synchronized (this$0) {
                    final int n2 = 0;
                    this$2.getReadTimeout$okhttp().enter();
                    try {
                        if (this$2.getErrorCode$okhttp() != null && !this.finished) {
                            IOException errorException$okhttp;
                            if ((errorException$okhttp = this$2.getErrorException$okhttp()) == null) {
                                final ErrorCode errorCode$okhttp = this$2.getErrorCode$okhttp();
                                Intrinsics.checkNotNull(errorCode$okhttp);
                                errorException$okhttp = new StreamResetException(errorCode$okhttp);
                            }
                            errorExceptionToDeliver = errorException$okhttp;
                        }
                        if (this.closed) {
                            throw new IOException("stream closed");
                        }
                        if (this.readBuffer.size() > 0L) {
                            readBytesDelivered = this.readBuffer.read(sink, Math.min(byteCount, this.readBuffer.size()));
                            this$2.setReadBytesTotal$okhttp(this$2.getReadBytesTotal() + readBytesDelivered);
                            final long unacknowledgedBytesRead = this$2.getReadBytesTotal() - this$2.getReadBytesAcknowledged();
                            if (errorExceptionToDeliver == null && unacknowledgedBytesRead >= this$2.getConnection().getOkHttpSettings().getInitialWindowSize() / 2) {
                                this$2.getConnection().writeWindowUpdateLater$okhttp(this$2.getId(), unacknowledgedBytesRead);
                                this$2.setReadBytesAcknowledged$okhttp(this$2.getReadBytesTotal());
                            }
                        }
                        else if (!this.finished && errorExceptionToDeliver == null) {
                            this$2.waitForIo$okhttp();
                            tryAgain = true;
                        }
                    }
                    finally {
                        this$2.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                    }
                    final Unit instance = Unit.INSTANCE;
                }
            } while (tryAgain);
            if (readBytesDelivered != -1L) {
                return readBytesDelivered;
            }
            if (errorExceptionToDeliver != null) {
                throw (Throwable)errorExceptionToDeliver;
            }
            return -1L;
        }
        
        private final void updateConnectionFlowControl(final long read) {
            final Object $this$assertThreadDoesntHoldLock$iv = Http2Stream.this;
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            Http2Stream.this.getConnection().updateConnectionFlowControl$okhttp(read);
        }
        
        public final void receive$okhttp(@NotNull final BufferedSource source, final long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            final Object $this$assertThreadDoesntHoldLock$iv = Http2Stream.this;
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            long remainingByteCount = 0L;
            remainingByteCount = byteCount;
            while (remainingByteCount > 0L) {
                boolean finished = false;
                boolean flowControlError = false;
                synchronized (Http2Stream.this) {
                    final int n = 0;
                    finished = this.finished;
                    flowControlError = (remainingByteCount + this.readBuffer.size() > this.maxByteCount);
                    final Unit instance = Unit.INSTANCE;
                }
                if (flowControlError) {
                    source.skip(remainingByteCount);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (finished) {
                    source.skip(remainingByteCount);
                    return;
                }
                final long read = source.read(this.receiveBuffer, remainingByteCount);
                if (read == -1L) {
                    throw new EOFException();
                }
                remainingByteCount -= read;
                final Http2Stream this$0 = Http2Stream.this;
                final Http2Stream this$2 = Http2Stream.this;
                synchronized (this$0) {
                    final int n2 = 0;
                    if (this.closed) {
                        this.receiveBuffer.clear();
                    }
                    else {
                        final boolean wasEmpty = this.readBuffer.size() == 0L;
                        this.readBuffer.writeAll(this.receiveBuffer);
                        if (wasEmpty) {
                            final Object $this$notifyAll$iv = this$2;
                            final int $i$f$notifyAll = 0;
                            Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
                            $this$notifyAll$iv.notifyAll();
                        }
                    }
                    final Unit instance2 = Unit.INSTANCE;
                    continue;
                }
                break;
            }
            this.updateConnectionFlowControl(byteCount);
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return Http2Stream.this.getReadTimeout$okhttp();
        }
        
        @Override
        public void close() throws IOException {
            long bytesDiscarded = 0L;
            final Http2Stream this$0 = Http2Stream.this;
            final Http2Stream this$2 = Http2Stream.this;
            synchronized (this$0) {
                final int n = 0;
                this.closed = true;
                bytesDiscarded = this.readBuffer.size();
                this.readBuffer.clear();
                final Object $this$notifyAll$iv = this$2;
                final int $i$f$notifyAll = 0;
                Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
                $this$notifyAll$iv.notifyAll();
                final Unit instance = Unit.INSTANCE;
            }
            if (bytesDiscarded > 0L) {
                this.updateConnectionFlowControl(bytesDiscarded);
            }
            Http2Stream.this.cancelStreamIfNecessary$okhttp();
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$FramingSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "finished", "", "(Lokhttp3/internal/http2/Http2Stream;Z)V", "closed", "getClosed", "()Z", "setClosed", "(Z)V", "getFinished", "setFinished", "sendBuffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "trailers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "getTrailers", "()Lokhttp3/Headers;", "setTrailers", "(Lokhttp3/Headers;)V", "close", "", "emitFrame", "outFinishedOnLastFrame", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "write", "source", "byteCount", "", "okhttp" })
    @SourceDebugExtension({ "SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n615#2,4:689\n615#2,4:693\n615#2,4:697\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n*L\n528#1:689,4\n573#1:693,4\n589#1:697,4\n*E\n" })
    public final class FramingSink implements Sink
    {
        private boolean finished;
        @NotNull
        private final Buffer sendBuffer;
        @Nullable
        private Headers trailers;
        private boolean closed;
        
        public FramingSink(final boolean finished) {
            this.finished = finished;
            this.sendBuffer = new Buffer();
        }
        
        public final boolean getFinished() {
            return this.finished;
        }
        
        public final void setFinished(final boolean <set-?>) {
            this.finished = <set-?>;
        }
        
        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }
        
        public final void setTrailers(@Nullable final Headers <set-?>) {
            this.trailers = <set-?>;
        }
        
        public final boolean getClosed() {
            return this.closed;
        }
        
        public final void setClosed(final boolean <set-?>) {
            this.closed = <set-?>;
        }
        
        @Override
        public void write(@NotNull final Buffer source, final long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            final Object $this$assertThreadDoesntHoldLock$iv = Http2Stream.this;
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            this.sendBuffer.write(source, byteCount);
            while (this.sendBuffer.size() >= 16384L) {
                this.emitFrame(false);
            }
        }
        
        private final void emitFrame(final boolean outFinishedOnLastFrame) throws IOException {
            long toWrite = 0L;
            boolean outFinished = false;
            final Http2Stream this$0 = Http2Stream.this;
            final Http2Stream this$2 = Http2Stream.this;
            synchronized (this$0) {
                final int n = 0;
                this$2.getWriteTimeout$okhttp().enter();
                try {
                    while (this$2.getWriteBytesTotal() >= this$2.getWriteBytesMaximum() && !this.finished && !this.closed && this$2.getErrorCode$okhttp() == null) {
                        this$2.waitForIo$okhttp();
                    }
                }
                finally {
                    this$2.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                }
                this$2.checkOutNotClosed$okhttp();
                toWrite = Math.min(this$2.getWriteBytesMaximum() - this$2.getWriteBytesTotal(), this.sendBuffer.size());
                this$2.setWriteBytesTotal$okhttp(this$2.getWriteBytesTotal() + toWrite);
                outFinished = (outFinishedOnLastFrame && toWrite == this.sendBuffer.size());
                final Unit instance = Unit.INSTANCE;
            }
            Http2Stream.this.getWriteTimeout$okhttp().enter();
            try {
                Http2Stream.this.getConnection().writeData(Http2Stream.this.getId(), outFinished, this.sendBuffer, toWrite);
            }
            finally {
                Http2Stream.this.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
            }
        }
        
        @Override
        public void flush() throws IOException {
            final Object $this$assertThreadDoesntHoldLock$iv = Http2Stream.this;
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            final Http2Stream this$0 = Http2Stream.this;
            final Http2Stream this$2 = Http2Stream.this;
            synchronized (this$0) {
                final int n = 0;
                this$2.checkOutNotClosed$okhttp();
                final Unit instance = Unit.INSTANCE;
            }
            while (this.sendBuffer.size() > 0L) {
                this.emitFrame(false);
                Http2Stream.this.getConnection().flush();
            }
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return Http2Stream.this.getWriteTimeout$okhttp();
        }
        
        @Override
        public void close() throws IOException {
            final Object $this$assertThreadDoesntHoldLock$iv = Http2Stream.this;
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            boolean outFinished = false;
            final Http2Stream this$0 = Http2Stream.this;
            final Http2Stream this$2 = Http2Stream.this;
            synchronized (this$0) {
                final int n = 0;
                if (this.closed) {
                    return;
                }
                outFinished = (this$2.getErrorCode$okhttp() == null);
                final Unit instance = Unit.INSTANCE;
            }
            if (!Http2Stream.this.getSink$okhttp().finished) {
                final boolean hasData = this.sendBuffer.size() > 0L;
                final boolean hasTrailers = this.trailers != null;
                if (hasTrailers) {
                    while (this.sendBuffer.size() > 0L) {
                        this.emitFrame(false);
                    }
                    final Http2Connection connection = Http2Stream.this.getConnection();
                    final int id = Http2Stream.this.getId();
                    final boolean outFinished2 = outFinished;
                    final Headers trailers = this.trailers;
                    Intrinsics.checkNotNull(trailers);
                    connection.writeHeaders$okhttp(id, outFinished2, Util.toHeaderList(trailers));
                }
                else if (hasData) {
                    while (this.sendBuffer.size() > 0L) {
                        this.emitFrame(true);
                    }
                }
                else if (outFinished) {
                    Http2Stream.this.getConnection().writeData(Http2Stream.this.getId(), true, null, 0L);
                }
            }
            synchronized (Http2Stream.this) {
                final int n2 = 0;
                this.closed = true;
                final Unit instance2 = Unit.INSTANCE;
            }
            Http2Stream.this.getConnection().flush();
            Http2Stream.this.cancelStreamIfNecessary$okhttp();
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$Companion;", "", "()V", "EMIT_BUFFER_SIZE", "", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream$StreamTimeout;", "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout;", "(Lokhttp3/internal/http2/Http2Stream;)V", "exitAndThrowIfTimedOut", "", "newTimeoutException", "Ljava/io/IOException;", "cause", "timedOut", "okhttp" })
    public final class StreamTimeout extends AsyncTimeout
    {
        @Override
        protected void timedOut() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
            Http2Stream.this.getConnection().sendDegradedPingLater$okhttp();
        }
        
        @NotNull
        @Override
        protected IOException newTimeoutException(@Nullable final IOException cause) {
            final SocketTimeoutException $this$newTimeoutException_u24lambda_u240 = new SocketTimeoutException("timeout");
            final int n = 0;
            if (cause != null) {
                $this$newTimeoutException_u24lambda_u240.initCause(cause);
            }
            return $this$newTimeoutException_u24lambda_u240;
        }
        
        public final void exitAndThrowIfTimedOut() throws IOException {
            if (this.exit()) {
                throw this.newTimeoutException(null);
            }
        }
    }
}
