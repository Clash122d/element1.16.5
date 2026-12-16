// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.cache2;

import java.io.File;
import ru.elementcraft.commons.__libraries__.okio.Timeout;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.Closeable;
import kotlin.Unit;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import ru.elementcraft.commons.__libraries__.okio.Source;
import org.jetbrains.annotations.Nullable;
import java.io.RandomAccessFile;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 :2\u00020\u0001:\u0002:;B3\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\b\u00105\u001a\u0004\u0018\u00010\u0005J \u00106\u001a\u0002032\u0006\u00107\u001a\u00020\t2\u0006\u00104\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002J\u0010\u00109\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0002R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006<" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;", "", "file", "Ljava/io/RandomAccessFile;", "upstream", "Lru/elementcraft/commons/__libraries__/okio/Source;", "upstreamPos", "", "metadata", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "bufferMaxSize", "(Ljava/io/RandomAccessFile;Lokio/Source;JLokio/ByteString;J)V", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getBuffer", "()Lokio/Buffer;", "getBufferMaxSize", "()J", "complete", "", "getComplete", "()Z", "setComplete", "(Z)V", "getFile", "()Ljava/io/RandomAccessFile;", "setFile", "(Ljava/io/RandomAccessFile;)V", "isClosed", "sourceCount", "", "getSourceCount", "()I", "setSourceCount", "(I)V", "getUpstream", "()Lokio/Source;", "setUpstream", "(Lokio/Source;)V", "upstreamBuffer", "getUpstreamBuffer", "getUpstreamPos", "setUpstreamPos", "(J)V", "upstreamReader", "Ljava/lang/Thread;", "getUpstreamReader", "()Ljava/lang/Thread;", "setUpstreamReader", "(Ljava/lang/Thread;)V", "commit", "", "upstreamSize", "newSource", "writeHeader", "prefix", "metadataSize", "writeMetadata", "Companion", "RelaySource", "okhttp" })
public final class Relay
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private RandomAccessFile file;
    @Nullable
    private Source upstream;
    private long upstreamPos;
    @NotNull
    private final ByteString metadata;
    private final long bufferMaxSize;
    @Nullable
    private Thread upstreamReader;
    @NotNull
    private final Buffer upstreamBuffer;
    private boolean complete;
    @NotNull
    private final Buffer buffer;
    private int sourceCount;
    private static final int SOURCE_UPSTREAM = 1;
    private static final int SOURCE_FILE = 2;
    @JvmField
    @NotNull
    public static final ByteString PREFIX_CLEAN;
    @JvmField
    @NotNull
    public static final ByteString PREFIX_DIRTY;
    private static final long FILE_HEADER_SIZE = 32L;
    
    private Relay(final RandomAccessFile file, final Source upstream, final long upstreamPos, final ByteString metadata, final long bufferMaxSize) {
        this.file = file;
        this.upstream = upstream;
        this.upstreamPos = upstreamPos;
        this.metadata = metadata;
        this.bufferMaxSize = bufferMaxSize;
        this.upstreamBuffer = new Buffer();
        this.complete = (this.upstream == null);
        this.buffer = new Buffer();
    }
    
    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }
    
    public final void setFile(@Nullable final RandomAccessFile <set-?>) {
        this.file = <set-?>;
    }
    
    @Nullable
    public final Source getUpstream() {
        return this.upstream;
    }
    
    public final void setUpstream(@Nullable final Source <set-?>) {
        this.upstream = <set-?>;
    }
    
    public final long getUpstreamPos() {
        return this.upstreamPos;
    }
    
    public final void setUpstreamPos(final long <set-?>) {
        this.upstreamPos = <set-?>;
    }
    
    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }
    
    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }
    
    public final void setUpstreamReader(@Nullable final Thread <set-?>) {
        this.upstreamReader = <set-?>;
    }
    
    @NotNull
    public final Buffer getUpstreamBuffer() {
        return this.upstreamBuffer;
    }
    
    public final boolean getComplete() {
        return this.complete;
    }
    
    public final void setComplete(final boolean <set-?>) {
        this.complete = <set-?>;
    }
    
    @NotNull
    public final Buffer getBuffer() {
        return this.buffer;
    }
    
    public final int getSourceCount() {
        return this.sourceCount;
    }
    
    public final void setSourceCount(final int <set-?>) {
        this.sourceCount = <set-?>;
    }
    
    public final boolean isClosed() {
        return this.file == null;
    }
    
    private final void writeHeader(final ByteString prefix, final long upstreamSize, final long metadataSize) throws IOException {
        final Buffer $this$writeHeader_u24lambda_u240;
        final Buffer buffer = $this$writeHeader_u24lambda_u240 = new Buffer();
        final int n = 0;
        $this$writeHeader_u24lambda_u240.write(prefix);
        $this$writeHeader_u24lambda_u240.writeLong(upstreamSize);
        $this$writeHeader_u24lambda_u240.writeLong(metadataSize);
        if ($this$writeHeader_u24lambda_u240.size() != 32L) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Buffer header = buffer;
        final RandomAccessFile file = this.file;
        Intrinsics.checkNotNull(file);
        final FileChannel channel = file.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
        final FileOperator fileOperator = new FileOperator(channel);
        fileOperator.write(0L, header, 32L);
    }
    
    private final void writeMetadata(final long upstreamSize) throws IOException {
        final Buffer metadataBuffer = new Buffer();
        metadataBuffer.write(this.metadata);
        final RandomAccessFile file = this.file;
        Intrinsics.checkNotNull(file);
        final FileChannel channel = file.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
        final FileOperator fileOperator = new FileOperator(channel);
        fileOperator.write(32L + upstreamSize, metadataBuffer, this.metadata.size());
    }
    
    public final void commit(final long upstreamSize) throws IOException {
        this.writeMetadata(upstreamSize);
        final RandomAccessFile file = this.file;
        Intrinsics.checkNotNull(file);
        file.getChannel().force(false);
        this.writeHeader(Relay.PREFIX_CLEAN, upstreamSize, this.metadata.size());
        final RandomAccessFile file2 = this.file;
        Intrinsics.checkNotNull(file2);
        file2.getChannel().force(false);
        synchronized (this) {
            final int n = 0;
            this.complete = true;
            final Unit instance = Unit.INSTANCE;
        }
        final Source upstream = this.upstream;
        if (upstream != null) {
            Util.closeQuietly(upstream);
        }
        this.upstream = null;
    }
    
    @NotNull
    public final ByteString metadata() {
        return this.metadata;
    }
    
    @Nullable
    public final Source newSource() {
        synchronized (this) {
            final int n = 0;
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
        }
        return new RelaySource();
    }
    
    static {
        Companion = new Companion(null);
        PREFIX_CLEAN = ByteString.Companion.encodeUtf8("OkHttp cache v1\n");
        PREFIX_DIRTY = ByteString.Companion.encodeUtf8("OkHttp DIRTY :(\n");
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "(Lokhttp3/internal/cache2/Relay;)V", "fileOperator", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator;", "sourcePos", "", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "close", "", "read", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "okhttp" })
    @SourceDebugExtension({ "SMAP\nRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,356:1\n563#2:357\n*S KotlinDebug\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n*L\n267#1:357\n*E\n" })
    public final class RelaySource implements Source
    {
        @NotNull
        private final Timeout timeout;
        @Nullable
        private FileOperator fileOperator;
        private long sourcePos;
        
        public RelaySource() {
            this.timeout = new Timeout();
            final RandomAccessFile file = Relay.this.getFile();
            Intrinsics.checkNotNull(file);
            final FileChannel channel = file.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
            this.fileOperator = new FileOperator(channel);
        }
        
        @Override
        public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "sink"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.fileOperator:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator;
            //    10: ifnull          17
            //    13: iconst_1       
            //    14: goto            18
            //    17: iconst_0       
            //    18: ifne            38
            //    21: ldc             "Check failed."
            //    23: astore          5
            //    25: new             Ljava/lang/IllegalStateException;
            //    28: dup            
            //    29: aload           5
            //    31: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    34: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //    37: athrow         
            //    38: aload_0         /* this */
            //    39: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //    42: astore          5
            //    44: aload_0         /* this */
            //    45: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //    48: astore          6
            //    50: aload           5
            //    52: astore          7
            //    54: aload           7
            //    56: monitorenter   
            //    57: nop            
            //    58: iconst_0       
            //    59: istore          $i$a$-synchronized-Relay$RelaySource$read$source$1
            //    61: nop            
            //    62: aload           6
            //    64: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //    67: lstore          upstreamPos
            //    69: aload_0         /* this */
            //    70: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //    73: lload           upstreamPos
            //    75: lcmp           
            //    76: ifne            130
            //    79: aload           6
            //    81: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getComplete:()Z
            //    84: ifeq            98
            //    87: ldc2_w          -1
            //    90: lstore          15
            //    92: aload           7
            //    94: monitorexit    
            //    95: lload           15
            //    97: lreturn        
            //    98: aload           6
            //   100: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamReader:()Ljava/lang/Thread;
            //   103: ifnull          118
            //   106: aload_0         /* this */
            //   107: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.timeout:Lru/elementcraft/commons/__libraries__/okio/Timeout;
            //   110: aload           6
            //   112: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Timeout.waitUntilNotified:(Ljava/lang/Object;)V
            //   115: goto            61
            //   118: aload           6
            //   120: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
            //   123: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.setUpstreamReader:(Ljava/lang/Thread;)V
            //   126: iconst_1       
            //   127: goto            216
            //   130: aload           6
            //   132: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   135: aload           6
            //   137: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   140: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
            //   143: lsub           
            //   144: lstore          bufferPos
            //   146: aload_0         /* this */
            //   147: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   150: lload           bufferPos
            //   152: lcmp           
            //   153: ifge            160
            //   156: iconst_2       
            //   157: goto            216
            //   160: lload_2         /* byteCount */
            //   161: aload           6
            //   163: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   166: aload_0         /* this */
            //   167: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   170: lsub           
            //   171: invokestatic    java/lang/Math.min:(JJ)J
            //   174: lstore          bytesToRead
            //   176: aload           6
            //   178: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   181: aload_1         /* sink */
            //   182: aload_0         /* this */
            //   183: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   186: lload           bufferPos
            //   188: lsub           
            //   189: lload           bytesToRead
            //   191: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   194: pop            
            //   195: aload_0         /* this */
            //   196: aload_0         /* this */
            //   197: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   200: lload           bytesToRead
            //   202: ladd           
            //   203: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   206: lload           bytesToRead
            //   208: lstore          13
            //   210: aload           7
            //   212: monitorexit    
            //   213: lload           13
            //   215: lreturn        
            //   216: istore          8
            //   218: aload           7
            //   220: monitorexit    
            //   221: iload           8
            //   223: goto            234
            //   226: astore          8
            //   228: aload           7
            //   230: monitorexit    
            //   231: aload           8
            //   233: athrow         
            //   234: istore          source
            //   236: iload           source
            //   238: iconst_2       
            //   239: if_icmpne       296
            //   242: lload_2         /* byteCount */
            //   243: aload_0         /* this */
            //   244: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   247: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   250: aload_0         /* this */
            //   251: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   254: lsub           
            //   255: invokestatic    java/lang/Math.min:(JJ)J
            //   258: lstore          bytesToRead
            //   260: aload_0         /* this */
            //   261: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.fileOperator:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator;
            //   264: dup            
            //   265: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   268: ldc2_w          32
            //   271: aload_0         /* this */
            //   272: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   275: ladd           
            //   276: aload_1         /* sink */
            //   277: lload           bytesToRead
            //   279: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator.read:(JLru/elementcraft/commons/__libraries__/okio/Buffer;J)V
            //   282: aload_0         /* this */
            //   283: aload_0         /* this */
            //   284: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   287: lload           bytesToRead
            //   289: ladd           
            //   290: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   293: lload           bytesToRead
            //   295: lreturn        
            //   296: nop            
            //   297: aload_0         /* this */
            //   298: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   301: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstream:()Lru/elementcraft/commons/__libraries__/okio/Source;
            //   304: dup            
            //   305: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   308: aload_0         /* this */
            //   309: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   312: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   315: aload_0         /* this */
            //   316: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   319: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBufferMaxSize:()J
            //   322: invokeinterface ru/elementcraft/commons/__libraries__/okio/Source.read:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)J
            //   327: lstore          upstreamBytesRead
            //   329: lload           upstreamBytesRead
            //   331: ldc2_w          -1
            //   334: lcmp           
            //   335: ifne            431
            //   338: aload_0         /* this */
            //   339: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   342: aload_0         /* this */
            //   343: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   346: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   349: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.commit:(J)V
            //   352: ldc2_w          -1
            //   355: lstore          7
            //   357: aload_0         /* this */
            //   358: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   361: astore          9
            //   363: aload_0         /* this */
            //   364: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   367: astore          10
            //   369: aload           9
            //   371: astore          11
            //   373: aload           11
            //   375: monitorenter   
            //   376: nop            
            //   377: iconst_0       
            //   378: istore          $i$a$-synchronized-Relay$RelaySource$read$2
            //   380: aload           10
            //   382: aconst_null    
            //   383: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.setUpstreamReader:(Ljava/lang/Thread;)V
            //   386: aload           10
            //   388: astore          $this$notifyAll$iv
            //   390: iconst_0       
            //   391: istore          $i$f$notifyAll
            //   393: aload           $this$notifyAll$iv
            //   395: ldc             "null cannot be cast to non-null type java.lang.Object"
            //   397: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   400: aload           $this$notifyAll$iv
            //   402: checkcast       Ljava/lang/Object;
            //   405: invokevirtual   java/lang/Object.notifyAll:()V
            //   408: nop            
            //   409: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   412: astore          12
            //   414: aload           11
            //   416: monitorexit    
            //   417: goto            428
            //   420: astore          12
            //   422: aload           11
            //   424: monitorexit    
            //   425: aload           12
            //   427: athrow         
            //   428: lload           7
            //   430: lreturn        
            //   431: nop            
            //   432: lload           upstreamBytesRead
            //   434: lload_2         /* byteCount */
            //   435: invokestatic    java/lang/Math.min:(JJ)J
            //   438: lstore          bytesRead
            //   440: aload_0         /* this */
            //   441: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   444: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   447: aload_1         /* sink */
            //   448: lconst_0       
            //   449: lload           bytesRead
            //   451: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   454: pop            
            //   455: aload_0         /* this */
            //   456: aload_0         /* this */
            //   457: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   460: lload           bytesRead
            //   462: ladd           
            //   463: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.sourcePos:J
            //   466: aload_0         /* this */
            //   467: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.fileOperator:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator;
            //   470: dup            
            //   471: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   474: ldc2_w          32
            //   477: aload_0         /* this */
            //   478: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   481: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   484: ladd           
            //   485: aload_0         /* this */
            //   486: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   489: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   492: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.clone:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   495: lload           upstreamBytesRead
            //   497: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/FileOperator.write:(JLru/elementcraft/commons/__libraries__/okio/Buffer;J)V
            //   500: aload_0         /* this */
            //   501: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   504: astore          9
            //   506: aload_0         /* this */
            //   507: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   510: astore          10
            //   512: aload           9
            //   514: astore          11
            //   516: aload           11
            //   518: monitorenter   
            //   519: nop            
            //   520: iconst_0       
            //   521: istore          $i$a$-synchronized-Relay$RelaySource$read$1
            //   523: aload           10
            //   525: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   528: aload           10
            //   530: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   533: lload           upstreamBytesRead
            //   535: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.write:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)V
            //   538: aload           10
            //   540: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   543: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
            //   546: aload           10
            //   548: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBufferMaxSize:()J
            //   551: lcmp           
            //   552: ifle            577
            //   555: aload           10
            //   557: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   560: aload           10
            //   562: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
            //   565: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
            //   568: aload           10
            //   570: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getBufferMaxSize:()J
            //   573: lsub           
            //   574: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
            //   577: aload           10
            //   579: aload           10
            //   581: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.getUpstreamPos:()J
            //   584: lload           upstreamBytesRead
            //   586: ladd           
            //   587: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.setUpstreamPos:(J)V
            //   590: nop            
            //   591: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   594: astore          12
            //   596: aload           11
            //   598: monitorexit    
            //   599: goto            610
            //   602: astore          12
            //   604: aload           11
            //   606: monitorexit    
            //   607: aload           12
            //   609: athrow         
            //   610: lload           bytesRead
            //   612: lstore          9
            //   614: aload_0         /* this */
            //   615: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   618: astore          11
            //   620: aload_0         /* this */
            //   621: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   624: astore          12
            //   626: aload           11
            //   628: astore          13
            //   630: aload           13
            //   632: monitorenter   
            //   633: nop            
            //   634: iconst_0       
            //   635: istore          $i$a$-synchronized-Relay$RelaySource$read$2
            //   637: aload           12
            //   639: aconst_null    
            //   640: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.setUpstreamReader:(Ljava/lang/Thread;)V
            //   643: aload           12
            //   645: astore          $this$notifyAll$iv
            //   647: iconst_0       
            //   648: istore          $i$f$notifyAll
            //   650: aload           $this$notifyAll$iv
            //   652: ldc             "null cannot be cast to non-null type java.lang.Object"
            //   654: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   657: aload           $this$notifyAll$iv
            //   659: checkcast       Ljava/lang/Object;
            //   662: invokevirtual   java/lang/Object.notifyAll:()V
            //   665: nop            
            //   666: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   669: astore          14
            //   671: aload           13
            //   673: monitorexit    
            //   674: goto            685
            //   677: astore          14
            //   679: aload           13
            //   681: monitorexit    
            //   682: aload           14
            //   684: athrow         
            //   685: lload           9
            //   687: lreturn        
            //   688: astore          null
            //   690: aload_0         /* this */
            //   691: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   694: astore          6
            //   696: aload_0         /* this */
            //   697: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$RelaySource.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;
            //   700: astore          7
            //   702: aload           6
            //   704: astore          8
            //   706: aload           8
            //   708: monitorenter   
            //   709: nop            
            //   710: iconst_0       
            //   711: istore          $i$a$-synchronized-Relay$RelaySource$read$2
            //   713: aload           7
            //   715: aconst_null    
            //   716: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay.setUpstreamReader:(Ljava/lang/Thread;)V
            //   719: aload           7
            //   721: astore          $this$notifyAll$iv
            //   723: iconst_0       
            //   724: istore          $i$f$notifyAll
            //   726: aload           $this$notifyAll$iv
            //   728: ldc             "null cannot be cast to non-null type java.lang.Object"
            //   730: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   733: aload           $this$notifyAll$iv
            //   735: invokevirtual   java/lang/Object.notifyAll:()V
            //   738: nop            
            //   739: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   742: astore          9
            //   744: aload           8
            //   746: monitorexit    
            //   747: goto            758
            //   750: astore          9
            //   752: aload           8
            //   754: monitorexit    
            //   755: aload           9
            //   757: athrow         
            //   758: aload           5
            //   760: athrow         
            //    Exceptions:
            //  throws java.io.IOException
            //    StackMapTable: 00 17 11 40 01 13 FF 00 16 00 08 07 00 02 07 00 6F 04 00 07 00 2B 07 00 2B 07 00 2B 01 00 00 FC 00 24 04 13 0B 1D 77 01 FF 00 09 00 07 07 00 02 07 00 6F 04 00 07 00 2B 07 00 2B 07 00 2B 00 01 07 00 9E FF 00 07 00 09 07 00 02 07 00 6F 04 00 07 00 2B 07 00 2B 07 00 2B 01 04 00 01 01 FF 00 3D 00 09 07 00 02 07 00 6F 04 01 07 00 2B 07 00 2B 07 00 2B 01 04 00 00 FF 00 7B 00 09 07 00 02 07 00 6F 04 01 04 04 07 00 2B 07 00 2B 07 00 2B 00 01 07 00 9E FE 00 07 07 00 BC 07 00 2B 01 FF 00 02 00 08 07 00 02 07 00 6F 04 01 04 07 00 2B 01 04 00 00 FF 00 91 00 0A 07 00 02 07 00 6F 04 01 04 04 07 00 2B 07 00 2B 07 00 2B 01 00 00 FF 00 18 00 09 07 00 02 07 00 6F 04 01 04 04 07 00 2B 07 00 2B 07 00 2B 00 01 07 00 9E FC 00 07 07 00 BC FF 00 42 00 0A 07 00 02 07 00 6F 04 01 04 04 04 07 00 2B 07 00 2B 07 00 2B 00 01 07 00 9E FE 00 07 07 00 BC 07 00 2B 01 FF 00 02 00 04 07 00 02 07 00 6F 04 01 00 01 07 00 9E FF 00 3D 00 08 07 00 02 07 00 6F 04 01 07 00 9E 07 00 2B 07 00 2B 07 00 2B 00 01 07 00 9E FE 00 07 07 00 BC 07 00 2B 01
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  57     92     226    234    Any
            //  98     210    226    234    Any
            //  216    218    226    234    Any
            //  226    228    226    234    Any
            //  376    414    420    428    Any
            //  420    422    420    428    Any
            //  519    596    602    610    Any
            //  602    604    602    610    Any
            //  633    671    677    685    Any
            //  677    679    677    685    Any
            //  709    744    750    758    Any
            //  750    752    750    758    Any
            //  296    357    688    761    Any
            //  431    614    688    761    Any
            //  688    690    688    761    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
            //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
            //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public Timeout timeout() {
            return this.timeout;
        }
        
        @Override
        public void close() throws IOException {
            if (this.fileOperator == null) {
                return;
            }
            this.fileOperator = null;
            Object fileToClose = null;
            final Relay this$0 = Relay.this;
            final Relay this$2 = Relay.this;
            synchronized (this$0) {
                final int n = 0;
                this$2.setSourceCount(this$2.getSourceCount() - 1);
                if (this$2.getSourceCount() == 0) {
                    fileToClose = this$2.getFile();
                    this$2.setFile(null);
                }
                final Unit instance = Unit.INSTANCE;
            }
            final Object o = fileToClose;
            if (o != null) {
                Util.closeQuietly((Closeable)o);
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay$Companion;", "", "()V", "FILE_HEADER_SIZE", "", "PREFIX_CLEAN", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "PREFIX_DIRTY", "SOURCE_FILE", "", "SOURCE_UPSTREAM", "edit", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/cache2/Relay;", "file", "Ljava/io/File;", "upstream", "Lru/elementcraft/commons/__libraries__/okio/Source;", "metadata", "bufferMaxSize", "read", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Relay edit(@NotNull final File file, @NotNull final Source upstream, @NotNull final ByteString metadata, final long bufferMaxSize) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(upstream, "upstream");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            final RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            final Relay result = new Relay(randomAccessFile, upstream, 0L, metadata, bufferMaxSize, null);
            randomAccessFile.setLength(0L);
            result.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return result;
        }
        
        @NotNull
        public final Relay read(@NotNull final File file) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            final RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            final FileChannel channel = randomAccessFile.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "randomAccessFile.channel");
            final FileOperator fileOperator = new FileOperator(channel);
            final Buffer header = new Buffer();
            fileOperator.read(0L, header, 32L);
            final ByteString prefix = header.readByteString(Relay.PREFIX_CLEAN.size());
            if (!Intrinsics.areEqual(prefix, Relay.PREFIX_CLEAN)) {
                throw new IOException("unreadable cache file");
            }
            final long upstreamSize = header.readLong();
            final long metadataSize = header.readLong();
            final Buffer metadataBuffer = new Buffer();
            fileOperator.read(32L + upstreamSize, metadataBuffer, metadataSize);
            final ByteString metadata = metadataBuffer.readByteString();
            return new Relay(randomAccessFile, null, upstreamSize, metadata, 0L, null);
        }
    }
}
