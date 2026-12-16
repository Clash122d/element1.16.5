// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.IOException;
import kotlin.Unit;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002-.B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0013H$J\b\u0010\u001b\u001a\u00020\u0013H$J(\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH$J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0016H$J\b\u0010$\u001a\u00020\u0016H$J(\u0010%\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH$J&\u0010&\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rJ\u001e\u0010&\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0016J \u0010(\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0016\u0010)\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010)\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010*\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u0016J\u0006\u0010#\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u0016J&\u0010+\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rJ\u001e\u0010+\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0016J \u0010,\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020'2\u0006\u0010!\u001a\u00020\u0016H\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006/" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "Ljava/io/Closeable;", "Lru/elementcraft/commons/__libraries__/okio/Closeable;", "readWrite", "", "(Z)V", "closed", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lru/elementcraft/commons/__libraries__/okio/Lock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "openStreamCount", "", "getReadWrite", "()Z", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "close", "", "flush", "position", "", "sink", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "protectedClose", "protectedFlush", "protectedRead", "fileOffset", "array", "", "arrayOffset", "byteCount", "protectedResize", "size", "protectedSize", "protectedWrite", "read", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "readNoCloseCheck", "reposition", "resize", "write", "writeNoCloseCheck", "FileHandleSink", "FileHandleSource", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 5 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 6 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,444:1\n33#2:445\n33#2:447\n33#2:448\n33#2:449\n33#2:450\n33#2:451\n33#2:452\n33#2:453\n33#2:457\n33#2:459\n1#3:446\n62#4:454\n62#4:455\n62#4:456\n51#5:458\n86#6:460\n86#6:461\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n*L\n69#1:445\n81#1:447\n92#1:448\n105#1:449\n119#1:450\n129#1:451\n139#1:452\n151#1:453\n221#1:457\n287#1:459\n169#1:454\n195#1:455\n202#1:456\n248#1:458\n345#1:460\n374#1:461\n*E\n" })
public abstract class FileHandle implements Closeable
{
    private final boolean readWrite;
    private boolean closed;
    private int openStreamCount;
    @NotNull
    private final ReentrantLock lock;
    
    public FileHandle(final boolean readWrite) {
        this.readWrite = readWrite;
        this.lock = _JvmPlatformKt.newLock();
    }
    
    public final boolean getReadWrite() {
        return this.readWrite;
    }
    
    @NotNull
    public final ReentrantLock getLock() {
        return this.lock;
    }
    
    public final int read(final long fileOffset, @NotNull final byte[] array, final int arrayOffset, final int byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(array, "array");
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return this.protectedRead(fileOffset, array, arrayOffset, byteCount);
    }
    
    public final long read(final long fileOffset, @NotNull final Buffer sink, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return this.readNoCloseCheck(fileOffset, sink, byteCount);
    }
    
    public final long size() throws IOException {
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return this.protectedSize();
    }
    
    public final void resize(final long size) throws IOException {
        if (!this.readWrite) {
            final int n = 0;
            throw new IllegalStateException("file handle is read-only".toString());
        }
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n2 = 0;
            if (this.closed) {
                final int n3 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.protectedResize(size);
    }
    
    public final void write(final long fileOffset, @NotNull final byte[] array, final int arrayOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (!this.readWrite) {
            final int n = 0;
            throw new IllegalStateException("file handle is read-only".toString());
        }
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n2 = 0;
            if (this.closed) {
                final int n3 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.protectedWrite(fileOffset, array, arrayOffset, byteCount);
    }
    
    public final void write(final long fileOffset, @NotNull final Buffer source, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.readWrite) {
            final int n = 0;
            throw new IllegalStateException("file handle is read-only".toString());
        }
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n2 = 0;
            if (this.closed) {
                final int n3 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.writeNoCloseCheck(fileOffset, source, byteCount);
    }
    
    public final void flush() throws IOException {
        if (!this.readWrite) {
            final int n = 0;
            throw new IllegalStateException("file handle is read-only".toString());
        }
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n2 = 0;
            if (this.closed) {
                final int n3 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.protectedFlush();
    }
    
    @NotNull
    public final Source source(final long fileOffset) throws IOException {
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            this.openStreamCount++;
        }
        finally {
            lock.unlock();
        }
        return new FileHandleSource(this, fileOffset);
    }
    
    public final long position(@NotNull final Source source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Source source2 = source;
        long bufferSize = 0L;
        if (source2 instanceof RealBufferedSource) {
            final RealBufferedSource this_$iv = (RealBufferedSource)source2;
            final int $i$f$getBuffer = 0;
            bufferSize = this_$iv.bufferField.size();
            source2 = ((RealBufferedSource)source2).source;
        }
        if (!(source2 instanceof FileHandleSource) || ((FileHandleSource)source2).getFileHandle() != this) {
            final int n = 0;
            throw new IllegalArgumentException("source was not created by this FileHandle".toString());
        }
        if (((FileHandleSource)source2).getClosed()) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        return ((FileHandleSource)source2).getPosition() - bufferSize;
    }
    
    public final void reposition(@NotNull final Source source, final long position) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof RealBufferedSource) {
            final Source fileHandleSource = ((RealBufferedSource)source).source;
            if (!(fileHandleSource instanceof FileHandleSource) || ((FileHandleSource)fileHandleSource).getFileHandle() != this) {
                final int n = 0;
                throw new IllegalArgumentException("source was not created by this FileHandle".toString());
            }
            if (((FileHandleSource)fileHandleSource).getClosed()) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            final RealBufferedSource this_$iv = (RealBufferedSource)source;
            final int $i$f$getBuffer = 0;
            final long bufferSize = this_$iv.bufferField.size();
            final long toSkip = position - (((FileHandleSource)fileHandleSource).getPosition() - bufferSize);
            if (0L <= toSkip && toSkip < bufferSize) {
                ((RealBufferedSource)source).skip(toSkip);
            }
            else {
                final RealBufferedSource this_$iv2 = (RealBufferedSource)source;
                final int $i$f$getBuffer2 = 0;
                this_$iv2.bufferField.clear();
                ((FileHandleSource)fileHandleSource).setPosition(position);
            }
        }
        else {
            if (!(source instanceof FileHandleSource) || ((FileHandleSource)source).getFileHandle() != this) {
                final int n3 = 0;
                throw new IllegalArgumentException("source was not created by this FileHandle".toString());
            }
            if (((FileHandleSource)source).getClosed()) {
                final int n4 = 0;
                throw new IllegalStateException("closed".toString());
            }
            ((FileHandleSource)source).setPosition(position);
        }
    }
    
    @NotNull
    public final Sink sink(final long fileOffset) throws IOException {
        if (!this.readWrite) {
            final int n = 0;
            throw new IllegalStateException("file handle is read-only".toString());
        }
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n2 = 0;
            if (this.closed) {
                final int n3 = 0;
                throw new IllegalStateException("closed".toString());
            }
            this.openStreamCount++;
        }
        finally {
            lock.unlock();
        }
        return new FileHandleSink(this, fileOffset);
    }
    
    @NotNull
    public final Sink appendingSink() throws IOException {
        return this.sink(this.size());
    }
    
    public final long position(@NotNull final Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Sink sink2 = sink;
        long bufferSize = 0L;
        if (sink2 instanceof RealBufferedSink) {
            final RealBufferedSink this_$iv = (RealBufferedSink)sink2;
            final int $i$f$getBuffer = 0;
            bufferSize = this_$iv.bufferField.size();
            sink2 = ((RealBufferedSink)sink2).sink;
        }
        if (!(sink2 instanceof FileHandleSink) || ((FileHandleSink)sink2).getFileHandle() != this) {
            final int n = 0;
            throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
        }
        if (((FileHandleSink)sink2).getClosed()) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        return ((FileHandleSink)sink2).getPosition() + bufferSize;
    }
    
    public final void reposition(@NotNull final Sink sink, final long position) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink instanceof RealBufferedSink) {
            final Sink fileHandleSink = ((RealBufferedSink)sink).sink;
            if (!(fileHandleSink instanceof FileHandleSink) || ((FileHandleSink)fileHandleSink).getFileHandle() != this) {
                final int n = 0;
                throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
            }
            if (((FileHandleSink)fileHandleSink).getClosed()) {
                final int n2 = 0;
                throw new IllegalStateException("closed".toString());
            }
            ((RealBufferedSink)sink).emit();
            ((FileHandleSink)fileHandleSink).setPosition(position);
        }
        else {
            if (!(sink instanceof FileHandleSink) || ((FileHandleSink)sink).getFileHandle() != this) {
                final int n3 = 0;
                throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
            }
            if (((FileHandleSink)sink).getClosed()) {
                final int n4 = 0;
                throw new IllegalStateException("closed".toString());
            }
            ((FileHandleSink)sink).setPosition(position);
        }
    }
    
    @Override
    public final void close() throws IOException {
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.openStreamCount != 0) {
                return;
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        this.protectedClose();
    }
    
    protected abstract int protectedRead(final long p0, @NotNull final byte[] p1, final int p2, final int p3) throws IOException;
    
    protected abstract void protectedWrite(final long p0, @NotNull final byte[] p1, final int p2, final int p3) throws IOException;
    
    protected abstract void protectedFlush() throws IOException;
    
    protected abstract void protectedResize(final long p0) throws IOException;
    
    protected abstract long protectedSize() throws IOException;
    
    protected abstract void protectedClose() throws IOException;
    
    private final long readNoCloseCheck(final long fileOffset, final Buffer sink, final long byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: lconst_0       
        //     3: lcmp           
        //     4: iflt            11
        //     7: iconst_1       
        //     8: goto            12
        //    11: iconst_0       
        //    12: ifne            54
        //    15: iconst_0       
        //    16: istore          $i$a$-require-FileHandle$readNoCloseCheck$1
        //    18: new             Ljava/lang/StringBuilder;
        //    21: dup            
        //    22: invokespecial   java/lang/StringBuilder.<init>:()V
        //    25: ldc_w           "byteCount < 0: "
        //    28: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    31: lload           byteCount
        //    33: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    36: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    39: astore          null
        //    41: new             Ljava/lang/IllegalArgumentException;
        //    44: dup            
        //    45: aload           7
        //    47: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    50: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    53: athrow         
        //    54: lload_1         /* fileOffset */
        //    55: lstore          currentOffset
        //    57: lload_1         /* fileOffset */
        //    58: lload           byteCount
        //    60: ladd           
        //    61: lstore          targetOffset
        //    63: lload           currentOffset
        //    65: lload           targetOffset
        //    67: lcmp           
        //    68: ifge            210
        //    71: aload_3         /* sink */
        //    72: iconst_1       
        //    73: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writableSegment$okio:(I)Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    76: astore          tail
        //    78: aload_0         /* this */
        //    79: lload           currentOffset
        //    81: aload           tail
        //    83: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    86: aload           tail
        //    88: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    91: lload           targetOffset
        //    93: lload           currentOffset
        //    95: lsub           
        //    96: lstore          12
        //    98: sipush          8192
        //   101: aload           tail
        //   103: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   106: isub           
        //   107: istore          b$iv
        //   109: iconst_0       
        //   110: istore          $i$f$minOf
        //   112: lload           a$iv
        //   114: iload           b$iv
        //   116: i2l            
        //   117: invokestatic    java/lang/Math.min:(JJ)J
        //   120: nop            
        //   121: l2i            
        //   122: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileHandle.protectedRead:(J[BII)I
        //   125: istore          readByteCount
        //   127: iload           readByteCount
        //   129: iconst_m1      
        //   130: if_icmpne       174
        //   133: aload           tail
        //   135: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   138: aload           tail
        //   140: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   143: if_icmpne       160
        //   146: aload_3         /* sink */
        //   147: aload           tail
        //   149: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   152: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   155: aload           tail
        //   157: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   160: lload_1         /* fileOffset */
        //   161: lload           currentOffset
        //   163: lcmp           
        //   164: ifne            171
        //   167: ldc2_w          -1
        //   170: lreturn        
        //   171: goto            210
        //   174: aload           tail
        //   176: aload           tail
        //   178: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   181: iload           readByteCount
        //   183: iadd           
        //   184: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   187: lload           currentOffset
        //   189: iload           readByteCount
        //   191: i2l            
        //   192: ladd           
        //   193: lstore          currentOffset
        //   195: aload_3         /* sink */
        //   196: aload_3         /* sink */
        //   197: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   200: iload           readByteCount
        //   202: i2l            
        //   203: ladd           
        //   204: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   207: goto            63
        //   210: lload           currentOffset
        //   212: lload_1         /* fileOffset */
        //   213: lsub           
        //   214: lreturn        
        //    StackMapTable: 00 08 0B 40 01 29 FD 00 08 04 04 FF 00 60 00 0B 07 00 02 04 07 00 8A 04 04 04 07 01 2D 01 04 01 01 00 00 0A 02 FF 00 23 00 06 07 00 02 04 07 00 8A 04 04 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void writeNoCloseCheck(final long fileOffset, final Buffer source, final long byteCount) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     4: lconst_0       
        //     5: lload           byteCount
        //     7: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    10: lload_1         /* fileOffset */
        //    11: lstore          currentOffset
        //    13: lload_1         /* fileOffset */
        //    14: lload           byteCount
        //    16: ladd           
        //    17: lstore          targetOffset
        //    19: lload           currentOffset
        //    21: lload           targetOffset
        //    23: lcmp           
        //    24: ifge            153
        //    27: aload_3         /* source */
        //    28: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    31: dup            
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    35: astore          head
        //    37: lload           targetOffset
        //    39: lload           currentOffset
        //    41: lsub           
        //    42: lstore          12
        //    44: aload           head
        //    46: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    49: aload           head
        //    51: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    54: isub           
        //    55: istore          b$iv
        //    57: iconst_0       
        //    58: istore          $i$f$minOf
        //    60: lload           a$iv
        //    62: iload           b$iv
        //    64: i2l            
        //    65: invokestatic    java/lang/Math.min:(JJ)J
        //    68: nop            
        //    69: l2i            
        //    70: istore          toCopy
        //    72: aload_0         /* this */
        //    73: lload           currentOffset
        //    75: aload           head
        //    77: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    80: aload           head
        //    82: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    85: iload           toCopy
        //    87: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileHandle.protectedWrite:(J[BII)V
        //    90: aload           head
        //    92: aload           head
        //    94: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    97: iload           toCopy
        //    99: iadd           
        //   100: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   103: lload           currentOffset
        //   105: iload           toCopy
        //   107: i2l            
        //   108: ladd           
        //   109: lstore          currentOffset
        //   111: aload_3         /* source */
        //   112: aload_3         /* source */
        //   113: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   116: iload           toCopy
        //   118: i2l            
        //   119: lsub           
        //   120: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   123: aload           head
        //   125: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   128: aload           head
        //   130: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   133: if_icmpne       19
        //   136: aload_3         /* source */
        //   137: aload           head
        //   139: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   142: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   145: aload           head
        //   147: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   150: goto            19
        //   153: return         
        //    StackMapTable: 00 02 FD 00 13 04 04 FB 00 85
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final /* synthetic */ int access$getOpenStreamCount$p(final FileHandle $this) {
        return $this.openStreamCount;
    }
    
    public static final /* synthetic */ void access$setOpenStreamCount$p(final FileHandle $this, final int <set-?>) {
        $this.openStreamCount = <set-?>;
    }
    
    public static final /* synthetic */ boolean access$getClosed$p(final FileHandle $this) {
        return $this.closed;
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/FileHandle$FileHandleSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "fileHandle", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "position", "", "(Lokio/FileHandle;J)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "getFileHandle", "()Lokio/FileHandle;", "getPosition", "()J", "setPosition", "(J)V", "close", "", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "write", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSink\n*L\n410#1:446\n*E\n" })
    private static final class FileHandleSink implements Sink
    {
        @NotNull
        private final FileHandle fileHandle;
        private long position;
        private boolean closed;
        
        public FileHandleSink(@NotNull final FileHandle fileHandle, final long position) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.fileHandle = fileHandle;
            this.position = position;
        }
        
        @NotNull
        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }
        
        public final long getPosition() {
            return this.position;
        }
        
        public final void setPosition(final long <set-?>) {
            this.position = <set-?>;
        }
        
        public final boolean getClosed() {
            return this.closed;
        }
        
        public final void setClosed(final boolean <set-?>) {
            this.closed = <set-?>;
        }
        
        @Override
        public void write(@NotNull final Buffer source, final long byteCount) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.closed) {
                final int n = 0;
                throw new IllegalStateException("closed".toString());
            }
            this.fileHandle.writeNoCloseCheck(this.position, source, byteCount);
            this.position += byteCount;
        }
        
        @Override
        public void flush() {
            if (this.closed) {
                final int n = 0;
                throw new IllegalStateException("closed".toString());
            }
            this.fileHandle.protectedFlush();
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return Timeout.NONE;
        }
        
        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            final ReentrantLock $this$withLock$iv = this.fileHandle.getLock();
            final int $i$f$withLock = 0;
            final Lock lock = $this$withLock$iv;
            lock.lock();
            try {
                final int n = 0;
                final FileHandle fileHandle = this.fileHandle;
                FileHandle.access$setOpenStreamCount$p(fileHandle, FileHandle.access$getOpenStreamCount$p(fileHandle) - 1);
                if (FileHandle.access$getOpenStreamCount$p(this.fileHandle) != 0 || !FileHandle.access$getClosed$p(this.fileHandle)) {
                    return;
                }
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
            this.fileHandle.protectedClose();
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/FileHandle$FileHandleSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "fileHandle", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "position", "", "(Lokio/FileHandle;J)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "getFileHandle", "()Lokio/FileHandle;", "getPosition", "()J", "setPosition", "(J)V", "close", "", "read", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,444:1\n1#2:445\n33#3:446\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle$FileHandleSource\n*L\n436#1:446\n*E\n" })
    private static final class FileHandleSource implements Source
    {
        @NotNull
        private final FileHandle fileHandle;
        private long position;
        private boolean closed;
        
        public FileHandleSource(@NotNull final FileHandle fileHandle, final long position) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.fileHandle = fileHandle;
            this.position = position;
        }
        
        @NotNull
        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }
        
        public final long getPosition() {
            return this.position;
        }
        
        public final void setPosition(final long <set-?>) {
            this.position = <set-?>;
        }
        
        public final boolean getClosed() {
            return this.closed;
        }
        
        public final void setClosed(final boolean <set-?>) {
            this.closed = <set-?>;
        }
        
        @Override
        public long read(@NotNull final Buffer sink, final long byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.closed) {
                final int n = 0;
                throw new IllegalStateException("closed".toString());
            }
            final long result = this.fileHandle.readNoCloseCheck(this.position, sink, byteCount);
            if (result != -1L) {
                this.position += result;
            }
            return result;
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return Timeout.NONE;
        }
        
        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            final ReentrantLock $this$withLock$iv = this.fileHandle.getLock();
            final int $i$f$withLock = 0;
            final Lock lock = $this$withLock$iv;
            lock.lock();
            try {
                final int n = 0;
                final FileHandle fileHandle = this.fileHandle;
                FileHandle.access$setOpenStreamCount$p(fileHandle, FileHandle.access$getOpenStreamCount$p(fileHandle) - 1);
                if (FileHandle.access$getOpenStreamCount$p(this.fileHandle) != 0 || !FileHandle.access$getClosed$p(this.fileHandle)) {
                    return;
                }
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
            this.fileHandle.protectedClose();
        }
    }
}
