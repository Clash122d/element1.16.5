// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import kotlin.jvm.JvmField;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import kotlin.jvm.JvmOverloads;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.Ref;
import java.io.InterruptedIOException;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import java.io.IOException;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskQueue;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u0099\u00012\u00020\u0001:\b\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010P\u001a\u00020QJ\b\u0010R\u001a\u00020QH\u0016J'\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u00010WH\u0000¢\u0006\u0002\bXJ\u0012\u0010Y\u001a\u00020Q2\b\u0010Z\u001a\u0004\u0018\u00010WH\u0002J\u0006\u0010[\u001a\u00020QJ\u0010\u0010\\\u001a\u0004\u0018\u00010B2\u0006\u0010]\u001a\u00020\u0012J\u000e\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0006J&\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tH\u0002J\u001c\u0010`\u001a\u00020B2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0006\u0010f\u001a\u00020\u0012J-\u0010g\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\bmJ+\u0010n\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\boJ#\u0010p\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0002\bqJ\u001d\u0010r\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0002\btJ$\u0010u\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0015\u0010v\u001a\u00020\t2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\bwJ\u0017\u0010x\u001a\u0004\u0018\u00010B2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\byJ\r\u0010z\u001a\u00020QH\u0000¢\u0006\u0002\b{J\u000e\u0010|\u001a\u00020Q2\u0006\u0010}\u001a\u00020&J\u000e\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u00020TJ\u001e\u0010\u0080\u0001\u001a\u00020Q2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020FH\u0007J\u0018\u0010\u0082\u0001\u001a\u00020Q2\u0007\u0010\u0083\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0084\u0001J,\u0010\u0085\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0006\u0010k\u001a\u00020\u0006J/\u0010\u0089\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0003\b\u008b\u0001J\u0007\u0010\u008c\u0001\u001a\u00020QJ\"\u0010\u008c\u0001\u001a\u00020Q2\u0007\u0010\u008d\u0001\u001a\u00020\t2\u0007\u0010\u008e\u0001\u001a\u00020\u00122\u0007\u0010\u008f\u0001\u001a\u00020\u0012J\u0007\u0010\u0090\u0001\u001a\u00020QJ\u001f\u0010\u0091\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020TH\u0000¢\u0006\u0003\b\u0092\u0001J\u001f\u0010\u0093\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0003\b\u0094\u0001J \u0010\u0095\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0096\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0097\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010(\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001e\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0015\u00107\u001a\u000608R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020=X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020B0AX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010G\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u001e\u0010I\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u00104R\u0011\u0010K\u001a\u00020L¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u000e\u0010O\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "Ljava/io/Closeable;", "builder", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder;", "(Lokhttp3/internal/http2/Http2Connection$Builder;)V", "awaitPingsSent", "", "awaitPongsReceived", "client", "", "getClient$okhttp", "()Z", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "currentPushRequests", "", "", "degradedPingsSent", "degradedPongDeadlineNs", "degradedPongsReceived", "intervalPingsSent", "intervalPongsReceived", "isShutdown", "lastGoodStreamId", "getLastGoodStreamId$okhttp", "()I", "setLastGoodStreamId$okhttp", "(I)V", "listener", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "nextStreamId", "getNextStreamId$okhttp", "setNextStreamId$okhttp", "okHttpSettings", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "getOkHttpSettings", "()Lokhttp3/internal/http2/Settings;", "peerSettings", "getPeerSettings", "setPeerSettings", "(Lokhttp3/internal/http2/Settings;)V", "pushObserver", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/PushObserver;", "pushQueue", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;", "<set-?>", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "readBytesTotal", "getReadBytesTotal", "readerRunnable", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;", "getReaderRunnable", "()Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "settingsListenerQueue", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "streams", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;", "getStreams$okhttp", "()Ljava/util/Map;", "taskRunner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;", "writeBytesMaximum", "getWriteBytesMaximum", "writeBytesTotal", "getWriteBytesTotal", "writer", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;", "getWriter", "()Lokhttp3/internal/http2/Http2Writer;", "writerQueue", "awaitPong", "", "close", "connectionCode", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "streamCode", "cause", "Ljava/io/IOException;", "close$okhttp", "failConnection", "e", "flush", "getStream", "id", "isHealthy", "nowNs", "newStream", "associatedStreamId", "requestHeaders", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "out", "openStreamCount", "pushDataLater", "streamId", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "byteCount", "inFinished", "pushDataLater$okhttp", "pushHeadersLater", "pushHeadersLater$okhttp", "pushRequestLater", "pushRequestLater$okhttp", "pushResetLater", "errorCode", "pushResetLater$okhttp", "pushStream", "pushedStream", "pushedStream$okhttp", "removeStream", "removeStream$okhttp", "sendDegradedPingLater", "sendDegradedPingLater$okhttp", "setSettings", "settings", "shutdown", "statusCode", "start", "sendConnectionPreface", "updateConnectionFlowControl", "read", "updateConnectionFlowControl$okhttp", "writeData", "outFinished", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "writeHeaders", "alternating", "writeHeaders$okhttp", "writePing", "reply", "payload1", "payload2", "writePingAndAwaitPong", "writeSynReset", "writeSynReset$okhttp", "writeSynResetLater", "writeSynResetLater$okhttp", "writeWindowUpdateLater", "unacknowledgedBytesRead", "writeWindowUpdateLater$okhttp", "Builder", "Companion", "Listener", "ReaderRunnable", "okhttp" })
@SourceDebugExtension({ "SMAP\nHttp2Connection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 2 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1006:1\n84#2,4:1007\n90#2,13:1014\n90#2,13:1027\n90#2,13:1069\n90#2,13:1082\n90#2,13:1095\n90#2,13:1108\n90#2,13:1121\n90#2,13:1134\n563#3:1011\n557#3:1013\n557#3:1040\n615#3,4:1041\n402#3,5:1045\n402#3,5:1053\n402#3,5:1059\n402#3,5:1064\n1#4:1012\n37#5,2:1050\n13309#6:1052\n13310#6:1058\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n152#1:1007,4\n340#1:1014,13\n361#1:1027,13\n506#1:1069,13\n554#1:1082,13\n893#1:1095,13\n911#1:1108,13\n938#1:1121,13\n952#1:1134,13\n183#1:1011\n319#1:1013\n402#1:1040\n446#1:1041,4\n448#1:1045,5\n461#1:1053,5\n467#1:1059,5\n472#1:1064,5\n455#1:1050,2\n460#1:1052\n460#1:1058\n*E\n" })
public final class Http2Connection implements Closeable
{
    @NotNull
    public static final Companion Companion;
    private final boolean client;
    @NotNull
    private final Listener listener;
    @NotNull
    private final Map<Integer, Http2Stream> streams;
    @NotNull
    private final String connectionName;
    private int lastGoodStreamId;
    private int nextStreamId;
    private boolean isShutdown;
    @NotNull
    private final TaskRunner taskRunner;
    @NotNull
    private final TaskQueue writerQueue;
    @NotNull
    private final TaskQueue pushQueue;
    @NotNull
    private final TaskQueue settingsListenerQueue;
    @NotNull
    private final PushObserver pushObserver;
    private long intervalPingsSent;
    private long intervalPongsReceived;
    private long degradedPingsSent;
    private long degradedPongsReceived;
    private long awaitPingsSent;
    private long awaitPongsReceived;
    private long degradedPongDeadlineNs;
    @NotNull
    private final Settings okHttpSettings;
    @NotNull
    private Settings peerSettings;
    private long readBytesTotal;
    private long readBytesAcknowledged;
    private long writeBytesTotal;
    private long writeBytesMaximum;
    @NotNull
    private final Socket socket;
    @NotNull
    private final Http2Writer writer;
    @NotNull
    private final ReaderRunnable readerRunnable;
    @NotNull
    private final Set<Integer> currentPushRequests;
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    @NotNull
    private static final Settings DEFAULT_SETTINGS;
    public static final int INTERVAL_PING = 1;
    public static final int DEGRADED_PING = 2;
    public static final int AWAIT_PING = 3;
    public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
    
