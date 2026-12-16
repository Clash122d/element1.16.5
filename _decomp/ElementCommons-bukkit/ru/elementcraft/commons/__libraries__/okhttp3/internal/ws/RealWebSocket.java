// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.ws;

import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.net.SocketTimeoutException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.Closeable;
import kotlin.Unit;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.Exchange;
import kotlin.ranges.IntRange;
import ru.elementcraft.commons.__libraries__.okhttp3.Callback;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealCall;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import java.net.ProtocolException;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskQueue;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.Task;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import org.jetbrains.annotations.Nullable;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.okhttp3.WebSocketListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.WebSocket;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0005_`abcB?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0002\u0010\u0010J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u000206J\b\u00107\u001a\u000203H\u0016J\u001f\u00108\u001a\u0002032\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0000¢\u0006\u0002\b=J\u001a\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010\u0018H\u0016J \u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010\u00182\u0006\u0010A\u001a\u00020\fJ\u000e\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020DJ\u001c\u0010E\u001a\u0002032\n\u0010F\u001a\u00060Gj\u0002`H2\b\u00109\u001a\u0004\u0018\u00010:J\u0016\u0010I\u001a\u0002032\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010*\u001a\u00020+J\u0006\u0010J\u001a\u000203J\u0018\u0010K\u001a\u0002032\u0006\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\u0018H\u0016J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020\u0018H\u0016J\u0010\u0010L\u001a\u0002032\u0006\u0010N\u001a\u00020 H\u0016J\u0010\u0010O\u001a\u0002032\u0006\u0010P\u001a\u00020 H\u0016J\u0010\u0010Q\u001a\u0002032\u0006\u0010P\u001a\u00020 H\u0016J\u000e\u0010R\u001a\u00020\u00122\u0006\u0010P\u001a\u00020 J\u0006\u0010S\u001a\u00020\u0012J\b\u0010!\u001a\u00020\fH\u0016J\u0006\u0010'\u001a\u00020%J\u0006\u0010(\u001a\u00020%J\b\u0010T\u001a\u00020\u0006H\u0016J\b\u0010U\u001a\u000203H\u0002J\u0010\u0010V\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u0018H\u0016J\u0010\u0010V\u001a\u00020\u00122\u0006\u0010N\u001a\u00020 H\u0016J\u0018\u0010V\u001a\u00020\u00122\u0006\u0010W\u001a\u00020 2\u0006\u0010X\u001a\u00020%H\u0002J\u0006\u0010)\u001a\u00020%J\u0006\u0010Y\u001a\u000203J\r\u0010Z\u001a\u00020\u0012H\u0000¢\u0006\u0002\b[J\r\u0010\\\u001a\u000203H\u0000¢\u0006\u0002\b]J\f\u0010^\u001a\u00020\u0012*\u00020\u000eH\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket;", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader$FrameCallback;", "taskRunner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;", "originalRequest", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "listener", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener;", "random", "Ljava/util/Random;", "pingIntervalMillis", "", "extensions", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions;", "minimumDeflateSize", "(Lokhttp3/internal/concurrent/TaskRunner;Lokhttp3/Request;Lokhttp3/WebSocketListener;Ljava/util/Random;JLokhttp3/internal/ws/WebSocketExtensions;J)V", "awaitingPong", "", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "enqueuedClose", "failed", "key", "", "getListener$okhttp", "()Lokhttp3/WebSocketListener;", "messageAndCloseQueue", "Ljava/util/ArrayDeque;", "", "name", "pongQueue", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "queueSize", "reader", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;", "receivedCloseCode", "", "receivedCloseReason", "receivedPingCount", "receivedPongCount", "sentPingCount", "streams", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;", "taskQueue", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;", "writer", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;", "writerTask", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;", "awaitTermination", "", "timeout", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "cancel", "checkUpgradeSuccess", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "checkUpgradeSuccess$okhttp", "close", "code", "reason", "cancelAfterCloseMillis", "connect", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "failWebSocket", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initReaderAndWriter", "loopReader", "onReadClose", "onReadMessage", "text", "bytes", "onReadPing", "payload", "onReadPong", "pong", "processNextFrame", "request", "runWriter", "send", "data", "formatOpcode", "tearDown", "writeOneFrame", "writeOneFrame$okhttp", "writePingFrame", "writePingFrame$okhttp", "isValid", "Close", "Companion", "Message", "Streams", "WriterTask", "okhttp" })
@SourceDebugExtension({ "SMAP\nRealWebSocket.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,654:1\n1#2:655\n84#3,4:656\n90#3,13:664\n608#4,4:660\n*S KotlinDebug\n*F\n+ 1 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n*L\n269#1:656,4\n512#1:664,13\n457#1:660,4\n*E\n" })
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Request originalRequest;
    @NotNull
    private final WebSocketListener listener;
    @NotNull
    private final Random random;
    private final long pingIntervalMillis;
    @Nullable
    private WebSocketExtensions extensions;
    private long minimumDeflateSize;
    @NotNull
    private final String key;
    @Nullable
    private Call call;
    @Nullable
    private Task writerTask;
    @Nullable
    private WebSocketReader reader;
    @Nullable
    private WebSocketWriter writer;
    @NotNull
    private TaskQueue taskQueue;
    @Nullable
    private String name;
    @Nullable
    private Streams streams;
    @NotNull
    private final ArrayDeque<ByteString> pongQueue;
    @NotNull
    private final ArrayDeque<Object> messageAndCloseQueue;
    private long queueSize;
    private boolean enqueuedClose;
    private int receivedCloseCode;
    @Nullable
    private String receivedCloseReason;
    private boolean failed;
    private int sentPingCount;
    private int receivedPingCount;
    private int receivedPongCount;
    private boolean awaitingPong;
    @NotNull
    private static final List<Protocol> ONLY_HTTP1;
    private static final long MAX_QUEUE_SIZE = 16777216L;
    private static final long CANCEL_AFTER_CLOSE_MILLIS = 60000L;
    public static final long DEFAULT_MINIMUM_DEFLATE_SIZE = 1024L;
    
    public RealWebSocket(@NotNull final TaskRunner taskRunner, @NotNull final Request originalRequest, @NotNull final WebSocketListener listener, @NotNull final Random random, final long pingIntervalMillis, @Nullable final WebSocketExtensions extensions, final long minimumDeflateSize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "taskRunner"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* originalRequest */
        //     7: ldc             "originalRequest"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* listener */
        //    13: ldc             "listener"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           random
        //    20: ldc             "random"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: invokespecial   java/lang/Object.<init>:()V
        //    29: aload_0         /* this */
        //    30: aload_2         /* originalRequest */
        //    31: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.originalRequest:Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //    34: aload_0         /* this */
        //    35: aload_3         /* listener */
        //    36: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.listener:Lru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener;
        //    39: aload_0         /* this */
        //    40: aload           random
        //    42: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.random:Ljava/util/Random;
        //    45: aload_0         /* this */
        //    46: lload           pingIntervalMillis
        //    48: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.pingIntervalMillis:J
        //    51: aload_0         /* this */
        //    52: aload           extensions
        //    54: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.extensions:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions;
        //    57: aload_0         /* this */
        //    58: lload           minimumDeflateSize
        //    60: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.minimumDeflateSize:J
        //    63: aload_0         /* this */
        //    64: aload_1         /* taskRunner */
        //    65: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    68: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.taskQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    71: aload_0         /* this */
        //    72: new             Ljava/util/ArrayDeque;
        //    75: dup            
        //    76: invokespecial   java/util/ArrayDeque.<init>:()V
        //    79: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.pongQueue:Ljava/util/ArrayDeque;
        //    82: aload_0         /* this */
        //    83: new             Ljava/util/ArrayDeque;
        //    86: dup            
        //    87: invokespecial   java/util/ArrayDeque.<init>:()V
        //    90: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.messageAndCloseQueue:Ljava/util/ArrayDeque;
        //    93: aload_0         /* this */
        //    94: iconst_m1      
        //    95: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.receivedCloseCode:I
        //    98: nop            
        //    99: ldc             "GET"
        //   101: aload_0         /* this */
        //   102: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.originalRequest:Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //   105: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   108: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   111: ifne            157
        //   114: iconst_0       
        //   115: istore          $i$a$-require-RealWebSocket$1
        //   117: new             Ljava/lang/StringBuilder;
        //   120: dup            
        //   121: invokespecial   java/lang/StringBuilder.<init>:()V
        //   124: ldc             "Request must be GET: "
        //   126: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   129: aload_0         /* this */
        //   130: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.originalRequest:Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //   133: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   136: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   139: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   142: astore          null
        //   144: new             Ljava/lang/IllegalArgumentException;
        //   147: dup            
        //   148: aload           11
        //   150: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   153: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   156: athrow         
        //   157: aload_0         /* this */
        //   158: getstatic       ru/elementcraft/commons/__libraries__/okio/ByteString.Companion:Lru/elementcraft/commons/__libraries__/okio/ByteString$Companion;
        //   161: bipush          16
        //   163: newarray        B
        //   165: astore          10
        //   167: aload           10
        //   169: astore          11
        //   171: astore          14
        //   173: astore          13
        //   175: iconst_0       
        //   176: istore          $i$a$-apply-RealWebSocket$2
        //   178: aload_0         /* this */
        //   179: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.random:Ljava/util/Random;
        //   182: aload           $this$_init__u24lambda_u241
        //   184: invokevirtual   java/util/Random.nextBytes:([B)V
        //   187: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   190: astore          15
        //   192: aload           13
        //   194: aload           14
        //   196: aload           10
        //   198: iconst_0       
        //   199: iconst_0       
        //   200: iconst_3       
        //   201: aconst_null    
        //   202: invokestatic    ru/elementcraft/commons/__libraries__/okio/ByteString$Companion.of$default:(Lru/elementcraft/commons/__libraries__/okio/ByteString$Companion;[BIIILjava/lang/Object;)Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   205: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.base64:()Ljava/lang/String;
        //   208: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.key:Ljava/lang/String;
        //   211: nop            
        //   212: return         
        //    StackMapTable: 00 01 FF 00 9D 00 08 07 00 02 07 00 CD 07 00 88 07 00 FA 07 00 FC 04 07 00 FE 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final WebSocketListener getListener$okhttp() {
        return this.listener;
    }
    
    @NotNull
    @Override
    public Request request() {
        return this.originalRequest;
    }
    
    @Override
    public synchronized long queueSize() {
        return this.queueSize;
    }
    
    @Override
    public void cancel() {
        final Call call = this.call;
        Intrinsics.checkNotNull(call);
        call.cancel();
    }
    
    public final void connect(@NotNull final OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        if (this.originalRequest.header("Sec-WebSocket-Extensions") != null) {
            this.failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        final OkHttpClient webSocketClient = client.newBuilder().eventListener(EventListener.NONE).protocols(RealWebSocket.ONLY_HTTP1).build();
        final Request request = this.originalRequest.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.key).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        this.call = new RealCall(webSocketClient, request, true);
        final Call call = this.call;
        Intrinsics.checkNotNull(call);
        call.enqueue((Callback)new RealWebSocket$connect.RealWebSocket$connect$1(this, request));
    }
    
    private final boolean isValid(final WebSocketExtensions $this$isValid) {
        return !$this$isValid.unknownValues && $this$isValid.clientMaxWindowBits == null && ($this$isValid.serverMaxWindowBits == null || new IntRange(8, 15).contains((int)$this$isValid.serverMaxWindowBits));
    }
    
    public final void checkUpgradeSuccess$okhttp(@NotNull final Response response, @Nullable final Exchange exchange) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.code() + ' ' + response.message() + '\'');
        }
        final String headerConnection = Response.header$default(response, "Connection", null, 2, null);
        if (!StringsKt__StringsJVMKt.equals("Upgrade", headerConnection, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + headerConnection + '\'');
        }
        final String headerUpgrade = Response.header$default(response, "Upgrade", null, 2, null);
        if (!StringsKt__StringsJVMKt.equals("websocket", headerUpgrade, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + headerUpgrade + '\'');
        }
        final String headerAccept = Response.header$default(response, "Sec-WebSocket-Accept", null, 2, null);
        final String acceptExpected = ByteString.Companion.encodeUtf8(this.key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
        if (!Intrinsics.areEqual(acceptExpected, headerAccept)) {
            throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + acceptExpected + "' but was '" + headerAccept + '\'');
        }
        if (exchange == null) {
            throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
        }
    }
    
    public final void initReaderAndWriter(@NotNull final String name, @NotNull final Streams streams) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "name"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* streams */
        //     8: ldc_w           "streams"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.extensions:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions;
        //    18: dup            
        //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    22: astore_3        /* extensions */
        //    23: aload_0         /* this */
        //    24: astore          4
        //    26: aload           4
        //    28: monitorenter   
        //    29: nop            
        //    30: iconst_0       
        //    31: istore          $i$a$-synchronized-RealWebSocket$initReaderAndWriter$1
        //    33: aload_0         /* this */
        //    34: aload_1         /* name */
        //    35: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.name:Ljava/lang/String;
        //    38: aload_0         /* this */
        //    39: aload_2         /* streams */
        //    40: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.streams:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;
        //    43: aload_0         /* this */
        //    44: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //    47: dup            
        //    48: aload_2         /* streams */
        //    49: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getClient:()Z
        //    52: aload_2         /* streams */
        //    53: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getSink:()Lru/elementcraft/commons/__libraries__/okio/BufferedSink;
        //    56: aload_0         /* this */
        //    57: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.random:Ljava/util/Random;
        //    60: aload_3         /* extensions */
        //    61: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions.perMessageDeflate:Z
        //    64: aload_3         /* extensions */
        //    65: aload_2         /* streams */
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getClient:()Z
        //    69: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions.noContextTakeover:(Z)Z
        //    72: aload_0         /* this */
        //    73: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.minimumDeflateSize:J
        //    76: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter.<init>:(ZLru/elementcraft/commons/__libraries__/okio/BufferedSink;Ljava/util/Random;ZZJ)V
        //    79: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //    82: aload_0         /* this */
        //    83: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$WriterTask;
        //    86: dup            
        //    87: aload_0         /* this */
        //    88: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$WriterTask.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket;)V
        //    91: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    94: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.writerTask:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    97: aload_0         /* this */
        //    98: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.pingIntervalMillis:J
        //   101: lconst_0       
        //   102: lcmp           
        //   103: ifeq            172
        //   106: getstatic       java/util/concurrent/TimeUnit.MILLISECONDS:Ljava/util/concurrent/TimeUnit;
        //   109: aload_0         /* this */
        //   110: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.pingIntervalMillis:J
        //   113: invokevirtual   java/util/concurrent/TimeUnit.toNanos:(J)J
        //   116: lstore          pingIntervalNanos
        //   118: aload_0         /* this */
        //   119: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.taskQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   122: astore          8
        //   124: new             Ljava/lang/StringBuilder;
        //   127: dup            
        //   128: invokespecial   java/lang/StringBuilder.<init>:()V
        //   131: aload_1         /* name */
        //   132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   135: ldc_w           " ping"
        //   138: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   141: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   144: astore          name$iv
        //   146: iconst_0       
        //   147: istore          $i$f$schedule
        //   149: aload           this_$iv
        //   151: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$initReaderAndWriter$lambda$3$$inlined$schedule$1;
        //   154: dup            
        //   155: aload           name$iv
        //   157: aload_0         /* this */
        //   158: lload           pingIntervalNanos
        //   160: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$initReaderAndWriter$lambda$3$$inlined$schedule$1.<init>:(Ljava/lang/String;Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket;J)V
        //   163: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   166: lload           pingIntervalNanos
        //   168: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   171: nop            
        //   172: aload_0         /* this */
        //   173: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.messageAndCloseQueue:Ljava/util/ArrayDeque;
        //   176: checkcast       Ljava/util/Collection;
        //   179: invokeinterface java/util/Collection.isEmpty:()Z
        //   184: ifne            191
        //   187: iconst_1       
        //   188: goto            192
        //   191: iconst_0       
        //   192: ifeq            199
        //   195: aload_0         /* this */
        //   196: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.runWriter:()V
        //   199: nop            
        //   200: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   203: astore          5
        //   205: aload           4
        //   207: monitorexit    
        //   208: goto            219
        //   211: astore          5
        //   213: aload           4
        //   215: monitorexit    
        //   216: aload           5
        //   218: athrow         
        //   219: aload_0         /* this */
        //   220: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;
        //   223: dup            
        //   224: aload_2         /* streams */
        //   225: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getClient:()Z
        //   228: aload_2         /* streams */
        //   229: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getSource:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //   232: aload_0         /* this */
        //   233: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader$FrameCallback;
        //   236: aload_3         /* extensions */
        //   237: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions.perMessageDeflate:Z
        //   240: aload_3         /* extensions */
        //   241: aload_2         /* streams */
        //   242: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams.getClient:()Z
        //   245: ifne            252
        //   248: iconst_1       
        //   249: goto            253
        //   252: iconst_0       
        //   253: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions.noContextTakeover:(Z)Z
        //   256: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader.<init>:(ZLru/elementcraft/commons/__libraries__/okio/BufferedSource;Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader$FrameCallback;ZZ)V
        //   259: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.reader:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;
        //   262: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 08 FE 00 AC 07 00 FE 07 00 02 01 12 40 01 06 FF 00 0B 00 05 07 00 02 07 01 B3 07 00 90 07 00 FE 07 00 02 00 01 07 02 0E FC 00 07 07 01 07 FF 00 20 00 06 07 00 02 07 01 B3 07 00 90 07 00 FE 07 00 02 07 01 07 00 08 07 00 02 08 00 DC 08 00 DC 01 07 02 14 07 00 08 01 07 00 FE FF 00 00 00 06 07 00 02 07 01 B3 07 00 90 07 00 FE 07 00 02 07 01 07 00 09 07 00 02 08 00 DC 08 00 DC 01 07 02 14 07 00 08 01 07 00 FE 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  29     205    211    219    Any
        //  211    213    211    219    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void loopReader() throws IOException {
        while (this.receivedCloseCode == -1) {
            final WebSocketReader reader = this.reader;
            Intrinsics.checkNotNull(reader);
            reader.processNextFrame();
        }
    }
    
    public final boolean processNextFrame() throws IOException {
        boolean b;
        try {
            final WebSocketReader reader = this.reader;
            Intrinsics.checkNotNull(reader);
            reader.processNextFrame();
            b = (this.receivedCloseCode == -1);
        }
        catch (final Exception e) {
            this.failWebSocket(e, null);
            b = false;
        }
        return b;
    }
    
    public final void awaitTermination(final long timeout, @NotNull final TimeUnit timeUnit) throws InterruptedException {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.taskQueue.idleLatch().await(timeout, timeUnit);
    }
    
    public final void tearDown() throws InterruptedException {
        this.taskQueue.shutdown();
        this.taskQueue.idleLatch().await(10L, TimeUnit.SECONDS);
    }
    
    public final synchronized int sentPingCount() {
        return this.sentPingCount;
    }
    
    public final synchronized int receivedPingCount() {
        return this.receivedPingCount;
    }
    
    public final synchronized int receivedPongCount() {
        return this.receivedPongCount;
    }
    
    @Override
    public void onReadMessage(@NotNull final String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        this.listener.onMessage(this, text);
    }
    
    @Override
    public void onReadMessage(@NotNull final ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.listener.onMessage(this, bytes);
    }
    
    @Override
    public synchronized void onReadPing(@NotNull final ByteString payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.failed || (this.enqueuedClose && this.messageAndCloseQueue.isEmpty())) {
            return;
        }
        this.pongQueue.add(payload);
        this.runWriter();
        ++this.receivedPingCount;
    }
    
    @Override
    public synchronized void onReadPong(@NotNull final ByteString payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        ++this.receivedPongCount;
        this.awaitingPong = false;
    }
    
    @Override
    public void onReadClose(final int code, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (code == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Object toClose = null;
        Object readerToClose = null;
        Object writerToClose = null;
        synchronized (this) {
            final int n = 0;
            if (this.receivedCloseCode != -1) {
                final int n2 = 0;
                throw new IllegalStateException("already closed".toString());
            }
            this.receivedCloseCode = code;
            this.receivedCloseReason = reason;
            if (this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
                toClose = this.streams;
                this.streams = null;
                readerToClose = this.reader;
                this.reader = null;
                writerToClose = this.writer;
                this.writer = null;
                this.taskQueue.shutdown();
            }
            final Unit instance = Unit.INSTANCE;
        }
        try {
            this.listener.onClosing(this, code, reason);
            if (toClose != null) {
                this.listener.onClosed(this, code, reason);
            }
            final Object o = toClose;
            if (o != null) {
                Util.closeQuietly((Closeable)o);
            }
            final Object o2 = readerToClose;
            if (o2 != null) {
                Util.closeQuietly((Closeable)o2);
            }
            final Object o3 = writerToClose;
            if (o3 != null) {
                Util.closeQuietly((Closeable)o3);
            }
        }
        finally {
            final Streams streams = (Streams)toClose;
            if (streams != null) {
                Util.closeQuietly(streams);
            }
            final WebSocketReader webSocketReader = (WebSocketReader)readerToClose;
            if (webSocketReader != null) {
                Util.closeQuietly(webSocketReader);
            }
            final WebSocketWriter webSocketWriter = (WebSocketWriter)writerToClose;
            if (webSocketWriter != null) {
                Util.closeQuietly(webSocketWriter);
            }
        }
    }
    
    @Override
    public boolean send(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.send(ByteString.Companion.encodeUtf8(text), 1);
    }
    
    @Override
    public boolean send(@NotNull final ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.send(bytes, 2);
    }
    
    private final synchronized boolean send(final ByteString data, final int formatOpcode) {
        if (this.failed || this.enqueuedClose) {
            return false;
        }
        if (this.queueSize + data.size() > 16777216L) {
            this.close(1001, null);
            return false;
        }
        this.queueSize += data.size();
        this.messageAndCloseQueue.add(new Message(formatOpcode, data));
        this.runWriter();
        return true;
    }
    
    public final synchronized boolean pong(@NotNull final ByteString payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.failed || (this.enqueuedClose && this.messageAndCloseQueue.isEmpty())) {
            return false;
        }
        this.pongQueue.add(payload);
        this.runWriter();
        return true;
    }
    
    @Override
    public boolean close(final int code, @Nullable final String reason) {
        return this.close(code, reason, 60000L);
    }
    
    public final synchronized boolean close(final int code, @Nullable final String reason, final long cancelAfterCloseMillis) {
        WebSocketProtocol.INSTANCE.validateCloseCode(code);
        ByteString reasonBytes = null;
        if (reason != null) {
            reasonBytes = ByteString.Companion.encodeUtf8(reason);
            if (reasonBytes.size() > 123L) {
                final int n = 0;
                throw new IllegalArgumentException(("reason.size() > 123: " + reason).toString());
            }
        }
        if (this.failed || this.enqueuedClose) {
            return false;
        }
        this.enqueuedClose = true;
        this.messageAndCloseQueue.add(new Close(code, reasonBytes, cancelAfterCloseMillis));
        this.runWriter();
        return true;
    }
    
    private final void runWriter() {
        final Object $this$assertThreadHoldsLock$iv = this;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        final Task writerTask = this.writerTask;
        if (writerTask != null) {
            TaskQueue.schedule$default(this.taskQueue, writerTask, 0L, 2, null);
        }
    }
    
    public final boolean writeOneFrame$okhttp() throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* writer */
        //     2: aconst_null    
        //     3: astore_2        /* pong */
        //     4: aconst_null    
        //     5: astore_3        /* messageOrClose */
        //     6: iconst_0       
        //     7: istore          receivedCloseCode
        //     9: iconst_m1      
        //    10: istore          receivedCloseCode
        //    12: aconst_null    
        //    13: astore          receivedCloseReason
        //    15: aconst_null    
        //    16: astore          streamsToClose
        //    18: aconst_null    
        //    19: astore          readerToClose
        //    21: aconst_null    
        //    22: astore          writerToClose
        //    24: aload_0         /* this */
        //    25: astore          9
        //    27: aload           9
        //    29: monitorenter   
        //    30: nop            
        //    31: iconst_0       
        //    32: istore          $i$a$-synchronized-RealWebSocket$writeOneFrame$1
        //    34: aload_0         /* this */
        //    35: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.failed:Z
        //    38: ifeq            50
        //    41: iconst_0       
        //    42: istore          20
        //    44: aload           9
        //    46: monitorexit    
        //    47: iload           20
        //    49: ireturn        
        //    50: aload_0         /* this */
        //    51: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //    54: astore_1        /* writer */
        //    55: aload_0         /* this */
        //    56: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.pongQueue:Ljava/util/ArrayDeque;
        //    59: invokevirtual   java/util/ArrayDeque.poll:()Ljava/lang/Object;
        //    62: astore_2        /* pong */
        //    63: aload_2         /* pong */
        //    64: ifnonnull       238
        //    67: aload_0         /* this */
        //    68: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.messageAndCloseQueue:Ljava/util/ArrayDeque;
        //    71: invokevirtual   java/util/ArrayDeque.poll:()Ljava/lang/Object;
        //    74: astore_3        /* messageOrClose */
        //    75: aload_3         /* messageOrClose */
        //    76: instanceof      Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close;
        //    79: ifeq            225
        //    82: aload_0         /* this */
        //    83: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.receivedCloseCode:I
        //    86: istore          receivedCloseCode
        //    88: aload_0         /* this */
        //    89: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.receivedCloseReason:Ljava/lang/String;
        //    92: astore          receivedCloseReason
        //    94: iload           receivedCloseCode
        //    96: iconst_m1      
        //    97: if_icmpeq       143
        //   100: aload_0         /* this */
        //   101: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.streams:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;
        //   104: astore          streamsToClose
        //   106: aload_0         /* this */
        //   107: aconst_null    
        //   108: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.streams:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;
        //   111: aload_0         /* this */
        //   112: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.reader:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;
        //   115: astore          readerToClose
        //   117: aload_0         /* this */
        //   118: aconst_null    
        //   119: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.reader:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;
        //   122: aload_0         /* this */
        //   123: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //   126: astore          writerToClose
        //   128: aload_0         /* this */
        //   129: aconst_null    
        //   130: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //   133: aload_0         /* this */
        //   134: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.taskQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   137: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.shutdown:()V
        //   140: goto            238
        //   143: aload_3         /* messageOrClose */
        //   144: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close;
        //   147: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close.getCancelAfterCloseMillis:()J
        //   150: lstore          cancelAfterCloseMillis
        //   152: aload_0         /* this */
        //   153: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.taskQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   156: astore          13
        //   158: new             Ljava/lang/StringBuilder;
        //   161: dup            
        //   162: invokespecial   java/lang/StringBuilder.<init>:()V
        //   165: aload_0         /* this */
        //   166: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.name:Ljava/lang/String;
        //   169: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   172: ldc_w           " cancel"
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   181: astore          14
        //   183: getstatic       java/util/concurrent/TimeUnit.MILLISECONDS:Ljava/util/concurrent/TimeUnit;
        //   186: lload           cancelAfterCloseMillis
        //   188: invokevirtual   java/util/concurrent/TimeUnit.toNanos:(J)J
        //   191: lstore          delayNanos$iv
        //   193: iconst_1       
        //   194: istore          cancelable$iv
        //   196: iconst_0       
        //   197: istore          $i$f$execute
        //   199: aload           $this$iv
        //   201: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$writeOneFrame$lambda$8$$inlined$execute$default$1;
        //   204: dup            
        //   205: aload           name$iv
        //   207: iload           cancelable$iv
        //   209: aload_0         /* this */
        //   210: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$writeOneFrame$lambda$8$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket;)V
        //   213: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   216: lload           delayNanos$iv
        //   218: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   221: nop            
        //   222: goto            238
        //   225: aload_3         /* messageOrClose */
        //   226: ifnonnull       238
        //   229: iconst_0       
        //   230: istore          19
        //   232: aload           9
        //   234: monitorexit    
        //   235: iload           19
        //   237: ireturn        
        //   238: nop            
        //   239: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   242: astore          10
        //   244: aload           9
        //   246: monitorexit    
        //   247: goto            258
        //   250: astore          10
        //   252: aload           9
        //   254: monitorexit    
        //   255: aload           10
        //   257: athrow         
        //   258: nop            
        //   259: aload_2         /* pong */
        //   260: ifnull          278
        //   263: aload_1         /* writer */
        //   264: dup            
        //   265: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   268: aload_2         /* pong */
        //   269: checkcast       Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   272: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter.writePong:(Lru/elementcraft/commons/__libraries__/okio/ByteString;)V
        //   275: goto            423
        //   278: aload_3         /* messageOrClose */
        //   279: instanceof      Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message;
        //   282: ifeq            357
        //   285: aload_3         /* messageOrClose */
        //   286: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message;
        //   289: astore          message
        //   291: aload_1         /* writer */
        //   292: dup            
        //   293: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   296: aload           message
        //   298: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message.getFormatOpcode:()I
        //   301: aload           message
        //   303: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message.getData:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   306: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter.writeMessageFrame:(ILru/elementcraft/commons/__libraries__/okio/ByteString;)V
        //   309: aload_0         /* this */
        //   310: astore          10
        //   312: aload           10
        //   314: monitorenter   
        //   315: nop            
        //   316: iconst_0       
        //   317: istore          $i$a$-synchronized-RealWebSocket$writeOneFrame$2
        //   319: aload_0         /* this */
        //   320: aload_0         /* this */
        //   321: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.queueSize:J
        //   324: aload           message
        //   326: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message.getData:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   329: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   332: i2l            
        //   333: lsub           
        //   334: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.queueSize:J
        //   337: nop            
        //   338: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   341: astore          11
        //   343: aload           10
        //   345: monitorexit    
        //   346: goto            423
        //   349: astore          11
        //   351: aload           10
        //   353: monitorexit    
        //   354: aload           11
        //   356: athrow         
        //   357: aload_3         /* messageOrClose */
        //   358: instanceof      Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close;
        //   361: ifeq            415
        //   364: aload_3         /* messageOrClose */
        //   365: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close;
        //   368: astore          close
        //   370: aload_1         /* writer */
        //   371: dup            
        //   372: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   375: aload           close
        //   377: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close.getCode:()I
        //   380: aload           close
        //   382: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close.getReason:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   385: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter.writeClose:(ILru/elementcraft/commons/__libraries__/okio/ByteString;)V
        //   388: aload           streamsToClose
        //   390: ifnull          423
        //   393: aload_0         /* this */
        //   394: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket.listener:Lru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener;
        //   397: aload_0         /* this */
        //   398: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;
        //   401: iload           receivedCloseCode
        //   403: aload           receivedCloseReason
        //   405: dup            
        //   406: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   409: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener.onClosed:(Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;ILjava/lang/String;)V
        //   412: goto            423
        //   415: new             Ljava/lang/AssertionError;
        //   418: dup            
        //   419: invokespecial   java/lang/AssertionError.<init>:()V
        //   422: athrow         
        //   423: iconst_1       
        //   424: istore          9
        //   426: aload           streamsToClose
        //   428: dup            
        //   429: ifnull          441
        //   432: checkcast       Ljava/io/Closeable;
        //   435: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   438: goto            442
        //   441: pop            
        //   442: aload           readerToClose
        //   444: dup            
        //   445: ifnull          457
        //   448: checkcast       Ljava/io/Closeable;
        //   451: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   454: goto            458
        //   457: pop            
        //   458: aload           writerToClose
        //   460: dup            
        //   461: ifnull          473
        //   464: checkcast       Ljava/io/Closeable;
        //   467: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   470: goto            474
        //   473: pop            
        //   474: iload           9
        //   476: ireturn        
        //   477: astore          9
        //   479: aload           streamsToClose
        //   481: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;
        //   484: dup            
        //   485: ifnull          497
        //   488: checkcast       Ljava/io/Closeable;
        //   491: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   494: goto            498
        //   497: pop            
        //   498: aload           readerToClose
        //   500: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketReader;
        //   503: dup            
        //   504: ifnull          516
        //   507: checkcast       Ljava/io/Closeable;
        //   510: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   513: goto            517
        //   516: pop            
        //   517: aload           writerToClose
        //   519: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketWriter;
        //   522: dup            
        //   523: ifnull          535
        //   526: checkcast       Ljava/io/Closeable;
        //   529: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/io/Closeable;)V
        //   532: goto            536
        //   535: pop            
        //   536: aload           9
        //   538: athrow         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 18 FF 00 32 00 0B 07 00 02 05 05 05 01 05 05 05 05 07 00 02 01 00 00 FF 00 5C 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 05 05 05 07 00 02 01 00 00 FF 00 51 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 05 05 05 05 07 00 02 01 00 00 FF 00 0C 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 00 02 01 00 00 FF 00 0B 00 0A 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 00 02 00 01 07 02 0E FC 00 07 07 01 07 13 FF 00 46 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 00 8E 07 00 02 00 01 07 02 0E FF 00 07 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 00 02 07 01 07 00 00 39 FF 00 07 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 00 04 07 00 04 00 00 FF 00 11 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 01 07 00 04 00 01 07 00 90 00 4E 07 00 96 00 4E 07 01 D4 00 FF 00 02 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 00 07 00 04 00 01 07 02 0E FF 00 13 00 0B 07 00 02 07 01 D4 07 00 04 07 00 04 01 07 01 B3 07 00 90 07 00 96 07 01 D4 07 02 0E 07 00 04 00 01 07 00 90 00 51 07 00 96 00 51 07 01 D4 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  30     44     250    258    Any
        //  50     232    250    258    Any
        //  238    244    250    258    Any
        //  250    252    250    258    Any
        //  315    343    349    357    Any
        //  349    351    349    357    Any
        //  258    426    477    539    Any
        //  477    479    477    539    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void writePingFrame$okhttp() {
        Object writer = null;
        int failedPing = 0;
        synchronized (this) {
            final int n = 0;
            if (this.failed) {
                return;
            }
            final WebSocketWriter writer2 = this.writer;
            if (writer2 == null) {
                return;
            }
            writer = writer2;
            failedPing = (this.awaitingPong ? this.sentPingCount : -1);
            ++this.sentPingCount;
            this.awaitingPong = true;
            final Unit instance = Unit.INSTANCE;
        }
        if (failedPing != -1) {
            this.failWebSocket(new SocketTimeoutException("sent ping but didn't receive pong within " + this.pingIntervalMillis + "ms (after " + (failedPing - 1) + " successful ping/pongs)"), null);
            return;
        }
        try {
            ((WebSocketWriter)writer).writePing(ByteString.EMPTY);
        }
        catch (final IOException e) {
            this.failWebSocket(e, null);
        }
    }
    
    public final void failWebSocket(@NotNull final Exception e, @Nullable final Response response) {
        Intrinsics.checkNotNullParameter(e, "e");
        Object streamsToClose = null;
        Object readerToClose = null;
        Object writerToClose = null;
        synchronized (this) {
            final int n = 0;
            if (this.failed) {
                return;
            }
            this.failed = true;
            streamsToClose = this.streams;
            this.streams = null;
            readerToClose = this.reader;
            this.reader = null;
            writerToClose = this.writer;
            this.writer = null;
            this.taskQueue.shutdown();
            final Unit instance = Unit.INSTANCE;
        }
        try {
            this.listener.onFailure(this, e, response);
            final Object o = streamsToClose;
            if (o != null) {
                Util.closeQuietly((Closeable)o);
            }
            final Object o2 = readerToClose;
            if (o2 != null) {
                Util.closeQuietly((Closeable)o2);
            }
            final Object o3 = writerToClose;
            if (o3 != null) {
                Util.closeQuietly((Closeable)o3);
            }
        }
        finally {
            final Streams streams = (Streams)streamsToClose;
            if (streams != null) {
                Util.closeQuietly(streams);
            }
            final WebSocketReader webSocketReader = (WebSocketReader)readerToClose;
            if (webSocketReader != null) {
                Util.closeQuietly(webSocketReader);
            }
            final WebSocketWriter webSocketWriter = (WebSocketWriter)writerToClose;
            if (webSocketWriter != null) {
                Util.closeQuietly(webSocketWriter);
            }
        }
    }
    
    public static final /* synthetic */ String access$getName$p(final RealWebSocket $this) {
        return $this.name;
    }
    
    static {
        Companion = new Companion(null);
        ONLY_HTTP1 = CollectionsKt__CollectionsJVMKt.listOf(Protocol.HTTP_1_1);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Message;", "", "formatOpcode", "", "data", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "(ILokio/ByteString;)V", "getData", "()Lokio/ByteString;", "getFormatOpcode", "()I", "okhttp" })
    public static final class Message
    {
        private final int formatOpcode;
        @NotNull
        private final ByteString data;
        
        public Message(final int formatOpcode, @NotNull final ByteString data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.formatOpcode = formatOpcode;
            this.data = data;
        }
        
        public final int getFormatOpcode() {
            return this.formatOpcode;
        }
        
        @NotNull
        public final ByteString getData() {
            return this.data;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Close;", "", "code", "", "reason", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "cancelAfterCloseMillis", "", "(ILokio/ByteString;J)V", "getCancelAfterCloseMillis", "()J", "getCode", "()I", "getReason", "()Lokio/ByteString;", "okhttp" })
    public static final class Close
    {
        private final int code;
        @Nullable
        private final ByteString reason;
        private final long cancelAfterCloseMillis;
        
        public Close(final int code, @Nullable final ByteString reason, final long cancelAfterCloseMillis) {
            this.code = code;
            this.reason = reason;
            this.cancelAfterCloseMillis = cancelAfterCloseMillis;
        }
        
        public final int getCode() {
            return this.code;
        }
        
        @Nullable
        public final ByteString getReason() {
            return this.reason;
        }
        
        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;", "Ljava/io/Closeable;", "client", "", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "(ZLokio/BufferedSource;Lokio/BufferedSink;)V", "getClient", "()Z", "getSink", "()Lokio/BufferedSink;", "getSource", "()Lokio/BufferedSource;", "okhttp" })
    public abstract static class Streams implements Closeable
    {
        private final boolean client;
        @NotNull
        private final BufferedSource source;
        @NotNull
        private final BufferedSink sink;
        
        public Streams(final boolean client, @NotNull final BufferedSource source, @NotNull final BufferedSink sink) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            this.client = client;
            this.source = source;
            this.sink = sink;
        }
        
        public final boolean getClient() {
            return this.client;
        }
        
        @NotNull
        public final BufferedSource getSource() {
            return this.source;
        }
        
        @NotNull
        public final BufferedSink getSink() {
            return this.sink;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$WriterTask;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;", "(Lokhttp3/internal/ws/RealWebSocket;)V", "runOnce", "", "okhttp" })
    private final class WriterTask extends Task
    {
        public WriterTask() {
            super(RealWebSocket.access$getName$p(RealWebSocket.this) + " writer", false, 2, null);
        }
        
        @Override
        public long runOnce() {
            try {
                if (RealWebSocket.this.writeOneFrame$okhttp()) {
                    return 0L;
                }
            }
            catch (final IOException e) {
                RealWebSocket.this.failWebSocket(e, null);
            }
            return -1L;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Companion;", "", "()V", "CANCEL_AFTER_CLOSE_MILLIS", "", "DEFAULT_MINIMUM_DEFLATE_SIZE", "MAX_QUEUE_SIZE", "ONLY_HTTP1", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
