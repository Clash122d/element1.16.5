// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.Unit;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0014J\r\u0010\u001f\u001a\u00020\u0014H\u0007¢\u0006\u0002\b,J\r\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\b-J&\u0010.\u001a\u00020**\u00020\u00142\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020*00¢\u0006\u0002\b1H\u0082\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u00020\u00148G¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010 \u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\u0013\u0010#\u001a\u00020$8G¢\u0006\b\n\u0000\u001a\u0004\b#\u0010%R\u001a\u0010&\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000e¨\u00062" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Pipe;", "", "maxBufferSize", "", "(J)V", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getBuffer$okio", "()Lokio/Buffer;", "canceled", "", "getCanceled$okio", "()Z", "setCanceled$okio", "(Z)V", "condition", "Ljava/util/concurrent/locks/Condition;", "getCondition", "()Ljava/util/concurrent/locks/Condition;", "foldedSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "getFoldedSink$okio", "()Lokio/Sink;", "setFoldedSink$okio", "(Lokio/Sink;)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "getMaxBufferSize$okio", "()J", "sink", "sinkClosed", "getSinkClosed$okio", "setSinkClosed$okio", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "()Lokio/Source;", "sourceClosed", "getSourceClosed$okio", "setSourceClosed$okio", "cancel", "", "fold", "-deprecated_sink", "-deprecated_source", "forward", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,257:1\n1#2:258\n268#3,26:259\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe\n*L\n217#1:259,26\n*E\n" })
public final class Pipe
{
    private final long maxBufferSize;
    @NotNull
    private final Buffer buffer;
    private boolean canceled;
    private boolean sinkClosed;
    private boolean sourceClosed;
    @Nullable
    private Sink foldedSink;
    @NotNull
    private final ReentrantLock lock;
    @NotNull
    private final Condition condition;
    @NotNull
    private final Sink sink;
    @NotNull
    private final Source source;
    
    public Pipe(final long maxBufferSize) {
        this.maxBufferSize = maxBufferSize;
        this.buffer = new Buffer();
        this.lock = new ReentrantLock();
        final Condition condition = this.lock.newCondition();
        Intrinsics.checkNotNullExpressionValue(condition, "newCondition(...)");
        this.condition = condition;
        if (this.maxBufferSize < 1L) {
            final int n = 0;
            throw new IllegalArgumentException(("maxBufferSize < 1: " + this.maxBufferSize).toString());
        }
        this.sink = (Sink)new Pipe$sink.Pipe$sink$1(this);
        this.source = (Source)new Pipe$source.Pipe$source$1(this);
    }
    
    public final long getMaxBufferSize$okio() {
        return this.maxBufferSize;
    }
    
    @NotNull
    public final Buffer getBuffer$okio() {
        return this.buffer;
    }
    
    public final boolean getCanceled$okio() {
        return this.canceled;
    }
    
    public final void setCanceled$okio(final boolean <set-?>) {
        this.canceled = <set-?>;
    }
    
    public final boolean getSinkClosed$okio() {
        return this.sinkClosed;
    }
    
    public final void setSinkClosed$okio(final boolean <set-?>) {
        this.sinkClosed = <set-?>;
    }
    
    public final boolean getSourceClosed$okio() {
        return this.sourceClosed;
    }
    
    public final void setSourceClosed$okio(final boolean <set-?>) {
        this.sourceClosed = <set-?>;
    }
    
    @Nullable
    public final Sink getFoldedSink$okio() {
        return this.foldedSink;
    }
    
    public final void setFoldedSink$okio(@Nullable final Sink <set-?>) {
        this.foldedSink = <set-?>;
    }
    
    @NotNull
    public final ReentrantLock getLock() {
        return this.lock;
    }
    
    @NotNull
    public final Condition getCondition() {
        return this.condition;
    }
    
    @JvmName(name = "sink")
    @NotNull
    public final Sink sink() {
        return this.sink;
    }
    
    @JvmName(name = "source")
    @NotNull
    public final Source source() {
        return this.source;
    }
    