    public Http2Connection(@NotNull final Builder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "builder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* builder */
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getClient$okhttp:()Z
        //    15: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.client:Z
        //    18: aload_0         /* this */
        //    19: aload_1         /* builder */
        //    20: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getListener$okhttp:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;
        //    23: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.listener:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;
        //    26: aload_0         /* this */
        //    27: new             Ljava/util/LinkedHashMap;
        //    30: dup            
        //    31: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    34: checkcast       Ljava/util/Map;
        //    37: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.streams:Ljava/util/Map;
        //    40: aload_0         /* this */
        //    41: aload_1         /* builder */
        //    42: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getConnectionName$okhttp:()Ljava/lang/String;
        //    45: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    48: aload_0         /* this */
        //    49: aload_1         /* builder */
        //    50: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getClient$okhttp:()Z
        //    53: ifeq            60
        //    56: iconst_3       
        //    57: goto            61
        //    60: iconst_2       
        //    61: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.nextStreamId:I
        //    64: aload_0         /* this */
        //    65: aload_1         /* builder */
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getTaskRunner$okhttp:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //    69: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.taskRunner:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //    72: aload_0         /* this */
        //    73: aload_0         /* this */
        //    74: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.taskRunner:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //    77: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    80: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    83: aload_0         /* this */
        //    84: aload_0         /* this */
        //    85: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.taskRunner:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //    88: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    91: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    94: aload_0         /* this */
        //    95: aload_0         /* this */
        //    96: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.taskRunner:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
        //    99: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   102: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.settingsListenerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   105: aload_0         /* this */
        //   106: aload_1         /* builder */
        //   107: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getPushObserver$okhttp:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/PushObserver;
        //   110: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushObserver:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/PushObserver;
        //   113: aload_0         /* this */
        //   114: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   117: dup            
        //   118: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.<init>:()V
        //   121: astore_2       
        //   122: aload_2        
        //   123: astore_3       
        //   124: astore          7
        //   126: iconst_0       
        //   127: istore          $i$a$-apply-Http2Connection$okHttpSettings$1
        //   129: aload_1         /* builder */
        //   130: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getClient$okhttp:()Z
        //   133: ifeq            145
        //   136: aload_3         /* $this$okHttpSettings_u24lambda_u240 */
        //   137: bipush          7
        //   139: ldc             16777216
        //   141: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.set:(II)Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   144: pop            
        //   145: nop            
        //   146: aload           7
        //   148: aload_2        
        //   149: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.okHttpSettings:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   152: aload_0         /* this */
        //   153: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.DEFAULT_SETTINGS:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   156: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.peerSettings:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   159: aload_0         /* this */
        //   160: aload_0         /* this */
        //   161: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.peerSettings:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //   164: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.getInitialWindowSize:()I
        //   167: i2l            
        //   168: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writeBytesMaximum:J
        //   171: aload_0         /* this */
        //   172: aload_1         /* builder */
        //   173: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getSocket$okhttp:()Ljava/net/Socket;
        //   176: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.socket:Ljava/net/Socket;
        //   179: aload_0         /* this */
        //   180: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
        //   183: dup            
        //   184: aload_1         /* builder */
        //   185: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getSink$okhttp:()Lru/elementcraft/commons/__libraries__/okio/BufferedSink;
        //   188: aload_0         /* this */
        //   189: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.client:Z
        //   192: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer.<init>:(Lru/elementcraft/commons/__libraries__/okio/BufferedSink;Z)V
        //   195: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
        //   198: aload_0         /* this */
        //   199: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;
        //   202: dup            
        //   203: aload_0         /* this */
        //   204: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader;
        //   207: dup            
        //   208: aload_1         /* builder */
        //   209: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getSource$okhttp:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //   212: aload_0         /* this */
        //   213: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.client:Z
        //   216: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader.<init>:(Lru/elementcraft/commons/__libraries__/okio/BufferedSource;Z)V
        //   219: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader;)V
        //   222: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.readerRunnable:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;
        //   225: aload_0         /* this */
        //   226: new             Ljava/util/LinkedHashSet;
        //   229: dup            
        //   230: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   233: checkcast       Ljava/util/Set;
        //   236: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.currentPushRequests:Ljava/util/Set;
        //   239: nop            
        //   240: aload_1         /* builder */
        //   241: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getPingIntervalMillis$okhttp:()I
        //   244: ifeq            314
        //   247: getstatic       java/util/concurrent/TimeUnit.MILLISECONDS:Ljava/util/concurrent/TimeUnit;
        //   250: aload_1         /* builder */
        //   251: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder.getPingIntervalMillis$okhttp:()I
        //   254: i2l            
        //   255: invokevirtual   java/util/concurrent/TimeUnit.toNanos:(J)J
        //   258: lstore_2        /* pingIntervalNanos */
        //   259: aload_0         /* this */
        //   260: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   263: astore          4
        //   265: new             Ljava/lang/StringBuilder;
        //   268: dup            
        //   269: invokespecial   java/lang/StringBuilder.<init>:()V
        //   272: aload_0         /* this */
        //   273: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //   276: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   279: ldc_w           " ping"
        //   282: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   285: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   288: astore          name$iv
        //   290: iconst_0       
        //   291: istore          $i$f$schedule
        //   293: aload           this_$iv
        //   295: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$special$$inlined$schedule$1;
        //   298: dup            
        //   299: aload           name$iv
        //   301: aload_0         /* this */
        //   302: lload_2         /* pingIntervalNanos */
        //   303: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$special$$inlined$schedule$1.<init>:(Ljava/lang/String;Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;J)V
        //   306: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   309: lload_2         /* pingIntervalNanos */
        //   310: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   313: nop            
        //   314: nop            
        //   315: return         
        //    StackMapTable: 00 04 FF 00 3C 00 02 07 00 02 07 00 BB 00 01 07 00 02 FF 00 00 00 02 07 00 02 07 00 BB 00 02 07 00 02 01 FF 00 53 00 08 07 00 02 07 00 BB 07 01 11 07 01 11 01 00 00 07 00 02 00 00 FF 00 A8 00 08 07 00 02 07 00 BB 00 00 00 00 00 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean getClient$okhttp() {
        return this.client;
    }
    
    @NotNull
    public final Listener getListener$okhttp() {
        return this.listener;
    }
    
