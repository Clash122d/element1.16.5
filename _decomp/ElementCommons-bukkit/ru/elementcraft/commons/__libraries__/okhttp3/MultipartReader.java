// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okio.Timeout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http1.HeadersReader;
import java.net.ProtocolException;
import kotlin.jvm.JvmName;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Options;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0018\u00010\u0010R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;", "Ljava/io/Closeable;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "(Lokhttp3/ResponseBody;)V", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "boundary", "", "(Lokio/BufferedSource;Ljava/lang/String;)V", "()Ljava/lang/String;", "closed", "", "crlfDashDashBoundary", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "currentPart", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource;", "dashDashBoundary", "noMoreParts", "partCount", "", "close", "", "currentPartBytesRemaining", "", "maxResult", "nextPart", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$Part;", "Companion", "Part", "PartSource", "okhttp" })
@SourceDebugExtension({ "SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n" })
public final class MultipartReader implements Closeable
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final BufferedSource source;
    @NotNull
    private final String boundary;
    @NotNull
    private final ByteString dashDashBoundary;
    @NotNull
    private final ByteString crlfDashDashBoundary;
    private int partCount;
    private boolean closed;
    private boolean noMoreParts;
    @Nullable
    private PartSource currentPart;
    @NotNull
    private static final Options afterBoundaryOptions;
    
    public MultipartReader(@NotNull final BufferedSource source, @NotNull final String boundary) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
        this.dashDashBoundary = new Buffer().writeUtf8("--").writeUtf8(this.boundary).readByteString();
        this.crlfDashDashBoundary = new Buffer().writeUtf8("\r\n--").writeUtf8(this.boundary).readByteString();
    }
    
    @JvmName(name = "boundary")
    @NotNull
    public final String boundary() {
        return this.boundary;
    }
    
    public MultipartReader(@NotNull final ResponseBody response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        final BufferedSource source = response.source();
        final MediaType contentType = response.contentType();
        if (contentType != null) {
            final String parameter = contentType.parameter("boundary");
            if (parameter != null) {
                this(source, parameter);
                return;
            }
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
    
    @Nullable
    public final Part nextPart() throws IOException {
        if (this.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.rangeEquals(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.size());
        }
        else {
            while (true) {
                final long toSkip = this.currentPartBytesRemaining(8192L);
                if (toSkip == 0L) {
                    break;
                }
                this.source.skip(toSkip);
            }
            this.source.skip(this.crlfDashDashBoundary.size());
        }
        boolean whitespace = false;
        while (true) {
            switch (this.source.select(MultipartReader.afterBoundaryOptions)) {
                case 0: {
                    ++this.partCount;
                    final Headers headers = new HeadersReader(this.source).readHeaders();
                    final PartSource partSource = new PartSource();
                    this.currentPart = partSource;
                    return new Part(headers, Okio.buffer(partSource));
                }
                case 1: {
                    if (whitespace) {
                        throw new ProtocolException("unexpected characters after boundary");
                    }
                    if (this.partCount == 0) {
                        throw new ProtocolException("expected at least 1 part");
                    }
                    this.noMoreParts = true;
                    return null;
                }
                case 2:
                case 3: {
                    whitespace = true;
                    continue;
                }
                case -1: {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    private final long currentPartBytesRemaining(final long maxResult) {
        this.source.require(this.crlfDashDashBoundary.size());
        final long delimiterIndex = this.source.getBuffer().indexOf(this.crlfDashDashBoundary);
        return (delimiterIndex == -1L) ? Math.min(maxResult, this.source.getBuffer().size() - this.crlfDashDashBoundary.size() + 1L) : Math.min(maxResult, delimiterIndex);
    }
    
    @Override
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }
    
    public static final /* synthetic */ PartSource access$getCurrentPart$p(final MultipartReader $this) {
        return $this.currentPart;
    }
    
    public static final /* synthetic */ void access$setCurrentPart$p(final MultipartReader $this, final PartSource <set-?>) {
        $this.currentPart = <set-?>;
    }
    
    public static final /* synthetic */ Options access$getAfterBoundaryOptions$cp() {
        return MultipartReader.afterBoundaryOptions;
    }
    
    static {
        Companion = new Companion(null);
        afterBoundaryOptions = Options.Companion.of(ByteString.Companion.encodeUtf8("\r\n"), ByteString.Companion.encodeUtf8("--"), ByteString.Companion.encodeUtf8(" "), ByteString.Companion.encodeUtf8("\t"));
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "(Lokhttp3/MultipartReader;)V", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "close", "", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "okhttp" })
    @SourceDebugExtension({ "SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,210:1\n1#2:211\n268#3,26:212\n*S KotlinDebug\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n*L\n159#1:212,26\n*E\n" })
    private final class PartSource implements Source
    {
        @NotNull
        private final Timeout timeout;
        
        public PartSource() {
            this.timeout = new Timeout();
        }
        
        @Override
        public void close() {
            if (Intrinsics.areEqual(MultipartReader.access$getCurrentPart$p(MultipartReader.this), this)) {
                MultipartReader.access$setCurrentPart$p(MultipartReader.this, null);
            }
        }
        
        @Override
        public long read(@NotNull final Buffer sink, final long byteCount) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "sink"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: lload_2         /* byteCount */
            //     7: lconst_0       
            //     8: lcmp           
            //     9: iflt            16
            //    12: iconst_1       
            //    13: goto            17
            //    16: iconst_0       
            //    17: ifne            57
            //    20: iconst_0       
            //    21: istore          $i$a$-require-MultipartReader$PartSource$read$1
            //    23: new             Ljava/lang/StringBuilder;
            //    26: dup            
            //    27: invokespecial   java/lang/StringBuilder.<init>:()V
            //    30: ldc             "byteCount < 0: "
            //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    35: lload_2         /* byteCount */
            //    36: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
            //    39: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    42: astore          null
            //    44: new             Ljava/lang/IllegalArgumentException;
            //    47: dup            
            //    48: aload           5
            //    50: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    53: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //    56: athrow         
            //    57: aload_0         /* this */
            //    58: getfield        ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;
            //    61: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$getCurrentPart$p:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;)Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource;
            //    64: aload_0         /* this */
            //    65: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    68: ifne            91
            //    71: iconst_0       
            //    72: istore          $i$a$-check-MultipartReader$PartSource$read$2
            //    74: ldc             "closed"
            //    76: astore          null
            //    78: new             Ljava/lang/IllegalStateException;
            //    81: dup            
            //    82: aload           5
            //    84: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    87: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //    90: athrow         
            //    91: aload_0         /* this */
            //    92: getfield        ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;
            //    95: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$getSource$p:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;)Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
            //    98: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.timeout:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   103: astore          4
            //   105: aload_0         /* this */
            //   106: getfield        ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource.timeout:Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   109: astore          5
            //   111: aload_0         /* this */
            //   112: getfield        ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$PartSource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;
            //   115: astore          6
            //   117: iconst_0       
            //   118: istore          $i$f$intersectWith
            //   120: aload           this_$iv
            //   122: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
            //   125: lstore          originalTimeout$iv
            //   127: aload           this_$iv
            //   129: getstatic       ru/elementcraft/commons/__libraries__/okio/Timeout.Companion:Lru/elementcraft/commons/__libraries__/okio/Timeout$Companion;
            //   132: aload           other$iv
            //   134: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
            //   137: aload           this_$iv
            //   139: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeoutNanos:()J
            //   142: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout$Companion.minTimeout:(JJ)J
            //   145: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
            //   148: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   151: pop            
            //   152: aload           this_$iv
            //   154: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   157: ifeq            296
            //   160: aload           this_$iv
            //   162: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
            //   165: lstore          originalDeadline$iv
            //   167: aload           other$iv
            //   169: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   172: ifeq            194
            //   175: aload           this_$iv
            //   177: aload           this_$iv
            //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
            //   182: aload           other$iv
            //   184: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
            //   187: invokestatic    java/lang/Math.min:(JJ)J
            //   190: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   193: pop            
            //   194: nop            
            //   195: iconst_0       
            //   196: istore          $i$a$-intersectWith-MultipartReader$PartSource$read$3
            //   198: aload           6
            //   200: lload_2         /* byteCount */
            //   201: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$currentPartBytesRemaining:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;J)J
            //   204: lstore          limit
            //   206: lload           limit
            //   208: lconst_0       
            //   209: lcmp           
            //   210: ifne            219
            //   213: ldc2_w          -1
            //   216: goto            232
            //   219: aload           6
            //   221: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$getSource$p:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;)Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
            //   224: aload_1         /* sink */
            //   225: lload           limit
            //   227: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.read:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)J
            //   232: lstore          21
            //   234: aload           4
            //   236: lload           8
            //   238: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
            //   241: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   244: pop            
            //   245: aload           5
            //   247: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   250: ifeq            261
            //   253: aload           4
            //   255: lload           10
            //   257: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   260: pop            
            //   261: lload           21
            //   263: lreturn        
            //   264: astore          12
            //   266: aload           this_$iv
            //   268: lload           originalTimeout$iv
            //   270: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
            //   273: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   276: pop            
            //   277: aload           other$iv
            //   279: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   282: ifeq            293
            //   285: aload           this_$iv
            //   287: lload           originalDeadline$iv
            //   289: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   292: pop            
            //   293: aload           12
            //   295: athrow         
            //   296: aload           other$iv
            //   298: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   301: ifeq            315
            //   304: aload           this_$iv
            //   306: aload           other$iv
            //   308: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:()J
            //   311: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.deadlineNanoTime:(J)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   314: pop            
            //   315: nop            
            //   316: iconst_0       
            //   317: istore          $i$a$-intersectWith-MultipartReader$PartSource$read$3
            //   319: aload           6
            //   321: lload_2         /* byteCount */
            //   322: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$currentPartBytesRemaining:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;J)J
            //   325: lstore          limit
            //   327: lload           limit
            //   329: lconst_0       
            //   330: lcmp           
            //   331: ifne            340
            //   334: ldc2_w          -1
            //   337: goto            353
            //   340: aload           6
            //   342: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/MultipartReader.access$getSource$p:(Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader;)Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
            //   345: aload_1         /* sink */
            //   346: lload           limit
            //   348: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.read:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)J
            //   353: lstore          19
            //   355: aload           4
            //   357: lload           8
            //   359: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
            //   362: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   365: pop            
            //   366: aload           5
            //   368: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   371: ifeq            380
            //   374: aload           4
            //   376: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.clearDeadline:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   379: pop            
            //   380: lload           19
            //   382: lreturn        
            //   383: astore          18
            //   385: aload           this_$iv
            //   387: lload           originalTimeout$iv
            //   389: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
            //   392: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   395: pop            
            //   396: aload           other$iv
            //   398: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.hasDeadline:()Z
            //   401: ifeq            410
            //   404: aload           this_$iv
            //   406: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.clearDeadline:()Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   409: pop            
            //   410: aload           18
            //   412: athrow         
            //    StackMapTable: 00 11 10 40 01 27 21 FF 00 66 00 09 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 04 00 00 FD 00 18 01 04 4C 04 FF 00 1C 00 12 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 04 01 04 00 00 00 00 00 00 04 00 00 FF 00 02 00 09 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 04 00 01 07 00 9E FC 00 1C 07 00 9E F9 00 02 12 FF 00 18 00 0F 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 00 00 00 00 00 01 04 00 00 4C 04 FD 00 1A 00 04 FF 00 02 00 08 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 00 01 07 00 9E FF 00 1A 00 11 07 00 02 07 00 94 04 07 00 30 07 00 30 07 00 23 01 04 00 00 00 00 00 00 00 00 07 00 9E 00 00
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  194    234    264    296    Any
            //  264    266    264    296    Any
            //  315    355    383    413    Any
            //  383    385    383    413    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return this.timeout;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\nH\u0096\u0001R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\b¨\u0006\u000b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$Part;", "Ljava/io/Closeable;", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "body", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "(Lokhttp3/Headers;Lokio/BufferedSource;)V", "()Lokio/BufferedSource;", "()Lokhttp3/Headers;", "close", "", "okhttp" })
    public static final class Part implements Closeable
    {
        @NotNull
        private final Headers headers;
        @NotNull
        private final BufferedSource body;
        
        public Part(@NotNull final Headers headers, @NotNull final BufferedSource body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.headers = headers;
            this.body = body;
        }
        
        @JvmName(name = "headers")
        @NotNull
        public final Headers headers() {
            return this.headers;
        }
        
        @JvmName(name = "body")
        @NotNull
        public final BufferedSource body() {
            return this.body;
        }
        
        @Override
        public void close() {
            this.body.close();
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartReader$Companion;", "", "()V", "afterBoundaryOptions", "Lru/elementcraft/commons/__libraries__/okio/Options;", "getAfterBoundaryOptions", "()Lokio/Options;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Options getAfterBoundaryOptions() {
            return MultipartReader.access$getAfterBoundaryOptions$cp();
        }
    }
}