    public final void fold(@NotNull final Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        while (true) {
            boolean closed = false;
            Object sinkBuffer = null;
            final Lock lock = this.lock;
            lock.lock();
            try {
                final int n = 0;
                if (this.foldedSink != null) {
                    final int n2 = 0;
                    throw new IllegalStateException("sink already folded".toString());
                }
                if (this.canceled) {
                    this.foldedSink = sink;
                    throw new IOException("canceled");
                }
                if (this.buffer.exhausted()) {
                    this.sourceClosed = true;
                    this.foldedSink = sink;
                    return;
                }
                closed = this.sinkClosed;
                sinkBuffer = new Buffer();
                ((Buffer)sinkBuffer).write(this.buffer, this.buffer.size());
                this.condition.signalAll();
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
            boolean success = false;
            try {
                sink.write((Buffer)sinkBuffer, ((Buffer)sinkBuffer).size());
                if (closed) {
                    sink.close();
                }
                else {
                    sink.flush();
                }
                success = true;
            }
            finally {
                final Lock lock2 = this.lock;
                lock2.lock();
                try {
                    final int n3 = 0;
                    this.sourceClosed = true;
                    this.condition.signalAll();
                    final Unit instance2 = Unit.INSTANCE;
                }
                finally {
                    lock2.unlock();
                }
            }
        }
    }
    
    private final void forward(final Sink $this$forward, final Function1<? super Sink, Unit> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$forward */
        //     2: aload_1         /* $this$forward */
        //     3: invokeinterface ru/elementcraft/commons/__libraries__/okio/Sink.timeout:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //     8: astore          4
        //    10: aload_0         /* this */
        //    11: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Pipe.sink:()Lru/elementcraft/commons/__libraries__/okio/Sink;
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/okio/Sink.timeout:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //    19: astore          other$iv
        //    21: iconst_0       
        //    22: istore          $i$f$intersectWith
        //    24: aload           this_$iv
        //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
        //    29: lstore          originalTimeout$iv
        //    31: aload           this_$iv
        //    33: getstatic       ru/elementcraft/commons/__libraries__/okio/Timeout.Companion:Lru/elementcraft/commons/__libraries__/okio/Timeout$Companion;
        //    36: aload           other$iv
        //    38: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
        //    41: aload           this_$iv
        //    43: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
        //    46: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout$Companion.minTimeout:(JJ)J
        //    49: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //    52: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //    55: pop            
        //    56: aload           this_$iv
        //    58: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //    61: ifeq            193
        //    64: aload           this_$iv
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
        //    69: lstore          originalDeadline$iv
        //    71: aload           other$iv
        //    73: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //    76: ifeq            98
        //    79: aload           this_$iv
        //    81: aload           this_$iv
        //    83: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
        //    86: aload           other$iv
        //    88: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
        //    91: invokestatic    java/lang/Math.min:(JJ)J
        //    94: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //    97: pop            
        //    98: nop            
        //    99: iconst_0       
        //   100: istore          $i$a$-intersectWith-Pipe$forward$1
        //   102: aload_2         /* block */
        //   103: aload_1         /* $this$forward */
        //   104: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   109: pop            
        //   110: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   113: astore          11
        //   115: iconst_1       
        //   116: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   119: aload           this_$iv
        //   121: lload           originalTimeout$iv
        //   123: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //   126: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   129: pop            
        //   130: aload           other$iv
        //   132: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //   135: ifeq            146
        //   138: aload           this_$iv
        //   140: lload           originalDeadline$iv
        //   142: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   145: pop            
        //   146: iconst_1       
        //   147: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   150: goto            303
        //   153: astore          11
        //   155: iconst_1       
        //   156: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   159: aload           this_$iv
        //   161: lload           originalTimeout$iv
        //   163: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //   166: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   169: pop            
        //   170: aload           other$iv
        //   172: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //   175: ifeq            186
        //   178: aload           this_$iv
        //   180: lload           originalDeadline$iv
        //   182: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   185: pop            
        //   186: iconst_1       
        //   187: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   190: aload           11
        //   192: athrow         
        //   193: aload           other$iv
        //   195: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //   198: ifeq            212
        //   201: aload           this_$iv
        //   203: aload           other$iv
        //   205: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
        //   208: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   211: pop            
        //   212: nop            
        //   213: iconst_0       
        //   214: istore          $i$a$-intersectWith-Pipe$forward$1
        //   216: aload_2         /* block */
        //   217: aload_1         /* $this$forward */
        //   218: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   223: pop            
        //   224: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   227: astore          13
        //   229: iconst_1       
        //   230: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   233: aload           this_$iv
        //   235: lload           originalTimeout$iv
        //   237: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //   240: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   243: pop            
        //   244: aload           other$iv
        //   246: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //   249: ifeq            258
        //   252: aload           this_$iv
        //   254: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.clearDeadline:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   257: pop            
        //   258: iconst_1       
        //   259: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   262: goto            303
        //   265: astore          13
        //   267: iconst_1       
        //   268: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   271: aload           this_$iv
        //   273: lload           originalTimeout$iv
        //   275: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //   278: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   281: pop            
        //   282: aload           other$iv
        //   284: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
        //   287: ifeq            296
        //   290: aload           this_$iv
        //   292: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.clearDeadline:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   295: pop            
        //   296: iconst_1       
        //   297: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   300: aload           13
        //   302: athrow         
        //   303: return         
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Sink;Lkotlin/jvm/functions/Function1<-Lru/elementcraft/commons/__libraries__/okio/Sink;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 0A FF 00 62 00 09 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 04 00 00 FC 00 2F 07 00 C9 FF 00 06 00 09 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 04 00 01 07 00 CF FC 00 20 07 00 CF F9 00 06 12 FF 00 2D 00 0D 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 00 00 00 01 07 00 C9 00 00 FF 00 06 00 08 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 00 01 07 00 CF FF 00 1E 00 0D 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 00 00 00 00 07 00 CF 00 00 FF 00 06 00 08 07 00 02 07 00 8B 07 01 0D 01 07 00 E7 07 00 E7 01 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  98     115    153    193    Any
        //  153    155    153    193    Any
        //  212    229    265    303    Any
        //  265    267    265    303    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_sink")
    @NotNull
    @java.lang.Deprecated
    public final Sink -deprecated_sink() {
        return this.sink;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_source")
    @NotNull
    @java.lang.Deprecated
    public final Source -deprecated_source() {
        return this.source;
    }
    
    public final void cancel() {
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            this.canceled = true;
            this.buffer.clear();
            this.condition.signalAll();
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
}