    @NotNull
    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }
    
    @NotNull
    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }
    
    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }
    
    public final void setLastGoodStreamId$okhttp(final int <set-?>) {
        this.lastGoodStreamId = <set-?>;
    }
    
    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }
    
    public final void setNextStreamId$okhttp(final int <set-?>) {
        this.nextStreamId = <set-?>;
    }
    
    @NotNull
    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }
    
    @NotNull
    public final Settings getPeerSettings() {
        return this.peerSettings;
    }
    
    public final void setPeerSettings(@NotNull final Settings <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.peerSettings = <set-?>;
    }
    
    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }
    
    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }
    
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }
    
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }
    
    @NotNull
    public final Socket getSocket$okhttp() {
        return this.socket;
    }
    
    @NotNull
    public final Http2Writer getWriter() {
        return this.writer;
    }
    
    @NotNull
    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }
    
    public final synchronized int openStreamCount() {
        return this.streams.size();
    }
    
    @Nullable
    public final synchronized Http2Stream getStream(final int id) {
        return this.streams.get(id);
    }
    
    @Nullable
    public final synchronized Http2Stream removeStream$okhttp(final int streamId) {
        final Http2Stream stream = this.streams.remove(streamId);
        final Object $this$notifyAll$iv = this;
        final int $i$f$notifyAll = 0;
        Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
        $this$notifyAll$iv.notifyAll();
        return stream;
    }
    
    public final synchronized void updateConnectionFlowControl$okhttp(final long read) {
        this.readBytesTotal += read;
        final long readBytesToAcknowledge = this.readBytesTotal - this.readBytesAcknowledged;
        if (readBytesToAcknowledge >= this.okHttpSettings.getInitialWindowSize() / 2) {
            this.writeWindowUpdateLater$okhttp(0, readBytesToAcknowledge);
            this.readBytesAcknowledged += readBytesToAcknowledge;
        }
    }
    
    @NotNull
    public final Http2Stream pushStream(final int associatedStreamId, @NotNull final List<Header> requestHeaders, final boolean out) throws IOException {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        if (this.client) {
            final int n = 0;
            throw new IllegalStateException("Client cannot push requests.".toString());
        }
        return this.newStream(associatedStreamId, requestHeaders, out);
    }
    
    @NotNull
    public final Http2Stream newStream(@NotNull final List<Header> requestHeaders, final boolean out) throws IOException {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        return this.newStream(0, requestHeaders, out);
    }
    
    private final Http2Stream newStream(final int associatedStreamId, final List<Header> requestHeaders, final boolean out) throws IOException {
        final boolean outFinished = !out;
        final boolean inFinished = false;
        boolean flushHeaders = false;
        Object stream = null;
        int streamId = 0;
        synchronized (this.writer) {
            final int n = 0;
            synchronized (this) {
                final int n2 = 0;
                if (this.nextStreamId > 1073741823) {
                    this.shutdown(ErrorCode.REFUSED_STREAM);
                }
                if (this.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                streamId = this.nextStreamId;
                this.nextStreamId += 2;
                stream = new Http2Stream(streamId, this, outFinished, inFinished, null);
                flushHeaders = (!out || this.writeBytesTotal >= this.writeBytesMaximum || ((Http2Stream)stream).getWriteBytesTotal() >= ((Http2Stream)stream).getWriteBytesMaximum());
                if (((Http2Stream)stream).isOpen()) {
                    this.streams.put(streamId, (Http2Stream)stream);
                }
                final Unit instance = Unit.INSTANCE;
            }
            if (associatedStreamId == 0) {
                this.writer.headers(outFinished, streamId, requestHeaders);
            }
            else {
                if (this.client) {
                    final int n3 = 0;
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
                }
                this.writer.pushPromise(associatedStreamId, streamId, requestHeaders);
            }
            final Unit instance2 = Unit.INSTANCE;
        }
        if (flushHeaders) {
            this.writer.flush();
        }
        return (Http2Stream)stream;
    }
    
    public final void writeHeaders$okhttp(final int streamId, final boolean outFinished, @NotNull final List<Header> alternating) throws IOException {
        Intrinsics.checkNotNullParameter(alternating, "alternating");
        this.writer.headers(outFinished, streamId, alternating);
    }
    
    public final void writeData(final int streamId, final boolean outFinished, @Nullable final Buffer buffer, final long byteCount) throws IOException {
        if (byteCount == 0L) {
            this.writer.data(outFinished, streamId, buffer, 0);
            return;
        }
        long byteCount2 = 0L;
        byteCount2 = byteCount;
        while (byteCount2 > 0L) {
            int toWrite = 0;
            synchronized (this) {
                final int n = 0;
                try {
                    while (this.writeBytesTotal >= this.writeBytesMaximum) {
                        if (!this.streams.containsKey(streamId)) {
                            throw new IOException("stream closed");
                        }
                        final Object $this$wait$iv = this;
                        final int $i$f$wait = 0;
                        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                        this.wait();
                    }
                }
                catch (final InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
                toWrite = (int)Math.min(byteCount2, this.writeBytesMaximum - this.writeBytesTotal);
                toWrite = Math.min(toWrite, this.writer.maxDataLength());
                this.writeBytesTotal += toWrite;
                final Unit instance = Unit.INSTANCE;
            }
            byteCount2 -= toWrite;
            this.writer.data(outFinished && byteCount2 == 0L, streamId, buffer, toWrite);
        }
    }
    
    public final void writeSynResetLater$okhttp(final int streamId, @NotNull final ErrorCode errorCode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "errorCode"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    11: astore_3       
        //    12: new             Ljava/lang/StringBuilder;
        //    15: dup            
        //    16: invokespecial   java/lang/StringBuilder.<init>:()V
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: bipush          91
        //    28: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    31: iload_1         /* streamId */
        //    32: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    35: ldc_w           "] writeSynReset"
        //    38: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    41: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    44: astore          name$iv
        //    46: lconst_0       
        //    47: lstore          delayNanos$iv
        //    49: iconst_1       
        //    50: istore          cancelable$iv
        //    52: iconst_0       
        //    53: istore          $i$f$execute
        //    55: aload_3         /* $this$iv */
        //    56: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$writeSynResetLater$$inlined$execute$default$1;
        //    59: dup            
        //    60: aload           name$iv
        //    62: iload           cancelable$iv
        //    64: aload_0         /* this */
        //    65: iload_1         /* streamId */
        //    66: aload_2         /* errorCode */
        //    67: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$writeSynResetLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ILru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;)V
        //    70: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    73: lload           delayNanos$iv
        //    75: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //    78: nop            
        //    79: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void writeSynReset$okhttp(final int streamId, @NotNull final ErrorCode statusCode) throws IOException {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        this.writer.rstStream(streamId, statusCode);
    }
    
    public final void writeWindowUpdateLater$okhttp(final int streamId, final long unacknowledgedBytesRead) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //     4: astore          4
        //     6: new             Ljava/lang/StringBuilder;
        //     9: dup            
        //    10: invokespecial   java/lang/StringBuilder.<init>:()V
        //    13: aload_0         /* this */
        //    14: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    17: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    20: bipush          91
        //    22: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    25: iload_1         /* streamId */
        //    26: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    29: ldc_w           "] windowUpdate"
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    38: astore          name$iv
        //    40: lconst_0       
        //    41: lstore          delayNanos$iv
        //    43: iconst_1       
        //    44: istore          cancelable$iv
        //    46: iconst_0       
        //    47: istore          $i$f$execute
        //    49: aload           $this$iv
        //    51: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1;
        //    54: dup            
        //    55: aload           name$iv
        //    57: iload           cancelable$iv
        //    59: aload_0         /* this */
        //    60: iload_1         /* streamId */
        //    61: lload_2         /* unacknowledgedBytesRead */
        //    62: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;IJ)V
        //    65: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    68: lload           delayNanos$iv
        //    70: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //    73: nop            
        //    74: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void writePing(final boolean reply, final int payload1, final int payload2) {
        try {
            this.writer.ping(reply, payload1, payload2);
        }
        catch (final IOException e) {
            this.failConnection(e);
        }
    }
    
    public final void writePingAndAwaitPong() throws InterruptedException {
        this.writePing();
        this.awaitPong();
    }
    
    public final void writePing() throws InterruptedException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1       
        //     2: aload_1        
        //     3: monitorenter   
        //     4: nop            
        //     5: iconst_0       
        //     6: istore_2       
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.awaitPingsSent:J
        //    11: lstore          4
        //    13: aload_0         /* this */
        //    14: lload           4
        //    16: lconst_1       
        //    17: ladd           
        //    18: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.awaitPingsSent:J
        //    21: lload           4
        //    23: lstore_2       
        //    24: aload_1        
        //    25: monitorexit    
        //    26: lload_2        
        //    27: goto            35
        //    30: astore_2       
        //    31: aload_1        
        //    32: monitorexit    
        //    33: aload_2        
        //    34: athrow         
        //    35: pop2           
        //    36: aload_0         /* this */
        //    37: iconst_0       
        //    38: iconst_3       
        //    39: ldc_w           1330343787
        //    42: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writePing:(ZII)V
        //    45: return         
        //    Exceptions:
        //  throws java.lang.InterruptedException
        //    StackMapTable: 00 02 FF 00 1E 00 02 07 00 02 07 00 02 00 01 07 01 DE FF 00 04 00 04 07 00 02 07 00 02 04 04 00 01 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  4      24     30     35     Any
        //  30     31     30     35     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:552)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    
    public final synchronized void awaitPong() throws InterruptedException {
        while (this.awaitPongsReceived < this.awaitPingsSent) {
            final Object $this$wait$iv = this;
            final int $i$f$wait = 0;
            Intrinsics.checkNotNull($this$wait$iv, "null cannot be cast to non-null type java.lang.Object");
            $this$wait$iv.wait();
        }
    }
    
    public final void flush() throws IOException {
        this.writer.flush();
    }
    
    public final void shutdown(@NotNull final ErrorCode statusCode) throws IOException {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.writer) {
            final int n = 0;
            final Ref.IntRef lastGoodStreamId = new Ref.IntRef();
            synchronized (this) {
                final int n2 = 0;
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                lastGoodStreamId.element = this.lastGoodStreamId;
                final Unit instance = Unit.INSTANCE;
            }
            this.writer.goAway(lastGoodStreamId.element, statusCode, Util.EMPTY_BYTE_ARRAY);
            final Unit instance2 = Unit.INSTANCE;
        }
    }
    
    @Override
    public void close() {
        this.close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }
    
    public final void close$okhttp(@NotNull final ErrorCode connectionCode, @NotNull final ErrorCode streamCode, @Nullable final IOException cause) {
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        final int $i$f$ignoreIoExceptions = 0;
        try {
            final int n = 0;
            this.shutdown(connectionCode);
        }
        catch (final IOException ex) {}
        Object streamsToClose = null;
        synchronized (this) {
            final int n2 = 0;
            if (!this.streams.isEmpty()) {
                final Collection $this$toTypedArray$iv = this.streams.values();
                final int $i$f$toTypedArray = 0;
                final Collection thisCollection$iv = $this$toTypedArray$iv;
                streamsToClose = thisCollection$iv.toArray(new Http2Stream[0]);
                this.streams.clear();
            }
            final Unit instance = Unit.INSTANCE;
        }
        final Http2Stream[] array = (Http2Stream[])streamsToClose;
        if (array != null) {
            final Object[] $this$forEach$iv = array;
            final int $i$f$forEach = 0;
            for (int i = 0; i < $this$forEach$iv.length; ++i) {
                final Http2Stream stream;
                final Object element$iv = stream = (Http2Stream)$this$forEach$iv[i];
                final int n3 = 0;
                final int $i$f$ignoreIoExceptions2 = 0;
                try {
                    final int n4 = 0;
                    stream.close(streamCode, cause);
                }
                catch (final IOException ex2) {}
            }
        }
        int $i$f$ignoreIoExceptions3 = 0;
        try {
            final int n5 = 0;
            this.writer.close();
        }
        catch (final IOException ex3) {}
        $i$f$ignoreIoExceptions3 = 0;
        try {
            final int n6 = 0;
            this.socket.close();
        }
        catch (final IOException ex4) {}
        this.writerQueue.shutdown();
        this.pushQueue.shutdown();
        this.settingsListenerQueue.shutdown();
    }
    
    private final void failConnection(final IOException e) {
        this.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, e);
    }
    
    @JvmOverloads
    public final void start(final boolean sendConnectionPreface, @NotNull final TaskRunner taskRunner) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "taskRunner"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iload_1         /* sendConnectionPreface */
        //     8: ifeq            58
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
        //    15: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer.connectionPreface:()V
        //    18: aload_0         /* this */
        //    19: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
        //    22: aload_0         /* this */
        //    23: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.okHttpSettings:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer.settings:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
        //    29: aload_0         /* this */
        //    30: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.okHttpSettings:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
        //    33: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.getInitialWindowSize:()I
        //    36: istore_3        /* windowSize */
        //    37: iload_3         /* windowSize */
        //    38: ldc_w           65535
        //    41: if_icmpeq       58
        //    44: aload_0         /* this */
        //    45: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writer:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
        //    48: iconst_0       
        //    49: iload_3         /* windowSize */
        //    50: ldc_w           65535
        //    53: isub           
        //    54: i2l            
        //    55: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer.windowUpdate:(IJ)V
        //    58: aload_2         /* taskRunner */
        //    59: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    62: astore_3       
        //    63: aload_0         /* this */
        //    64: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    67: astore          4
        //    69: aload_0         /* this */
        //    70: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.readerRunnable:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;
        //    73: checkcast       Lkotlin/jvm/functions/Function0;
        //    76: astore          block$iv
        //    78: lconst_0       
        //    79: lstore          delayNanos$iv
        //    81: iconst_1       
        //    82: istore          cancelable$iv
        //    84: iconst_0       
        //    85: istore          $i$f$execute
        //    87: aload_3         /* $this$iv */
        //    88: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue$execute$1;
        //    91: dup            
        //    92: aload           name$iv
        //    94: iload           cancelable$iv
        //    96: aload           block$iv
        //    98: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue$execute$1.<init>:(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V
        //   101: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   104: lload           delayNanos$iv
        //   106: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   109: nop            
        //   110: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 01 3A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static /* synthetic */ void start$default(final Http2Connection http2Connection, boolean sendConnectionPreface, TaskRunner instance, final int n, final Object o) throws IOException {
        if ((n & 0x1) != 0x0) {
            sendConnectionPreface = true;
        }
        if ((n & 0x2) != 0x0) {
            instance = TaskRunner.INSTANCE;
        }
        http2Connection.start(sendConnectionPreface, instance);
    }
    
    public final void setSettings(@NotNull final Settings settings) throws IOException {
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.writer) {
            final int n = 0;
            synchronized (this) {
                final int n2 = 0;
                if (this.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                this.okHttpSettings.merge(settings);
                final Unit instance = Unit.INSTANCE;
            }
            this.writer.settings(settings);
            final Unit instance2 = Unit.INSTANCE;
        }
    }
    
    public final synchronized boolean isHealthy(final long nowNs) {
        return !this.isShutdown && (this.degradedPongsReceived >= this.degradedPingsSent || nowNs < this.degradedPongDeadlineNs);
    }
    
    public final void sendDegradedPingLater$okhttp() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1       
        //     2: aload_1        
        //     3: monitorenter   
        //     4: nop            
        //     5: iconst_0       
        //     6: istore_2        /* $i$a$-synchronized-Http2Connection$sendDegradedPingLater$1 */
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.degradedPongsReceived:J
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.degradedPingsSent:J
        //    15: lcmp           
        //    16: ifge            22
        //    19: aload_1        
        //    20: monitorexit    
        //    21: return         
        //    22: aload_0         /* this */
        //    23: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.degradedPingsSent:J
        //    26: lstore_3       
        //    27: aload_0         /* this */
        //    28: lload_3        
        //    29: lconst_1       
        //    30: ladd           
        //    31: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.degradedPingsSent:J
        //    34: aload_0         /* this */
        //    35: invokestatic    java/lang/System.nanoTime:()J
        //    38: ldc             1000000000
        //    40: i2l            
        //    41: ladd           
        //    42: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.degradedPongDeadlineNs:J
        //    45: nop            
        //    46: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    49: astore_2       
        //    50: aload_1        
        //    51: monitorexit    
        //    52: goto            60
        //    55: astore_2       
        //    56: aload_1        
        //    57: monitorexit    
        //    58: aload_2        
        //    59: athrow         
        //    60: aload_0         /* this */
        //    61: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writerQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    64: astore_1       
        //    65: new             Ljava/lang/StringBuilder;
        //    68: dup            
        //    69: invokespecial   java/lang/StringBuilder.<init>:()V
        //    72: aload_0         /* this */
        //    73: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    76: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    79: ldc_w           " ping"
        //    82: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    85: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    88: astore_2        /* name$iv */
        //    89: lconst_0       
        //    90: lstore_3        /* delayNanos$iv */
        //    91: iconst_1       
        //    92: istore          cancelable$iv
        //    94: iconst_0       
        //    95: istore          $i$f$execute
        //    97: aload_1         /* $this$iv */
        //    98: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$sendDegradedPingLater$$inlined$execute$default$1;
        //   101: dup            
        //   102: aload_2         /* name$iv */
        //   103: iload           cancelable$iv
        //   105: aload_0         /* this */
        //   106: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$sendDegradedPingLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)V
        //   109: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   112: lload_3         /* delayNanos$iv */
        //   113: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   116: nop            
        //   117: return         
        //    StackMapTable: 00 03 FD 00 16 07 00 02 01 FF 00 20 00 02 07 00 02 07 00 02 00 01 07 01 DE FD 00 04 07 01 D8 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  4      19     55     60     Any
        //  22     50     55     60     Any
        //  55     56     55     60     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean pushedStream$okhttp(final int streamId) {
        return streamId != 0 && (streamId & 0x1) == 0x0;
    }
    
    public final void pushRequestLater$okhttp(final int streamId, @NotNull final List<Header> requestHeaders) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "requestHeaders"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore_3       
        //     9: aload_3        
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$a$-synchronized-Http2Connection$pushRequestLater$1
        //    15: aload_0         /* this */
        //    16: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.currentPushRequests:Ljava/util/Set;
        //    19: iload_1         /* streamId */
        //    20: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    23: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    28: ifeq            43
        //    31: aload_0         /* this */
        //    32: iload_1         /* streamId */
        //    33: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode.PROTOCOL_ERROR:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;
        //    36: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.writeSynResetLater$okhttp:(ILru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;)V
        //    39: nop            
        //    40: aload_3        
        //    41: monitorexit    
        //    42: return         
        //    43: aload_0         /* this */
        //    44: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.currentPushRequests:Ljava/util/Set;
        //    47: iload_1         /* streamId */
        //    48: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    51: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //    56: istore          null
        //    58: aload_3        
        //    59: monitorexit    
        //    60: goto            70
        //    63: astore          4
        //    65: aload_3        
        //    66: monitorexit    
        //    67: aload           4
        //    69: athrow         
        //    70: aload_0         /* this */
        //    71: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    74: astore_3       
        //    75: new             Ljava/lang/StringBuilder;
        //    78: dup            
        //    79: invokespecial   java/lang/StringBuilder.<init>:()V
        //    82: aload_0         /* this */
        //    83: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: bipush          91
        //    91: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    94: iload_1         /* streamId */
        //    95: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    98: ldc_w           "] onRequest"
        //   101: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   104: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   107: astore          name$iv
        //   109: lconst_0       
        //   110: lstore          delayNanos$iv
        //   112: iconst_1       
        //   113: istore          cancelable$iv
        //   115: iconst_0       
        //   116: istore          $i$f$execute
        //   118: aload_3         /* $this$iv */
        //   119: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushRequestLater$$inlined$execute$default$1;
        //   122: dup            
        //   123: aload           name$iv
        //   125: iload           cancelable$iv
        //   127: aload_0         /* this */
        //   128: iload_1         /* streamId */
        //   129: aload_2         /* requestHeaders */
        //   130: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushRequestLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ILjava/util/List;)V
        //   133: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   136: lload           delayNanos$iv
        //   138: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   141: nop            
        //   142: return         
        //    Signature:
        //  (ILjava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;>;)V
        //    StackMapTable: 00 03 FD 00 2B 07 00 02 01 FF 00 13 00 04 07 00 02 01 07 01 C3 07 00 02 00 01 07 01 DE FC 00 06 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     40     63     70     Any
        //  43     58     63     70     Any
        //  63     65     63     70     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void pushHeadersLater$okhttp(final int streamId, @NotNull final List<Header> requestHeaders, final boolean inFinished) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "requestHeaders"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    11: astore          4
        //    13: new             Ljava/lang/StringBuilder;
        //    16: dup            
        //    17: invokespecial   java/lang/StringBuilder.<init>:()V
        //    20: aload_0         /* this */
        //    21: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    24: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    27: bipush          91
        //    29: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    32: iload_1         /* streamId */
        //    33: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    36: ldc_w           "] onHeaders"
        //    39: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    42: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    45: astore          name$iv
        //    47: lconst_0       
        //    48: lstore          delayNanos$iv
        //    50: iconst_1       
        //    51: istore          cancelable$iv
        //    53: iconst_0       
        //    54: istore          $i$f$execute
        //    56: aload           $this$iv
        //    58: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$default$1;
        //    61: dup            
        //    62: aload           name$iv
        //    64: iload           cancelable$iv
        //    66: aload_0         /* this */
        //    67: iload_1         /* streamId */
        //    68: aload_2         /* requestHeaders */
        //    69: iload_3         /* inFinished */
        //    70: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ILjava/util/List;Z)V
        //    73: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    76: lload           delayNanos$iv
        //    78: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //    81: nop            
        //    82: return         
        //    Signature:
        //  (ILjava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;>;Z)V
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void pushDataLater$okhttp(final int streamId, @NotNull final BufferedSource source, final int byteCount, final boolean inFinished) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "source"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    10: dup            
        //    11: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //    14: astore          buffer
        //    16: aload_2         /* source */
        //    17: iload_3         /* byteCount */
        //    18: i2l            
        //    19: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.require:(J)V
        //    24: aload_2         /* source */
        //    25: aload           buffer
        //    27: iload_3         /* byteCount */
        //    28: i2l            
        //    29: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.read:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)J
        //    34: pop2           
        //    35: aload_0         /* this */
        //    36: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    39: astore          6
        //    41: new             Ljava/lang/StringBuilder;
        //    44: dup            
        //    45: invokespecial   java/lang/StringBuilder.<init>:()V
        //    48: aload_0         /* this */
        //    49: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    52: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    55: bipush          91
        //    57: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    60: iload_1         /* streamId */
        //    61: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    64: ldc_w           "] onData"
        //    67: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    70: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    73: astore          name$iv
        //    75: lconst_0       
        //    76: lstore          delayNanos$iv
        //    78: iconst_1       
        //    79: istore          cancelable$iv
        //    81: iconst_0       
        //    82: istore          $i$f$execute
        //    84: aload           $this$iv
        //    86: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$default$1;
        //    89: dup            
        //    90: aload           name$iv
        //    92: iload           cancelable$iv
        //    94: aload_0         /* this */
        //    95: iload_1         /* streamId */
        //    96: aload           buffer
        //    98: iload_3         /* byteCount */
        //    99: iload           inFinished
        //   101: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ILru/elementcraft/commons/__libraries__/okio/Buffer;IZ)V
        //   104: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //   107: lload           delayNanos$iv
        //   109: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //   112: nop            
        //   113: return         
        //    Exceptions:
        //  throws java.io.IOException
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void pushResetLater$okhttp(final int streamId, @NotNull final ErrorCode errorCode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "errorCode"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //    11: astore_3       
        //    12: new             Ljava/lang/StringBuilder;
        //    15: dup            
        //    16: invokespecial   java/lang/StringBuilder.<init>:()V
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.connectionName:Ljava/lang/String;
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: bipush          91
        //    28: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    31: iload_1         /* streamId */
        //    32: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    35: ldc_w           "] onReset"
        //    38: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    41: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    44: astore          name$iv
        //    46: lconst_0       
        //    47: lstore          delayNanos$iv
        //    49: iconst_1       
        //    50: istore          cancelable$iv
        //    52: iconst_0       
        //    53: istore          $i$f$execute
        //    55: aload_3         /* $this$iv */
        //    56: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushResetLater$$inlined$execute$default$1;
        //    59: dup            
        //    60: aload           name$iv
        //    62: iload           cancelable$iv
        //    64: aload_0         /* this */
        //    65: iload_1         /* streamId */
        //    66: aload_2         /* errorCode */
        //    67: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$pushResetLater$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ILru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;)V
        //    70: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
        //    73: lload           delayNanos$iv
        //    75: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
        //    78: nop            
        //    79: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmOverloads
    public final void start(final boolean sendConnectionPreface) throws IOException {
        start$default(this, sendConnectionPreface, null, 2, null);
    }
    
    @JvmOverloads
    public final void start() throws IOException {
        start$default(this, false, null, 3, null);
    }
    
    public static final /* synthetic */ void access$setShutdown$p(final Http2Connection $this, final boolean <set-?>) {
        $this.isShutdown = <set-?>;
    }
    
    public static final /* synthetic */ void access$setWriteBytesMaximum$p(final Http2Connection $this, final long <set-?>) {
        $this.writeBytesMaximum = <set-?>;
    }
    
    public static final /* synthetic */ Settings access$getDEFAULT_SETTINGS$cp() {
        return Http2Connection.DEFAULT_SETTINGS;
    }
    
    static {
        Companion = new Companion(null);
        final Settings $this$DEFAULT_SETTINGS_u24lambda_u2435;
        final Settings default_SETTINGS = $this$DEFAULT_SETTINGS_u24lambda_u2435 = new Settings();
        final int n = 0;
        $this$DEFAULT_SETTINGS_u24lambda_u2435.set(7, 65535);
        $this$DEFAULT_SETTINGS_u24lambda_u2435.set(5, 16384);
        DEFAULT_SETTINGS = default_SETTINGS;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u00107\u001a\u000208J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ.\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\b\b\u0002\u00109\u001a\u00020\f2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010#\u001a\u00020$H\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006:" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Builder;", "", "client", "", "taskRunner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;", "(ZLokhttp3/internal/concurrent/TaskRunner;)V", "getClient$okhttp", "()Z", "setClient$okhttp", "(Z)V", "connectionName", "", "getConnectionName$okhttp", "()Ljava/lang/String;", "setConnectionName$okhttp", "(Ljava/lang/String;)V", "listener", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "setListener$okhttp", "(Lokhttp3/internal/http2/Http2Connection$Listener;)V", "pingIntervalMillis", "", "getPingIntervalMillis$okhttp", "()I", "setPingIntervalMillis$okhttp", "(I)V", "pushObserver", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/PushObserver;", "getPushObserver$okhttp", "()Lokhttp3/internal/http2/PushObserver;", "setPushObserver$okhttp", "(Lokhttp3/internal/http2/PushObserver;)V", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "getSink$okhttp", "()Lokio/BufferedSink;", "setSink$okhttp", "(Lokio/BufferedSink;)V", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "setSocket$okhttp", "(Ljava/net/Socket;)V", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "getSource$okhttp", "()Lokio/BufferedSource;", "setSource$okhttp", "(Lokio/BufferedSource;)V", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "build", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "peerName", "okhttp" })
    public static final class Builder
    {
        private boolean client;
        @NotNull
        private final TaskRunner taskRunner;
        public Socket socket;
        public String connectionName;
        public BufferedSource source;
        public BufferedSink sink;
        @NotNull
        private Listener listener;
        @NotNull
        private PushObserver pushObserver;
        private int pingIntervalMillis;
        
        public Builder(final boolean client, @NotNull final TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.client = client;
            this.taskRunner = taskRunner;
            this.listener = Listener.REFUSE_INCOMING_STREAMS;
            this.pushObserver = PushObserver.CANCEL;
        }
        
        public final boolean getClient$okhttp() {
            return this.client;
        }
        
        public final void setClient$okhttp(final boolean <set-?>) {
            this.client = <set-?>;
        }
        
        @NotNull
        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }
        
        @NotNull
        public final Socket getSocket$okhttp() {
            final Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            return null;
        }
        
        public final void setSocket$okhttp(@NotNull final Socket <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.socket = <set-?>;
        }
        
        @NotNull
        public final String getConnectionName$okhttp() {
            final String connectionName = this.connectionName;
            if (connectionName != null) {
                return connectionName;
            }
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            return null;
        }
        
        public final void setConnectionName$okhttp(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.connectionName = <set-?>;
        }
        
        @NotNull
        public final BufferedSource getSource$okhttp() {
            final BufferedSource source = this.source;
            if (source != null) {
                return source;
            }
            Intrinsics.throwUninitializedPropertyAccessException("source");
            return null;
        }
        
        public final void setSource$okhttp(@NotNull final BufferedSource <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.source = <set-?>;
        }
        
        @NotNull
        public final BufferedSink getSink$okhttp() {
            final BufferedSink sink = this.sink;
            if (sink != null) {
                return sink;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            return null;
        }
        
        public final void setSink$okhttp(@NotNull final BufferedSink <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.sink = <set-?>;
        }
        
        @NotNull
        public final Listener getListener$okhttp() {
            return this.listener;
        }
        
        public final void setListener$okhttp(@NotNull final Listener <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.listener = <set-?>;
        }
        
        @NotNull
        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }
        
        public final void setPushObserver$okhttp(@NotNull final PushObserver <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.pushObserver = <set-?>;
        }
        
        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }
        
        public final void setPingIntervalMillis$okhttp(final int <set-?>) {
            this.pingIntervalMillis = <set-?>;
        }
        
        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull final Socket socket, @NotNull final String peerName, @NotNull final BufferedSource source, @NotNull final BufferedSink sink) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            final Builder $this$socket_u24lambda_u240 = this;
            final int n = 0;
            $this$socket_u24lambda_u240.setSocket$okhttp(socket);
            $this$socket_u24lambda_u240.setConnectionName$okhttp($this$socket_u24lambda_u240.client ? (Util.okHttpName + ' ' + peerName) : ("MockWebServer " + peerName));
            $this$socket_u24lambda_u240.setSource$okhttp(source);
            $this$socket_u24lambda_u240.setSink$okhttp(sink);
            return this;
        }
        
        public static /* synthetic */ Builder socket$default(final Builder builder, final Socket socket, String peerName, BufferedSource buffer, BufferedSink buffer2, final int n, final Object o) throws IOException {
            if ((n & 0x2) != 0x0) {
                peerName = Util.peerName(socket);
            }
            if ((n & 0x4) != 0x0) {
                buffer = Okio.buffer(Okio.source(socket));
            }
            if ((n & 0x8) != 0x0) {
                buffer2 = Okio.buffer(Okio.sink(socket));
            }
            return builder.socket(socket, peerName, buffer, buffer2);
        }
        
        @NotNull
        public final Builder listener(@NotNull final Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            final Builder $this$listener_u24lambda_u241 = this;
            final int n = 0;
            $this$listener_u24lambda_u241.listener = listener;
            return this;
        }
        
        @NotNull
        public final Builder pushObserver(@NotNull final PushObserver pushObserver) {
            Intrinsics.checkNotNullParameter(pushObserver, "pushObserver");
            final Builder $this$pushObserver_u24lambda_u242 = this;
            final int n = 0;
            $this$pushObserver_u24lambda_u242.pushObserver = pushObserver;
            return this;
        }
        
        @NotNull
        public final Builder pingIntervalMillis(final int pingIntervalMillis) {
            final Builder $this$pingIntervalMillis_u24lambda_u243 = this;
            final int n = 0;
            $this$pingIntervalMillis_u24lambda_u243.pingIntervalMillis = pingIntervalMillis;
            return this;
        }
        
        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }
        
        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull final Socket socket, @NotNull final String peerName, @NotNull final BufferedSource source) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            return socket$default(this, socket, peerName, source, null, 8, null);
        }
        
        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull final Socket socket, @NotNull final String peerName) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            return socket$default(this, socket, peerName, null, null, 12, null);
        }
        
        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull final Socket socket) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            return socket$default(this, socket, null, null, null, 14, null);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016J8\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0016J.\u0010$\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\t\u0010)\u001a\u00020\u0003H\u0096\u0002J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\fH\u0016J(\u0010.\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0017H\u0016J&\u00102\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u00105\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u00106\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u00068" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader$Handler;", "Lkotlin/Function0;", "", "reader", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Reader;", "(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Http2Reader;)V", "getReader$okhttp", "()Lokhttp3/internal/http2/Http2Reader;", "ackSettings", "alternateService", "streamId", "", "origin", "", "protocol", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "host", "port", "maxAge", "", "applyAndAckSettings", "clearPrevious", "", "settings", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "data", "inFinished", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "invoke", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "windowUpdate", "windowSizeIncrement", "okhttp" })
    @SourceDebugExtension({ "SMAP\nHttp2Connection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n+ 2 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,1006:1\n90#2,13:1007\n90#2,13:1020\n90#2,13:1035\n90#2,13:1049\n37#3,2:1033\n37#3,2:1062\n563#4:1048\n563#4:1064\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n687#1:1007,13\n715#1:1020,13\n758#1:1035,13\n806#1:1049,13\n753#1:1033,2\n824#1:1062,2\n797#1:1048\n841#1:1064\n*E\n" })
    public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit>
    {
        @NotNull
        private final Http2Reader reader;
        
        public ReaderRunnable(final Http2Reader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.reader = reader;
        }
        
        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }
        
        public void invoke() {
            ErrorCode connectionErrorCode = ErrorCode.INTERNAL_ERROR;
            ErrorCode streamErrorCode = ErrorCode.INTERNAL_ERROR;
            IOException errorException = null;
            try {
                this.reader.readConnectionPreface(this);
                while (this.reader.nextFrame(false, this)) {}
                connectionErrorCode = ErrorCode.NO_ERROR;
                streamErrorCode = ErrorCode.CANCEL;
            }
            catch (final IOException e) {
                errorException = e;
                connectionErrorCode = ErrorCode.PROTOCOL_ERROR;
                streamErrorCode = ErrorCode.PROTOCOL_ERROR;
            }
            finally {
                Http2Connection.this.close$okhttp(connectionErrorCode, streamErrorCode, errorException);
                Util.closeQuietly(this.reader);
            }
        }
        
        @Override
        public void data(final boolean inFinished, final int streamId, @NotNull final BufferedSource source, final int length) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (Http2Connection.this.pushedStream$okhttp(streamId)) {
                Http2Connection.this.pushDataLater$okhttp(streamId, source, length, inFinished);
                return;
            }
            final Http2Stream dataStream = Http2Connection.this.getStream(streamId);
            if (dataStream == null) {
                Http2Connection.this.writeSynResetLater$okhttp(streamId, ErrorCode.PROTOCOL_ERROR);
                Http2Connection.this.updateConnectionFlowControl$okhttp(length);
                source.skip(length);
                return;
            }
            dataStream.receiveData(source, length);
            if (inFinished) {
                dataStream.receiveHeaders(Util.EMPTY_HEADERS, true);
            }
        }
        
        @Override
        public void headers(final boolean inFinished, final int streamId, final int associatedStreamId, @NotNull final List<Header> headerBlock) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     2: ldc             "headerBlock"
            //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this */
            //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    11: iload_2         /* streamId */
            //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushedStream$okhttp:(I)Z
            //    15: ifeq            30
            //    18: aload_0         /* this */
            //    19: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    22: iload_2         /* streamId */
            //    23: aload           headerBlock
            //    25: iload_1         /* inFinished */
            //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.pushHeadersLater$okhttp:(ILjava/util/List;Z)V
            //    29: return         
            //    30: aconst_null    
            //    31: astore          stream
            //    33: aload_0         /* this */
            //    34: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    37: astore          6
            //    39: aload_0         /* this */
            //    40: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    43: astore          7
            //    45: aload           6
            //    47: astore          8
            //    49: aload           8
            //    51: monitorenter   
            //    52: nop            
            //    53: iconst_0       
            //    54: istore          $i$a$-synchronized-Http2Connection$ReaderRunnable$headers$1
            //    56: aload           7
            //    58: iload_2         /* streamId */
            //    59: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getStream:(I)Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;
            //    62: astore          stream
            //    64: aload           stream
            //    66: ifnonnull       246
            //    69: aload           7
            //    71: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$isShutdown$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)Z
            //    74: ifeq            81
            //    77: aload           8
            //    79: monitorexit    
            //    80: return         
            //    81: iload_2         /* streamId */
            //    82: aload           7
            //    84: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getLastGoodStreamId$okhttp:()I
            //    87: if_icmpgt       94
            //    90: aload           8
            //    92: monitorexit    
            //    93: return         
            //    94: iload_2         /* streamId */
            //    95: iconst_2       
            //    96: irem           
            //    97: aload           7
            //    99: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getNextStreamId$okhttp:()I
            //   102: iconst_2       
            //   103: irem           
            //   104: if_icmpne       111
            //   107: aload           8
            //   109: monitorexit    
            //   110: return         
            //   111: aload           headerBlock
            //   113: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.toHeaders:(Ljava/util/List;)Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
            //   116: astore          headers
            //   118: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;
            //   121: dup            
            //   122: iload_2         /* streamId */
            //   123: aload           7
            //   125: iconst_0       
            //   126: iload_1         /* inFinished */
            //   127: aload           headers
            //   129: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream.<init>:(ILru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;ZZLru/elementcraft/commons/__libraries__/okhttp3/Headers;)V
            //   132: astore          newStream
            //   134: aload           7
            //   136: iload_2         /* streamId */
            //   137: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.setLastGoodStreamId$okhttp:(I)V
            //   140: iload_2         /* streamId */
            //   141: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //   144: astore          12
            //   146: aload           7
            //   148: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getStreams$okhttp:()Ljava/util/Map;
            //   151: aload           12
            //   153: aload           newStream
            //   155: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   160: pop            
            //   161: aload           7
            //   163: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getTaskRunner$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;
            //   166: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner.newQueue:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
            //   169: astore          13
            //   171: new             Ljava/lang/StringBuilder;
            //   174: dup            
            //   175: invokespecial   java/lang/StringBuilder.<init>:()V
            //   178: aload           7
            //   180: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getConnectionName$okhttp:()Ljava/lang/String;
            //   183: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   186: bipush          91
            //   188: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
            //   191: iload_2         /* streamId */
            //   192: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
            //   195: ldc_w           "] onStream"
            //   198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   201: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   204: astore          name$iv
            //   206: lconst_0       
            //   207: lstore          delayNanos$iv
            //   209: iconst_1       
            //   210: istore          cancelable$iv
            //   212: iconst_0       
            //   213: istore          $i$f$execute
            //   215: aload           $this$iv
            //   217: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$headers$lambda$2$$inlined$execute$default$1;
            //   220: dup            
            //   221: aload           name$iv
            //   223: iload           cancelable$iv
            //   225: aload           7
            //   227: aload           newStream
            //   229: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$headers$lambda$2$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;)V
            //   232: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
            //   235: lload           delayNanos$iv
            //   237: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
            //   240: nop            
            //   241: nop            
            //   242: aload           8
            //   244: monitorexit    
            //   245: return         
            //   246: nop            
            //   247: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   250: astore          9
            //   252: aload           8
            //   254: monitorexit    
            //   255: goto            266
            //   258: astore          9
            //   260: aload           8
            //   262: monitorexit    
            //   263: aload           9
            //   265: athrow         
            //   266: aload           stream
            //   268: aload           headerBlock
            //   270: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.toHeaders:(Ljava/util/List;)Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
            //   273: iload_1         /* inFinished */
            //   274: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream.receiveHeaders:(Lru/elementcraft/commons/__libraries__/okhttp3/Headers;Z)V
            //   277: return         
            //    Signature:
            //  (ZIILjava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;>;)V
            //    StackMapTable: 00 07 1E FF 00 32 00 0A 07 00 02 01 01 01 07 00 DD 07 00 C0 07 00 58 07 00 58 07 00 58 01 00 00 0C 10 FB 00 86 FF 00 0B 00 09 07 00 02 01 01 01 07 00 DD 07 00 C0 07 00 58 07 00 58 07 00 58 00 01 07 00 9E FC 00 07 07 01 2E
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  52     77     258    266    Any
            //  81     90     258    266    Any
            //  94     107    258    266    Any
            //  111    242    258    266    Any
            //  246    252    258    266    Any
            //  258    260    258    266    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public void rstStream(final int streamId, @NotNull final ErrorCode errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (Http2Connection.this.pushedStream$okhttp(streamId)) {
                Http2Connection.this.pushResetLater$okhttp(streamId, errorCode);
                return;
            }
            final Http2Stream removeStream$okhttp;
            final Http2Stream rstStream = removeStream$okhttp = Http2Connection.this.removeStream$okhttp(streamId);
            if (removeStream$okhttp != null) {
                removeStream$okhttp.receiveRstStream(errorCode);
            }
        }
        
        @Override
        public void settings(final boolean clearPrevious, @NotNull final Settings settings) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "settings"
            //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this */
            //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    11: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getWriterQueue$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
            //    14: astore_3       
            //    15: new             Ljava/lang/StringBuilder;
            //    18: dup            
            //    19: invokespecial   java/lang/StringBuilder.<init>:()V
            //    22: aload_0         /* this */
            //    23: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    26: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getConnectionName$okhttp:()Ljava/lang/String;
            //    29: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    32: ldc_w           " applyAndAckSettings"
            //    35: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    38: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    41: astore          name$iv
            //    43: lconst_0       
            //    44: lstore          delayNanos$iv
            //    46: iconst_1       
            //    47: istore          cancelable$iv
            //    49: iconst_0       
            //    50: istore          $i$f$execute
            //    52: aload_3         /* $this$iv */
            //    53: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1;
            //    56: dup            
            //    57: aload           name$iv
            //    59: iload           cancelable$iv
            //    61: aload_0         /* this */
            //    62: iload_1         /* clearPrevious */
            //    63: aload_2         /* settings */
            //    64: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
            //    67: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
            //    70: lload           delayNanos$iv
            //    72: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
            //    75: nop            
            //    76: return         
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public final void applyAndAckSettings(final boolean clearPrevious, @NotNull final Settings settings) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "settings"
            //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: lconst_0       
            //     8: lstore          delta
            //    10: aconst_null    
            //    11: astore_3        /* streamsToNotify */
            //    12: new             Lkotlin/jvm/internal/Ref$ObjectRef;
            //    15: dup            
            //    16: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
            //    19: astore          newPeerSettings
            //    21: aload_0         /* this */
            //    22: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    25: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getWriter:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
            //    28: astore          5
            //    30: aload_0         /* this */
            //    31: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    34: astore          6
            //    36: aload           5
            //    38: astore          7
            //    40: aload           7
            //    42: monitorenter   
            //    43: nop            
            //    44: iconst_0       
            //    45: istore          $i$a$-synchronized-Http2Connection$ReaderRunnable$applyAndAckSettings$1
            //    47: aload           6
            //    49: astore          9
            //    51: aload           9
            //    53: monitorenter   
            //    54: nop            
            //    55: iconst_0       
            //    56: istore          $i$a$-synchronized-Http2Connection$ReaderRunnable$applyAndAckSettings$1$1
            //    58: aload           6
            //    60: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getPeerSettings:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
            //    63: astore          previousPeerSettings
            //    65: aload           newPeerSettings
            //    67: iload_1         /* clearPrevious */
            //    68: ifeq            75
            //    71: aload_2         /* settings */
            //    72: goto            111
            //    75: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
            //    78: dup            
            //    79: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.<init>:()V
            //    82: astore          12
            //    84: aload           12
            //    86: astore          13
            //    88: astore          14
            //    90: iconst_0       
            //    91: istore          $i$a$-apply-Http2Connection$ReaderRunnable$applyAndAckSettings$1$1$1
            //    93: aload           $this$applyAndAckSettings_u24lambda_u247_u24lambda_u246_u24lambda_u244
            //    95: aload           previousPeerSettings
            //    97: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.merge:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
            //   100: aload           $this$applyAndAckSettings_u24lambda_u247_u24lambda_u246_u24lambda_u244
            //   102: aload_2         /* settings */
            //   103: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.merge:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
            //   106: nop            
            //   107: aload           14
            //   109: aload           12
            //   111: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
            //   114: aload           newPeerSettings
            //   116: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
            //   119: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
            //   122: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.getInitialWindowSize:()I
            //   125: i2l            
            //   126: lstore          peerInitialWindowSize
            //   128: lload           peerInitialWindowSize
            //   130: aload           previousPeerSettings
            //   132: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings.getInitialWindowSize:()I
            //   135: i2l            
            //   136: lsub           
            //   137: lstore          delta
            //   139: nop            
            //   140: lload           delta
            //   142: lconst_0       
            //   143: lcmp           
            //   144: ifeq            160
            //   147: aload           6
            //   149: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getStreams$okhttp:()Ljava/util/Map;
            //   152: invokeinterface java/util/Map.isEmpty:()Z
            //   157: ifeq            164
            //   160: aconst_null    
            //   161: goto            197
            //   164: aload           6
            //   166: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getStreams$okhttp:()Ljava/util/Map;
            //   169: invokeinterface java/util/Map.values:()Ljava/util/Collection;
            //   174: astore          $this$toTypedArray$iv
            //   176: iconst_0       
            //   177: istore          $i$f$toTypedArray
            //   179: aload           $this$toTypedArray$iv
            //   181: astore          thisCollection$iv
            //   183: aload           thisCollection$iv
            //   185: iconst_0       
            //   186: anewarray       Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;
            //   189: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //   194: checkcast       [Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;
            //   197: astore_3        /* streamsToNotify */
            //   198: aload           6
            //   200: aload           newPeerSettings
            //   202: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
            //   205: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
            //   208: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.setPeerSettings:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
            //   211: aload           6
            //   213: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getSettingsListenerQueue$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
            //   216: astore          15
            //   218: new             Ljava/lang/StringBuilder;
            //   221: dup            
            //   222: invokespecial   java/lang/StringBuilder.<init>:()V
            //   225: aload           6
            //   227: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getConnectionName$okhttp:()Ljava/lang/String;
            //   230: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   233: ldc_w           " onSettings"
            //   236: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   239: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   242: astore          name$iv
            //   244: lconst_0       
            //   245: lstore          delayNanos$iv
            //   247: iconst_1       
            //   248: istore          cancelable$iv
            //   250: iconst_0       
            //   251: istore          $i$f$execute
            //   253: aload           $this$iv
            //   255: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1;
            //   258: dup            
            //   259: aload           name$iv
            //   261: iload           cancelable$iv
            //   263: aload           6
            //   265: aload           newPeerSettings
            //   267: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;Lkotlin/jvm/internal/Ref$ObjectRef;)V
            //   270: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
            //   273: lload           delayNanos$iv
            //   275: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
            //   278: nop            
            //   279: nop            
            //   280: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   283: astore          10
            //   285: aload           9
            //   287: monitorexit    
            //   288: goto            299
            //   291: astore          10
            //   293: aload           9
            //   295: monitorexit    
            //   296: aload           10
            //   298: athrow         
            //   299: nop            
            //   300: aload           6
            //   302: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getWriter:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer;
            //   305: aload           newPeerSettings
            //   307: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
            //   310: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;
            //   313: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Writer.applyAndAckSettings:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;)V
            //   316: goto            328
            //   319: astore          e
            //   321: aload           6
            //   323: aload           e
            //   325: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$failConnection:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;Ljava/io/IOException;)V
            //   328: nop            
            //   329: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   332: astore          8
            //   334: aload           7
            //   336: monitorexit    
            //   337: goto            348
            //   340: astore          8
            //   342: aload           7
            //   344: monitorexit    
            //   345: aload           8
            //   347: athrow         
            //   348: aload_3         /* streamsToNotify */
            //   349: ifnull          421
            //   352: aload_3         /* streamsToNotify */
            //   353: astore          5
            //   355: iconst_0       
            //   356: istore          6
            //   358: aload           5
            //   360: arraylength    
            //   361: istore          7
            //   363: iload           6
            //   365: iload           7
            //   367: if_icmpge       421
            //   370: aload           5
            //   372: iload           6
            //   374: aaload         
            //   375: astore          stream
            //   377: aload           stream
            //   379: astore          9
            //   381: aload           9
            //   383: monitorenter   
            //   384: nop            
            //   385: iconst_0       
            //   386: istore          $i$a$-synchronized-Http2Connection$ReaderRunnable$applyAndAckSettings$2
            //   388: aload           stream
            //   390: lload           delta
            //   392: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream.addBytesToWriteWindow:(J)V
            //   395: nop            
            //   396: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   399: astore          10
            //   401: aload           9
            //   403: monitorexit    
            //   404: goto            415
            //   407: astore          10
            //   409: aload           9
            //   411: monitorexit    
            //   412: aload           10
            //   414: athrow         
            //   415: iinc            6, 1
            //   418: goto            363
            //   421: return         
            //    StackMapTable: 00 0F FF 00 4B 00 19 07 00 02 01 07 01 62 05 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 58 01 07 01 62 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 53 FF 00 23 00 19 07 00 02 01 07 01 62 05 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 58 01 07 01 62 00 00 00 00 00 00 00 00 00 00 00 00 04 00 02 07 00 53 07 01 62 FF 00 30 00 18 07 00 02 01 07 01 62 05 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 58 01 07 01 62 00 00 00 00 04 00 00 00 00 00 00 04 00 00 03 60 07 01 7F FF 00 5D 00 19 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 58 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 07 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 58 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00 53 07 00 7A FF 00 08 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 64 07 00 58 07 01 64 01 07 00 05 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00 FF 00 0B 00 19 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 64 07 00 58 07 01 64 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 9E FF 00 07 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 64 07 00 58 07 01 64 07 01 2E 07 00 05 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00 FF 00 0E 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 7F 01 01 07 00 05 07 00 05 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00 FF 00 2B 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 7F 01 01 07 00 C0 07 00 C0 00 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 01 07 00 9E FF 00 07 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 01 7F 01 01 07 00 C0 07 00 C0 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00 FF 00 05 00 17 07 00 02 01 07 01 62 07 01 7F 07 00 53 07 00 05 00 00 07 00 05 07 00 05 07 01 2E 07 01 62 00 00 00 07 01 28 04 07 01 8E 00 04 01 01 04 00 00
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  54     285    291    299    Any
            //  291    293    291    299    Any
            //  299    316    319    328    Ljava/io/IOException;
            //  43     334    340    348    Any
            //  340    342    340    348    Any
            //  384    401    407    415    Any
            //  407    409    407    415    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public void ackSettings() {
        }
        
        @Override
        public void ping(final boolean ack, final int payload1, final int payload2) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ifeq            169
            //     4: aload_0         /* this */
            //     5: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //     8: astore          4
            //    10: aload_0         /* this */
            //    11: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //    14: astore          5
            //    16: aload           4
            //    18: astore          6
            //    20: aload           6
            //    22: monitorenter   
            //    23: nop            
            //    24: iconst_0       
            //    25: istore          $i$a$-synchronized-Http2Connection$ReaderRunnable$ping$1
            //    27: iload_2         /* payload1 */
            //    28: tableswitch {
            //                2: 56
            //                3: 80
            //                4: 104
            //          default: 149
            //        }
            //    56: aload           5
            //    58: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getIntervalPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)J
            //    61: lstore          8
            //    63: aload           5
            //    65: lload           8
            //    67: lconst_1       
            //    68: ladd           
            //    69: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$setIntervalPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;J)V
            //    72: lload           8
            //    74: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
            //    77: goto            152
            //    80: aload           5
            //    82: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getDegradedPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)J
            //    85: lstore          8
            //    87: aload           5
            //    89: lload           8
            //    91: lconst_1       
            //    92: ladd           
            //    93: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$setDegradedPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;J)V
            //    96: lload           8
            //    98: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
            //   101: goto            152
            //   104: aload           5
            //   106: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getAwaitPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)J
            //   109: lstore          8
            //   111: aload           5
            //   113: lload           8
            //   115: lconst_1       
            //   116: ladd           
            //   117: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$setAwaitPongsReceived$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;J)V
            //   120: aload           5
            //   122: astore          $this$notifyAll$iv
            //   124: iconst_0       
            //   125: istore          $i$f$notifyAll
            //   127: aload           $this$notifyAll$iv
            //   129: ldc_w           "null cannot be cast to non-null type java.lang.Object"
            //   132: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   135: aload           $this$notifyAll$iv
            //   137: checkcast       Ljava/lang/Object;
            //   140: invokevirtual   java/lang/Object.notifyAll:()V
            //   143: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   146: goto            152
            //   149: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
            //   152: nop            
            //   153: astore          null
            //   155: aload           6
            //   157: monitorexit    
            //   158: goto            247
            //   161: astore          7
            //   163: aload           6
            //   165: monitorexit    
            //   166: aload           7
            //   168: athrow         
            //   169: aload_0         /* this */
            //   170: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //   173: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.access$getWriterQueue$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
            //   176: astore          4
            //   178: new             Ljava/lang/StringBuilder;
            //   181: dup            
            //   182: invokespecial   java/lang/StringBuilder.<init>:()V
            //   185: aload_0         /* this */
            //   186: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //   189: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.getConnectionName$okhttp:()Ljava/lang/String;
            //   192: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   195: ldc_w           " ping"
            //   198: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   201: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   204: astore          5
            //   206: aload_0         /* this */
            //   207: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
            //   210: astore          9
            //   212: lconst_0       
            //   213: lstore          delayNanos$iv
            //   215: iconst_1       
            //   216: istore          cancelable$iv
            //   218: iconst_0       
            //   219: istore          $i$f$execute
            //   221: aload           $this$iv
            //   223: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1;
            //   226: dup            
            //   227: aload           name$iv
            //   229: iload           cancelable$iv
            //   231: aload           9
            //   233: iload_2         /* payload1 */
            //   234: iload_3         /* payload2 */
            //   235: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1.<init>:(Ljava/lang/String;ZLru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;II)V
            //   238: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;
            //   241: lload           delayNanos$iv
            //   243: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.schedule:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/Task;J)V
            //   246: nop            
            //   247: return         
            //    StackMapTable: 00 08 FF 00 38 00 08 07 00 02 01 01 01 07 00 58 07 00 58 07 00 58 01 00 00 17 17 2C 42 07 00 05 FF 00 08 00 07 07 00 02 01 01 01 07 00 58 07 00 58 07 00 58 00 01 07 00 9E F8 00 07 FD 00 4D 07 00 05 07 00 05
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  23     155    161    169    Any
            //  161    163    161    169    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public void goAway(final int lastGoodStreamId, @NotNull final ErrorCode errorCode, @NotNull final ByteString debugData) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            if (debugData.size() > 0) {}
            Object streamsCopy = null;
            final Http2Connection this$0 = Http2Connection.this;
            final Http2Connection this$2 = Http2Connection.this;
            synchronized (this$0) {
                final int n = 0;
                final Collection $this$toTypedArray$iv = this$2.getStreams$okhttp().values();
                final int $i$f$toTypedArray = 0;
                final Collection thisCollection$iv = $this$toTypedArray$iv;
                streamsCopy = thisCollection$iv.toArray(new Http2Stream[0]);
                Http2Connection.access$setShutdown$p(this$2, true);
                final Unit instance = Unit.INSTANCE;
            }
            final Http2Stream[] array = (Http2Stream[])streamsCopy;
            for (int i = 0; i < array.length; ++i) {
                final Http2Stream http2Stream = array[i];
                if (http2Stream.getId() > lastGoodStreamId && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.removeStream$okhttp(http2Stream.getId());
                }
            }
        }
        
        @Override
        public void windowUpdate(final int streamId, final long windowSizeIncrement) {
            if (streamId == 0) {
                final Http2Connection this$0 = Http2Connection.this;
                final Http2Connection this$2 = Http2Connection.this;
                synchronized (this$0) {
                    final int n = 0;
                    Http2Connection.access$setWriteBytesMaximum$p(this$2, this$2.getWriteBytesMaximum() + windowSizeIncrement);
                    final Object $this$notifyAll$iv = this$2;
                    final int $i$f$notifyAll = 0;
                    Intrinsics.checkNotNull($this$notifyAll$iv, "null cannot be cast to non-null type java.lang.Object");
                    $this$notifyAll$iv.notifyAll();
                    final Unit instance = Unit.INSTANCE;
                    return;
                }
            }
            final Http2Stream stream = Http2Connection.this.getStream(streamId);
            if (stream != null) {
                synchronized (stream) {
                    final int n2 = 0;
                    stream.addBytesToWriteWindow(windowSizeIncrement);
                    final Unit instance2 = Unit.INSTANCE;
                }
            }
        }
        
        @Override
        public void priority(final int streamId, final int streamDependency, final int weight, final boolean exclusive) {
        }
        
        @Override
        public void pushPromise(final int streamId, final int promisedStreamId, @NotNull final List<Header> requestHeaders) {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            Http2Connection.this.pushRequestLater$okhttp(promisedStreamId, requestHeaders);
        }
        
        @Override
        public void alternateService(final int streamId, @NotNull final String origin, @NotNull final ByteString protocol, @NotNull final String host, final int port, final long maxAge) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Intrinsics.checkNotNullParameter(host, "host");
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;", "", "()V", "onSettings", "", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "settings", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "onStream", "stream", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;", "Companion", "okhttp" })
    public abstract static class Listener
    {
        @NotNull
        public static final Companion Companion;
        @JvmField
        @NotNull
        public static final Listener REFUSE_INCOMING_STREAMS;
        
        public abstract void onStream(@NotNull final Http2Stream p0) throws IOException;
        
        public void onSettings(@NotNull final Http2Connection connection, @NotNull final Settings settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }
        
        static {
            Companion = new Companion(null);
            REFUSE_INCOMING_STREAMS = (Listener)new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener$Companion;", "", "()V", "REFUSE_INCOMING_STREAMS", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;", "okhttp" })
        public static final class Companion
        {
            private Companion() {
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Companion;", "", "()V", "AWAIT_PING", "", "DEFAULT_SETTINGS", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "getDEFAULT_SETTINGS", "()Lokhttp3/internal/http2/Settings;", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Settings getDEFAULT_SETTINGS() {
            return Http2Connection.access$getDEFAULT_SETTINGS$cp();
        }
    }
}
