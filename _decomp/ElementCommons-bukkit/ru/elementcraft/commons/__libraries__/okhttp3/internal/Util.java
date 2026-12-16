// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal;

import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import ru.elementcraft.commons.__libraries__.okhttp3.MediaType;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.functions.Function1;
import java.lang.reflect.Field;
import kotlin.io.CloseableKt;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import java.io.File;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.io.FileSystem;
import java.net.ServerSocket;
import java.io.Closeable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import kotlin.jvm.internal.InlineMarker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.net.SocketTimeoutException;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.io.InterruptedIOException;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Header;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import kotlin.text.Charsets;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import java.util.Locale;
import kotlin.jvm.internal.StringCompanionObject;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ThreadFactory;
import kotlin.text.Regex;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.okio.Options;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000¸\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u001a\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0017\u001a'\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!\"\u00020\"¢\u0006\u0002\u0010#\u001a\u001a\u0010$\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&H\u0086\b\u00f8\u0001\u0000\u001a-\u0010'\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)2\u0012\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u0002H)0!\"\u0002H)H\u0007¢\u0006\u0002\u0010+\u001a\u000e\u0010,\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011\u001a1\u0010-\u001a\u0004\u0018\u0001H)\"\u0004\b\u0000\u0010)2\u0006\u0010.\u001a\u00020\"2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H)002\u0006\u00101\u001a\u00020\u0011¢\u0006\u0002\u00102\u001a\u0016\u00103\u001a\u0002042\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u000f\u001a\"\u00106\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&H\u0086\b\u00f8\u0001\u0000\u001a%\u00107\u001a\u00020\u001b\"\u0004\b\u0000\u00108*\b\u0012\u0004\u0012\u0002H8092\u0006\u0010:\u001a\u0002H8H\u0000¢\u0006\u0002\u0010;\u001a\u0015\u0010<\u001a\u00020\u0014*\u00020=2\u0006\u0010>\u001a\u00020\u0014H\u0086\u0004\u001a\u0015\u0010<\u001a\u00020\u0017*\u00020\u00142\u0006\u0010>\u001a\u00020\u0017H\u0086\u0004\u001a\u0015\u0010<\u001a\u00020\u0014*\u00020?2\u0006\u0010>\u001a\u00020\u0014H\u0086\u0004\u001a\n\u0010@\u001a\u00020A*\u00020B\u001a\r\u0010C\u001a\u00020\u001b*\u00020\"H\u0080\b\u001a\r\u0010D\u001a\u00020\u001b*\u00020\"H\u0080\b\u001a\n\u0010E\u001a\u00020\u000f*\u00020\u0011\u001a\u0012\u0010F\u001a\u00020\u000f*\u00020G2\u0006\u0010H\u001a\u00020G\u001a\n\u0010I\u001a\u00020\u001b*\u00020J\u001a\n\u0010I\u001a\u00020\u001b*\u00020K\u001a\n\u0010I\u001a\u00020\u001b*\u00020L\u001a#\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00110!*\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010N\u001a\u00020\u0011¢\u0006\u0002\u0010O\u001a&\u0010P\u001a\u00020\u0014*\u00020\u00112\u0006\u0010Q\u001a\u00020R2\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a&\u0010P\u001a\u00020\u0014*\u00020\u00112\u0006\u0010U\u001a\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u001a\u0010V\u001a\u00020\u000f*\u00020W2\u0006\u0010X\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u0019\u001a;\u0010Z\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)*\b\u0012\u0004\u0012\u0002H)0[2\u0017\u0010\\\u001a\u0013\u0012\u0004\u0012\u0002H)\u0012\u0004\u0012\u00020\u000f0]¢\u0006\u0002\b^H\u0086\b\u00f8\u0001\u0000\u001a5\u0010_\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00110!2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010!2\u000e\u0010`\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110a¢\u0006\u0002\u0010b\u001a\n\u0010c\u001a\u00020\u0017*\u00020d\u001a+\u0010e\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010N\u001a\u00020\u00112\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110a¢\u0006\u0002\u0010f\u001a\n\u0010g\u001a\u00020\u0014*\u00020\u0011\u001a\u001e\u0010h\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u001e\u0010i\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u0014\u0010j\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u0014\u001a9\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00110!*\b\u0012\u0004\u0012\u00020\u00110!2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110!2\u000e\u0010`\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110a¢\u0006\u0002\u0010l\u001a\u0012\u0010m\u001a\u00020\u000f*\u00020n2\u0006\u0010o\u001a\u00020p\u001a\u0012\u0010q\u001a\u00020\u000f*\u00020L2\u0006\u0010r\u001a\u00020s\u001a\r\u0010t\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a\r\u0010u\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a\n\u0010v\u001a\u00020\u0014*\u00020R\u001a\n\u0010w\u001a\u00020\u0011*\u00020L\u001a\u0012\u0010x\u001a\u00020y*\u00020s2\u0006\u0010z\u001a\u00020y\u001a\n\u0010{\u001a\u00020\u0014*\u00020s\u001a\u0012\u0010|\u001a\u00020\u0014*\u00020}2\u0006\u0010~\u001a\u00020=\u001a\u001a\u0010|\u001a\u00020\u000f*\u00020W2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u0019\u001a\u0011\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010(*\u00020\u0003\u001a\u0012\u0010\u0081\u0001\u001a\u00020\u0003*\t\u0012\u0005\u0012\u00030\u0080\u00010(\u001a\u000b\u0010\u0082\u0001\u001a\u00020\u0011*\u00020\u0014\u001a\u000b\u0010\u0082\u0001\u001a\u00020\u0011*\u00020\u0017\u001a\u0016\u0010\u0083\u0001\u001a\u00020\u0011*\u00020G2\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f\u001a\u001d\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)*\b\u0012\u0004\u0012\u0002H)0(\u001a7\u0010\u0086\u0001\u001a\u0011\u0012\u0005\u0012\u0003H\u0088\u0001\u0012\u0005\u0012\u0003H\u0089\u00010\u0087\u0001\"\u0005\b\u0000\u0010\u0088\u0001\"\u0005\b\u0001\u0010\u0089\u0001*\u0011\u0012\u0005\u0012\u0003H\u0088\u0001\u0012\u0005\u0012\u0003H\u0089\u00010\u0087\u0001\u001a\u0014\u0010\u008a\u0001\u001a\u00020\u0017*\u00020\u00112\u0007\u0010\u008b\u0001\u001a\u00020\u0017\u001a\u0016\u0010\u008c\u0001\u001a\u00020\u0014*\u0004\u0018\u00010\u00112\u0007\u0010\u008b\u0001\u001a\u00020\u0014\u001a\u001f\u0010\u008d\u0001\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u000e\u0010\u008e\u0001\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a'\u0010\u008f\u0001\u001a\u00030\u0090\u0001*\b0\u0091\u0001j\u0003`\u0092\u00012\u0013\u0010\u0093\u0001\u001a\u000e\u0012\n\u0012\b0\u0091\u0001j\u0003`\u0092\u00010(\u001a\u0015\u0010\u0094\u0001\u001a\u00020\u001b*\u00030\u0095\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u0014\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000e\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0097\u0001" }, d2 = { "EMPTY_BYTE_ARRAY", "", "EMPTY_HEADERS", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "EMPTY_REQUEST", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "EMPTY_RESPONSE", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "UNICODE_BOMS", "Lru/elementcraft/commons/__libraries__/okio/Options;", "UTC", "Ljava/util/TimeZone;", "VERIFY_AS_IP_ADDRESS", "Lkotlin/text/Regex;", "assertionsEnabled", "", "okHttpName", "", "userAgent", "checkDuration", "", "name", "duration", "", "unit", "Ljava/util/concurrent/TimeUnit;", "checkOffsetAndCount", "", "arrayLength", "offset", "count", "format", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "ignoreIoExceptions", "block", "Lkotlin/Function0;", "immutableListOf", "", "T", "elements", "([Ljava/lang/Object;)Ljava/util/List;", "isSensitiveHeader", "readFieldOrNull", "instance", "fieldType", "Ljava/lang/Class;", "fieldName", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "daemon", "threadName", "addIfAbsent", "E", "", "element", "(Ljava/util/List;Ljava/lang/Object;)V", "and", "", "mask", "", "asFactory", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory;", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "assertThreadDoesntHoldLock", "assertThreadHoldsLock", "canParseAsIpAddress", "canReuseConnectionFor", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "other", "closeQuietly", "Ljava/io/Closeable;", "Ljava/net/ServerSocket;", "Ljava/net/Socket;", "concat", "value", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "delimiterOffset", "delimiter", "", "startIndex", "endIndex", "delimiters", "discard", "Lru/elementcraft/commons/__libraries__/okio/Source;", "timeout", "timeUnit", "filterList", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "hasIntersection", "comparator", "Ljava/util/Comparator;", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", "headersContentLength", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "indexOf", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "indexOfControlOrNonAscii", "indexOfFirstNonAsciiWhitespace", "indexOfLastNonAsciiWhitespace", "indexOfNonWhitespace", "intersect", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "isCivilized", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/io/FileSystem;", "file", "Ljava/io/File;", "isHealthy", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "notify", "notifyAll", "parseHexDigit", "peerName", "readBomAsCharset", "Ljava/nio/charset/Charset;", "default", "readMedium", "skipAll", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "b", "toHeaderList", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "toHeaders", "toHexString", "toHostHeader", "includeDefaultPort", "toImmutableList", "toImmutableMap", "", "K", "V", "toLongOrDefault", "defaultValue", "toNonNegativeInt", "trimSubstring", "wait", "withSuppressed", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "suppressed", "writeMedium", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "medium", "okhttp" })
@JvmName(name = "Util")
@SourceDebugExtension({ "SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,636:1\n37#2,2:637\n1627#3,6:639\n1#4:645\n1549#5:646\n1620#5,3:647\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n*L\n127#1:637,2\n167#1:639,6\n300#1:646\n300#1:647,3\n*E\n" })
public final class Util
{
    @JvmField
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY;
    @JvmField
    @NotNull
    public static final Headers EMPTY_HEADERS;
    @JvmField
    @NotNull
    public static final ResponseBody EMPTY_RESPONSE;
    @JvmField
    @NotNull
    public static final RequestBody EMPTY_REQUEST;
    @NotNull
    private static final Options UNICODE_BOMS;
    @JvmField
    @NotNull
    public static final TimeZone UTC;
    @NotNull
    private static final Regex VERIFY_AS_IP_ADDRESS;
    @JvmField
    public static final boolean assertionsEnabled;
    @JvmField
    @NotNull
    public static final String okHttpName;
    @NotNull
    public static final String userAgent = "okhttp/4.12.0";
    
    public static final void checkOffsetAndCount(final long arrayLength, final long offset, final long count) {
        if ((offset | count) < 0L || offset > arrayLength || arrayLength - offset < count) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }
    
    @NotNull
    public static final ThreadFactory threadFactory(@NotNull final String name, final boolean daemon) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Util::threadFactory$lambda$1;
    }
    
    @NotNull
    public static final String[] intersect(@NotNull final String[] $this$intersect, @NotNull final String[] other, @NotNull final Comparator<? super String> comparator) {
        Intrinsics.checkNotNullParameter($this$intersect, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        final List result = new ArrayList();
        for (int i = 0; i < $this$intersect.length; ++i) {
            final String a = $this$intersect[i];
            for (int j = 0; j < other.length; ++j) {
                final String b = other[j];
                if (comparator.compare(a, b) == 0) {
                    result.add(a);
                    break;
                }
            }
        }
        final Collection $this$toTypedArray$iv = result;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        return thisCollection$iv.toArray(new String[0]);
    }
    
    public static final boolean hasIntersection(@NotNull final String[] $this$hasIntersection, @Nullable final String[] other, @NotNull final Comparator<? super String> comparator) {
        Intrinsics.checkNotNullParameter($this$hasIntersection, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if ($this$hasIntersection.length == 0 || other == null || other.length == 0) {
            return false;
        }
        for (int i = 0; i < $this$hasIntersection.length; ++i) {
            final String a = $this$hasIntersection[i];
            final Iterator<String> iterator = ArrayIteratorKt.iterator(other);
            while (iterator.hasNext()) {
                final String b = iterator.next();
                if (comparator.compare(a, b) == 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @NotNull
    public static final String toHostHeader(@NotNull final HttpUrl $this$toHostHeader, final boolean includeDefaultPort) {
        Intrinsics.checkNotNullParameter($this$toHostHeader, "<this>");
        final String host = StringsKt__StringsKt.contains$default($this$toHostHeader.host(), ":", false, 2, null) ? ('[' + $this$toHostHeader.host() + ']') : $this$toHostHeader.host();
        return (includeDefaultPort || $this$toHostHeader.port() != HttpUrl.Companion.defaultPort($this$toHostHeader.scheme())) ? (host + ':' + $this$toHostHeader.port()) : host;
    }
    
    public static final int indexOf(@NotNull final String[] $this$indexOf, @NotNull final String value, @NotNull final Comparator<String> comparator) {
        Intrinsics.checkNotNullParameter($this$indexOf, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        final Object[] $this$indexOfFirst$iv = $this$indexOf;
        final int $i$f$indexOfFirst = 0;
        for (int index$iv = 0; index$iv < $this$indexOfFirst$iv.length; ++index$iv) {
            final String it = (String)$this$indexOfFirst$iv[index$iv];
            final int n = 0;
            if (comparator.compare(it, value) == 0) {
                return index$iv;
            }
        }
        return -1;
    }
    
    @NotNull
    public static final String[] concat(@NotNull final String[] $this$concat, @NotNull final String value) {
        Intrinsics.checkNotNullParameter($this$concat, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final String[] copy = Arrays.copyOf($this$concat, $this$concat.length + 1);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, newSize)");
        final String[] result = copy;
        result[ArraysKt___ArraysKt.getLastIndex(result)] = value;
        return result;
    }
    
    public static final int indexOfFirstNonAsciiWhitespace(@NotNull final String $this$indexOfFirstNonAsciiWhitespace, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfFirstNonAsciiWhitespace, "<this>");
        for (int i = startIndex; i < endIndex; ++i) {
            final char char1 = $this$indexOfFirstNonAsciiWhitespace.charAt(i);
            if (char1 != '\t' && char1 != '\n' && char1 != '\f' && char1 != '\r' && char1 != ' ') {
                return i;
            }
        }
        return endIndex;
    }
    
    public static final int indexOfLastNonAsciiWhitespace(@NotNull final String $this$indexOfLastNonAsciiWhitespace, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfLastNonAsciiWhitespace, "<this>");
        int i = endIndex - 1;
        if (startIndex <= i) {
            while (true) {
                final char char1 = $this$indexOfLastNonAsciiWhitespace.charAt(i);
                if (char1 != '\t' && char1 != '\n' && char1 != '\f' && char1 != '\r' && char1 != ' ') {
                    return i + 1;
                }
                if (i == startIndex) {
                    break;
                }
                --i;
            }
        }
        return startIndex;
    }
    
    @NotNull
    public static final String trimSubstring(@NotNull final String $this$trimSubstring, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$trimSubstring, "<this>");
        final int start = indexOfFirstNonAsciiWhitespace($this$trimSubstring, startIndex, endIndex);
        final int end = indexOfLastNonAsciiWhitespace($this$trimSubstring, start, endIndex);
        final String substring = $this$trimSubstring.substring(start, end);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return substring;
    }
    
    public static final int delimiterOffset(@NotNull final String $this$delimiterOffset, @NotNull final String delimiters, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$delimiterOffset, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        for (int i = startIndex; i < endIndex; ++i) {
            if (StringsKt__StringsKt.contains$default(delimiters, $this$delimiterOffset.charAt(i), false, 2, null)) {
                return i;
            }
        }
        return endIndex;
    }
    
    public static final int delimiterOffset(@NotNull final String $this$delimiterOffset, final char delimiter, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$delimiterOffset, "<this>");
        for (int i = startIndex; i < endIndex; ++i) {
            if ($this$delimiterOffset.charAt(i) == delimiter) {
                return i;
            }
        }
        return endIndex;
    }
    
    public static final int indexOfControlOrNonAscii(@NotNull final String $this$indexOfControlOrNonAscii) {
        Intrinsics.checkNotNullParameter($this$indexOfControlOrNonAscii, "<this>");
        for (int i = 0; i < $this$indexOfControlOrNonAscii.length(); ++i) {
            final char c = $this$indexOfControlOrNonAscii.charAt(i);
            if (Intrinsics.compare(c, 31) <= 0 || Intrinsics.compare(c, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }
    
    public static final boolean canParseAsIpAddress(@NotNull final String $this$canParseAsIpAddress) {
        Intrinsics.checkNotNullParameter($this$canParseAsIpAddress, "<this>");
        return Util.VERIFY_AS_IP_ADDRESS.matches($this$canParseAsIpAddress);
    }
    
    public static final boolean isSensitiveHeader(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.equals(name, "Authorization", true) || StringsKt__StringsJVMKt.equals(name, "Cookie", true) || StringsKt__StringsJVMKt.equals(name, "Proxy-Authorization", true) || StringsKt__StringsJVMKt.equals(name, "Set-Cookie", true);
    }
    
    @NotNull
    public static final String format(@NotNull final String format, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final Locale us = Locale.US;
        final Object[] copy = Arrays.copyOf(args, args.length);
        final String format2 = String.format(us, format, Arrays.copyOf(copy, copy.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
        return format2;
    }
    
    @NotNull
    public static final Charset readBomAsCharset(@NotNull final BufferedSource $this$readBomAsCharset, @NotNull final Charset default) throws IOException {
        Intrinsics.checkNotNullParameter($this$readBomAsCharset, "<this>");
        Intrinsics.checkNotNullParameter(default, "default");
        Charset charset = null;
        switch ($this$readBomAsCharset.select(Util.UNICODE_BOMS)) {
            case 0: {
                Intrinsics.checkNotNullExpressionValue(charset = StandardCharsets.UTF_8, "UTF_8");
                break;
            }
            case 1: {
                Intrinsics.checkNotNullExpressionValue(charset = StandardCharsets.UTF_16BE, "UTF_16BE");
                break;
            }
            case 2: {
                Intrinsics.checkNotNullExpressionValue(charset = StandardCharsets.UTF_16LE, "UTF_16LE");
                break;
            }
            case 3: {
                charset = Charsets.INSTANCE.UTF32_BE();
                break;
            }
            case 4: {
                charset = Charsets.INSTANCE.UTF32_LE();
                break;
            }
            case -1: {
                charset = default;
                break;
            }
            default: {
                throw new AssertionError();
            }
        }
        return charset;
    }
    
    public static final int checkDuration(@NotNull final String name, final long duration, @Nullable final TimeUnit unit) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (duration < 0L) {
            final int n = 0;
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (unit == null) {
            final int n2 = 0;
            throw new IllegalStateException("unit == null".toString());
        }
        final long millis = unit.toMillis(duration);
        if (millis > 2147483647L) {
            final int n3 = 0;
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis == 0L && duration > 0L) {
            final int n4 = 0;
            throw new IllegalArgumentException((name + " too small.").toString());
        }
        return (int)millis;
    }
    
    public static final int parseHexDigit(final char $this$parseHexDigit) {
        return ('0' <= $this$parseHexDigit && $this$parseHexDigit < ':') ? ($this$parseHexDigit - '0') : (('a' <= $this$parseHexDigit && $this$parseHexDigit < 'g') ? ($this$parseHexDigit - 'a' + 10) : (('A' <= $this$parseHexDigit && $this$parseHexDigit < 'G') ? ($this$parseHexDigit - 'A' + 10) : -1));
    }
    
    @NotNull
    public static final Headers toHeaders(@NotNull final List<Header> $this$toHeaders) {
        Intrinsics.checkNotNullParameter($this$toHeaders, "<this>");
        final Headers.Builder builder = new Headers.Builder();
        for (final Header header : $this$toHeaders) {
            final ByteString name = header.component1();
            final ByteString value = header.component2();
            builder.addLenient$okhttp(name.utf8(), value.utf8());
        }
        return builder.build();
    }
    
    @NotNull
    public static final List<Header> toHeaderList(@NotNull final Headers $this$toHeaderList) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: aload_0         /* $this$toHeaderList */
        //     8: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.size:()I
        //    11: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_1        /* $this$map$iv */
        //    18: iconst_0       
        //    19: istore_2        /* $i$f$map */
        //    20: aload_1         /* $this$map$iv */
        //    21: astore_3       
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload_1         /* $this$map$iv */
        //    27: bipush          10
        //    29: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    32: invokespecial   java/util/ArrayList.<init>:(I)V
        //    35: checkcast       Ljava/util/Collection;
        //    38: astore          destination$iv$iv
        //    40: iconst_0       
        //    41: istore          $i$f$mapTo
        //    43: aload_3         /* $this$mapTo$iv$iv */
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          6
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            113
        //    61: aload           6
        //    63: checkcast       Lkotlin/collections/IntIterator;
        //    66: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    69: istore          item$iv$iv
        //    71: aload           destination$iv$iv
        //    73: iload           item$iv$iv
        //    75: istore          8
        //    77: astore          10
        //    79: iconst_0       
        //    80: istore          $i$a$-map-Util$toHeaderList$1
        //    82: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;
        //    85: dup            
        //    86: aload_0         /* $this$toHeaderList */
        //    87: iload           it
        //    89: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.name:(I)Ljava/lang/String;
        //    92: aload_0         /* $this$toHeaderList */
        //    93: iload           it
        //    95: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.value:(I)Ljava/lang/String;
        //    98: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   101: aload           10
        //   103: swap           
        //   104: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   109: pop            
        //   110: goto            51
        //   113: aload           destination$iv$iv
        //   115: checkcast       Ljava/util/List;
        //   118: nop            
        //   119: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okhttp3/Headers;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;>;
        //    StackMapTable: 00 02 FF 00 33 00 07 07 00 A7 07 02 43 01 07 02 43 07 00 FF 01 07 01 18 00 00 3D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean canReuseConnectionFor(@NotNull final HttpUrl $this$canReuseConnectionFor, @NotNull final HttpUrl other) {
        Intrinsics.checkNotNullParameter($this$canReuseConnectionFor, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual($this$canReuseConnectionFor.host(), other.host()) && $this$canReuseConnectionFor.port() == other.port() && Intrinsics.areEqual($this$canReuseConnectionFor.scheme(), other.scheme());
    }
    
    @NotNull
    public static final EventListener.Factory asFactory(@NotNull final EventListener $this$asFactory) {
        Intrinsics.checkNotNullParameter($this$asFactory, "<this>");
        return Util::asFactory$lambda$8;
    }
    
    public static final int and(final byte $this$and, final int mask) {
        return $this$and & mask;
    }
    
    public static final int and(final short $this$and, final int mask) {
        return $this$and & mask;
    }
    
    public static final long and(final int $this$and, final long mask) {
        return (long)$this$and & mask;
    }
    
    public static final void writeMedium(@NotNull final BufferedSink $this$writeMedium, final int medium) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeMedium, "<this>");
        $this$writeMedium.writeByte(medium >>> 16 & 0xFF);
        $this$writeMedium.writeByte(medium >>> 8 & 0xFF);
        $this$writeMedium.writeByte(medium & 0xFF);
    }
    
    public static final int readMedium(@NotNull final BufferedSource $this$readMedium) throws IOException {
        Intrinsics.checkNotNullParameter($this$readMedium, "<this>");
        return and($this$readMedium.readByte(), 255) << 16 | and($this$readMedium.readByte(), 255) << 8 | and($this$readMedium.readByte(), 255);
    }
    
    public static final boolean skipAll(@NotNull final Source $this$skipAll, final int duration, @NotNull final TimeUnit timeUnit) throws IOException {
        Intrinsics.checkNotNullParameter($this$skipAll, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        final long nowNs = System.nanoTime();
        final long originalDurationNs = $this$skipAll.timeout().hasDeadline() ? ($this$skipAll.timeout().deadlineNanoTime() - nowNs) : Long.MAX_VALUE;
        $this$skipAll.timeout().deadlineNanoTime(nowNs + Math.min(originalDurationNs, timeUnit.toNanos(duration)));
        boolean b;
        try {
            final Buffer skipBuffer = new Buffer();
            while ($this$skipAll.read(skipBuffer, 8192L) != -1L) {
                skipBuffer.clear();
            }
            b = true;
        }
        catch (final InterruptedIOException _) {
            b = false;
        }
        finally {
            if (originalDurationNs == Long.MAX_VALUE) {
                $this$skipAll.timeout().clearDeadline();
            }
            else {
                $this$skipAll.timeout().deadlineNanoTime(nowNs + originalDurationNs);
            }
        }
        return b;
    }
    
    public static final boolean discard(@NotNull final Source $this$discard, final int timeout, @NotNull final TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter($this$discard, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        boolean skipAll;
        try {
            skipAll = skipAll($this$discard, timeout, timeUnit);
        }
        catch (final IOException _) {
            skipAll = false;
        }
        return skipAll;
    }
    
    @NotNull
    public static final String peerName(@NotNull final Socket $this$peerName) {
        Intrinsics.checkNotNullParameter($this$peerName, "<this>");
        final SocketAddress address = $this$peerName.getRemoteSocketAddress();
        String s;
        if (address instanceof InetSocketAddress) {
            Intrinsics.checkNotNullExpressionValue(s = ((InetSocketAddress)address).getHostName(), "address.hostName");
        }
        else {
            s = address.toString();
        }
        return s;
    }
    
    public static final boolean isHealthy(@NotNull final Socket $this$isHealthy, @NotNull final BufferedSource source) {
        Intrinsics.checkNotNullParameter($this$isHealthy, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        boolean b2;
        try {
            final int readTimeout = $this$isHealthy.getSoTimeout();
            boolean b;
            try {
                $this$isHealthy.setSoTimeout(1);
                b = !source.exhausted();
            }
            finally {
                $this$isHealthy.setSoTimeout(readTimeout);
            }
            b2 = b;
        }
        catch (final SocketTimeoutException _) {
            b2 = true;
        }
        catch (final IOException _2) {
            b2 = false;
        }
        return b2;
    }
    
    public static final void ignoreIoExceptions(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$ignoreIoExceptions = 0;
        try {
            block.invoke();
        }
        catch (final IOException ex) {}
    }
    
    public static final void threadName(@NotNull final String name, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$threadName = 0;
        final Thread currentThread = Thread.currentThread();
        final String oldName = currentThread.getName();
        currentThread.setName(name);
        try {
            block.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            currentThread.setName(oldName);
            InlineMarker.finallyEnd(1);
        }
    }
    
    public static final int skipAll(@NotNull final Buffer $this$skipAll, final byte b) {
        Intrinsics.checkNotNullParameter($this$skipAll, "<this>");
        int count = 0;
        while (!$this$skipAll.exhausted() && $this$skipAll.getByte(0L) == b) {
            ++count;
            $this$skipAll.readByte();
        }
        return count;
    }
    
    public static final int indexOfNonWhitespace(@NotNull final String $this$indexOfNonWhitespace, final int startIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfNonWhitespace, "<this>");
        for (int i = startIndex; i < $this$indexOfNonWhitespace.length(); ++i) {
            final char c = $this$indexOfNonWhitespace.charAt(i);
            if (c != ' ' && c != '\t') {
                return i;
            }
        }
        return $this$indexOfNonWhitespace.length();
    }
    
    public static final long headersContentLength(@NotNull final Response $this$headersContentLength) {
        Intrinsics.checkNotNullParameter($this$headersContentLength, "<this>");
        final String value = $this$headersContentLength.headers().get("Content-Length");
        return (value != null) ? toLongOrDefault(value, -1L) : -1L;
    }
    
    public static final long toLongOrDefault(@NotNull final String $this$toLongOrDefault, final long defaultValue) {
        Intrinsics.checkNotNullParameter($this$toLongOrDefault, "<this>");
        long long1;
        try {
            long1 = Long.parseLong($this$toLongOrDefault);
        }
        catch (final NumberFormatException _) {
            long1 = defaultValue;
        }
        return long1;
    }
    
    public static final int toNonNegativeInt(@Nullable final String $this$toNonNegativeInt, final int defaultValue) {
        try {
            if ($this$toNonNegativeInt != null) {
                final long value = Long.parseLong($this$toNonNegativeInt);
                return (value > 2147483647L) ? Integer.MAX_VALUE : ((value < 0L) ? 0 : ((int)value));
            }
            return defaultValue;
        }
        catch (final NumberFormatException _) {
            return defaultValue;
        }
    }
    
    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull final List<? extends T> $this$toImmutableList) {
        Intrinsics.checkNotNullParameter($this$toImmutableList, "<this>");
        final List<Object> unmodifiableList = (List<Object>)Collections.unmodifiableList(CollectionsKt___CollectionsKt.toMutableList((Collection<? extends T>)$this$toImmutableList));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(toMutableList())");
        return (List<T>)unmodifiableList;
    }
    
    @SafeVarargs
    @NotNull
    public static final <T> List<T> immutableListOf(@NotNull final T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final T[] original = elements.clone();
        final List<Object> unmodifiableList = (List<Object>)Collections.unmodifiableList((List<? extends T>)CollectionsKt__CollectionsKt.listOf((T[])Arrays.copyOf((T[])original, original.length)));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return (List<T>)unmodifiableList;
    }
    
    @NotNull
    public static final <K, V> Map<K, V> toImmutableMap(@NotNull final Map<K, ? extends V> $this$toImmutableMap) {
        Intrinsics.checkNotNullParameter($this$toImmutableMap, "<this>");
        Map<Object, Object> map;
        if ($this$toImmutableMap.isEmpty()) {
            map = (Map<Object, Object>)MapsKt__MapsKt.emptyMap();
        }
        else {
            Intrinsics.checkNotNullExpressionValue(map = (Map<Object, Object>)Collections.unmodifiableMap((Map<? extends K, ? extends V>)new LinkedHashMap<K, V>((Map<? extends K, ? extends V>)$this$toImmutableMap)), "{\n    Collections.unmodi\u2026(LinkedHashMap(this))\n  }");
        }
        return (Map<K, V>)map;
    }
    
    public static final void closeQuietly(@NotNull final Closeable $this$closeQuietly) {
        Intrinsics.checkNotNullParameter($this$closeQuietly, "<this>");
        try {
            $this$closeQuietly.close();
        }
        catch (final RuntimeException rethrown) {
            throw rethrown;
        }
        catch (final Exception ex) {}
    }
    
    public static final void closeQuietly(@NotNull final Socket $this$closeQuietly) {
        Intrinsics.checkNotNullParameter($this$closeQuietly, "<this>");
        try {
            $this$closeQuietly.close();
        }
        catch (final AssertionError e) {
            throw e;
        }
        catch (final RuntimeException rethrown) {
            if (Intrinsics.areEqual(rethrown.getMessage(), "bio == null")) {
                return;
            }
            throw rethrown;
        }
        catch (final Exception ex) {}
    }
    
    public static final void closeQuietly(@NotNull final ServerSocket $this$closeQuietly) {
        Intrinsics.checkNotNullParameter($this$closeQuietly, "<this>");
        try {
            $this$closeQuietly.close();
        }
        catch (final RuntimeException rethrown) {
            throw rethrown;
        }
        catch (final Exception ex) {}
    }
    
    public static final boolean isCivilized(@NotNull final FileSystem $this$isCivilized, @NotNull final File file) {
        Intrinsics.checkNotNullParameter($this$isCivilized, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        final Closeable $this$closeFinally = $this$isCivilized.sink(file);
        Throwable cause = null;
        try {
            final Sink it = (Sink)$this$closeFinally;
            final int n = 0;
            try {
                $this$isCivilized.delete(file);
                return true;
            }
            catch (final IOException ex) {
                final Unit instance = Unit.INSTANCE;
            }
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
        $this$isCivilized.delete(file);
        return false;
    }
    
    @NotNull
    public static final String toHexString(final long $this$toHexString) {
        final String hexString = Long.toHexString($this$toHexString);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(this)");
        return hexString;
    }
    
    @NotNull
    public static final String toHexString(final int $this$toHexString) {
        final String hexString = Integer.toHexString($this$toHexString);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(this)");
        return hexString;
    }
    
    public static final void wait(@NotNull final Object $this$wait) {
        Intrinsics.checkNotNullParameter($this$wait, "<this>");
        final int $i$f$wait = 0;
        $this$wait.wait();
    }
    
    public static final void notify(@NotNull final Object $this$notify) {
        Intrinsics.checkNotNullParameter($this$notify, "<this>");
        final int $i$f$notify = 0;
        $this$notify.notify();
    }
    
    public static final void notifyAll(@NotNull final Object $this$notifyAll) {
        Intrinsics.checkNotNullParameter($this$notifyAll, "<this>");
        final int $i$f$notifyAll = 0;
        $this$notifyAll.notifyAll();
    }
    
    @Nullable
    public static final <T> T readFieldOrNull(@NotNull final Object instance, @NotNull final Class<T> fieldType, @NotNull final String fieldName) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class c = instance.getClass();
        while (!Intrinsics.areEqual(c, Object.class)) {
            try {
                final Field field = c.getDeclaredField(fieldName);
                field.setAccessible(true);
                final Object value = field.get(instance);
                return fieldType.isInstance(value) ? fieldType.cast(value) : null;
            }
            catch (final NoSuchFieldException ex) {
                final Class superclass = c.getSuperclass();
                Intrinsics.checkNotNullExpressionValue(superclass, "c.superclass");
                c = superclass;
                continue;
            }
            break;
        }
        if (!Intrinsics.areEqual(fieldName, "delegate")) {
            final Object delegate = readFieldOrNull(instance, Object.class, "delegate");
            if (delegate != null) {
                return (T)readFieldOrNull(delegate, (Class<Object>)fieldType, fieldName);
            }
        }
        return null;
    }
    
    public static final <E> void addIfAbsent(@NotNull final List<E> $this$addIfAbsent, final E element) {
        Intrinsics.checkNotNullParameter($this$addIfAbsent, "<this>");
        if (!$this$addIfAbsent.contains(element)) {
            $this$addIfAbsent.add(element);
        }
    }
    
    public static final void assertThreadHoldsLock(@NotNull final Object $this$assertThreadHoldsLock) {
        Intrinsics.checkNotNullParameter($this$assertThreadHoldsLock, "<this>");
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock));
        }
    }
    
    public static final void assertThreadDoesntHoldLock(@NotNull final Object $this$assertThreadDoesntHoldLock) {
        Intrinsics.checkNotNullParameter($this$assertThreadDoesntHoldLock, "<this>");
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock));
        }
    }
    
    @NotNull
    public static final Throwable withSuppressed(@NotNull final Exception $this$withSuppressed, @NotNull final List<? extends Exception> suppressed) {
        Intrinsics.checkNotNullParameter($this$withSuppressed, "<this>");
        Intrinsics.checkNotNullParameter(suppressed, "suppressed");
        final Exception $this$withSuppressed_u24lambda_u2410 = $this$withSuppressed;
        final int n = 0;
        for (final Exception e : suppressed) {
            ExceptionsKt__ExceptionsKt.addSuppressed($this$withSuppressed_u24lambda_u2410, e);
        }
        return $this$withSuppressed;
    }
    
    @NotNull
    public static final <T> List<T> filterList(@NotNull final Iterable<? extends T> $this$filterList, @NotNull final Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final int $i$f$filterList = 0;
        List result = CollectionsKt__CollectionsKt.emptyList();
        for (final Object i : $this$filterList) {
            if (predicate.invoke((Object)i)) {
                if (result.isEmpty()) {
                    result = new ArrayList();
                }
                final List list = result;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                TypeIntrinsics.asMutableList(list).add(i);
            }
        }
        return result;
    }
    
    private static final Thread threadFactory$lambda$1(final String $name, final boolean $daemon, final Runnable runnable) {
        Intrinsics.checkNotNullParameter($name, "$name");
        final Thread $this$threadFactory_u24lambda_u241_u24lambda_u240 = new Thread(runnable, $name);
        final int n = 0;
        $this$threadFactory_u24lambda_u241_u24lambda_u240.setDaemon($daemon);
        return $this$threadFactory_u24lambda_u241_u24lambda_u240;
    }
    
    private static final EventListener asFactory$lambda$8(final EventListener $this_asFactory, final Call it) {
        Intrinsics.checkNotNullParameter($this_asFactory, "$this_asFactory");
        Intrinsics.checkNotNullParameter(it, "it");
        return $this_asFactory;
    }
    
    static {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_HEADERS = Headers.Companion.of(new String[0]);
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, Util.EMPTY_BYTE_ARRAY, null, 1, null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, Util.EMPTY_BYTE_ARRAY, null, 0, 0, 7, null);
        UNICODE_BOMS = Options.Companion.of(ByteString.Companion.decodeHex("efbbbf"), ByteString.Companion.decodeHex("feff"), ByteString.Companion.decodeHex("fffe"), ByteString.Companion.decodeHex("0000ffff"), ByteString.Companion.decodeHex("ffff0000"));
        final TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNull(timeZone);
        UTC = timeZone;
        VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = OkHttpClient.class.desiredAssertionStatus();
        final String name = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "OkHttpClient::class.java.name");
        okHttpName = StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(name, "ru.elementcraft.commons.__libraries__.okhttp3."), "Client");
    }
}
