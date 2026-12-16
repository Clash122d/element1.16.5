// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.Deque;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ThreadPoolExecutor;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealCall;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0019\u0010 \u001a\u00020\u001f2\n\u0010!\u001a\u00060\u001aR\u00020\u001bH\u0000¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001bH\u0000¢\u0006\u0002\b$J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b%J\u0016\u0010&\u001a\b\u0018\u00010\u001aR\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J)\u0010)\u001a\u00020\u001f\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0,2\u0006\u0010!\u001a\u0002H*H\u0002¢\u0006\u0002\u0010-J\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001bH\u0000¢\u0006\u0002\b.J\u0019\u0010)\u001a\u00020\u001f2\n\u0010!\u001a\u00060\u001aR\u00020\u001bH\u0000¢\u0006\u0002\b.J\b\u0010/\u001a\u000200H\u0002J\f\u00101\u001a\b\u0012\u0004\u0012\u00020302J\u0006\u00104\u001a\u00020\u0010J\f\u00105\u001a\b\u0012\u0004\u0012\u00020302J\u0006\u00106\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0018\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u00060\u001aR\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;", "", "executorService", "Ljava/util/concurrent/ExecutorService;", "(Ljava/util/concurrent/ExecutorService;)V", "()V", "()Ljava/util/concurrent/ExecutorService;", "executorServiceOrNull", "<set-?>", "Ljava/lang/Runnable;", "idleCallback", "getIdleCallback", "()Ljava/lang/Runnable;", "setIdleCallback", "(Ljava/lang/Runnable;)V", "maxRequests", "", "getMaxRequests", "()I", "setMaxRequests", "(I)V", "maxRequestsPerHost", "getMaxRequestsPerHost", "setMaxRequestsPerHost", "readyAsyncCalls", "Ljava/util/ArrayDeque;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "runningAsyncCalls", "runningSyncCalls", "cancelAll", "", "enqueue", "call", "enqueue$okhttp", "executed", "executed$okhttp", "-deprecated_executorService", "findExistingCallWithHost", "host", "", "finished", "T", "calls", "Ljava/util/Deque;", "(Ljava/util/Deque;Ljava/lang/Object;)V", "finished$okhttp", "promoteAndExecute", "", "queuedCalls", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "queuedCallsCount", "runningCalls", "runningCallsCount", "okhttp" })
@SourceDebugExtension({ "SMAP\nDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dispatcher.kt\nokhttp3/Dispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1#2:242\n615#3,4:243\n1549#4:247\n1620#4,3:248\n1549#4:251\n1620#4,3:252\n*S KotlinDebug\n*F\n+ 1 Dispatcher.kt\nokhttp3/Dispatcher\n*L\n162#1:243,4\n222#1:247\n222#1:248,3\n227#1:251\n227#1:252,3\n*E\n" })
public final class Dispatcher
{
    private int maxRequests;
    private int maxRequestsPerHost;
    @Nullable
    private Runnable idleCallback;
    @Nullable
    private ExecutorService executorServiceOrNull;
    @NotNull
    private final ArrayDeque<RealCall.AsyncCall> readyAsyncCalls;
    @NotNull
    private final ArrayDeque<RealCall.AsyncCall> runningAsyncCalls;
    @NotNull
    private final ArrayDeque<RealCall> runningSyncCalls;
    
    public Dispatcher() {
        this.maxRequests = 64;
        this.maxRequestsPerHost = 5;
        this.readyAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningAsyncCalls = new ArrayDeque<RealCall.AsyncCall>();
        this.runningSyncCalls = new ArrayDeque<RealCall>();
    }
    
    public final synchronized int getMaxRequests() {
        return this.maxRequests;
    }
    
    public final void setMaxRequests(final int maxRequests) {
        if (maxRequests < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("max < 1: " + maxRequests).toString());
        }
        synchronized (this) {
            final int n2 = 0;
            this.maxRequests = maxRequests;
            final Unit instance = Unit.INSTANCE;
        }
        this.promoteAndExecute();
    }
    
    public final synchronized int getMaxRequestsPerHost() {
        return this.maxRequestsPerHost;
    }
    
    public final void setMaxRequestsPerHost(final int maxRequestsPerHost) {
        if (maxRequestsPerHost < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("max < 1: " + maxRequestsPerHost).toString());
        }
        synchronized (this) {
            final int n2 = 0;
            this.maxRequestsPerHost = maxRequestsPerHost;
            final Unit instance = Unit.INSTANCE;
        }
        this.promoteAndExecute();
    }
    
    @Nullable
    public final synchronized Runnable getIdleCallback() {
        return this.idleCallback;
    }
    
    public final synchronized void setIdleCallback(@Nullable final Runnable <set-?>) {
        this.idleCallback = <set-?>;
    }
    
    @JvmName(name = "executorService")
    @NotNull
    public final synchronized ExecutorService executorService() {
        if (this.executorServiceOrNull == null) {
            this.executorServiceOrNull = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), Util.threadFactory(Util.okHttpName + " Dispatcher", false));
        }
        final ExecutorService executorServiceOrNull = this.executorServiceOrNull;
        Intrinsics.checkNotNull(executorServiceOrNull);
        return executorServiceOrNull;
    }
    
    public Dispatcher(@NotNull final ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        this();
        this.executorServiceOrNull = executorService;
    }
    
    public final void enqueue$okhttp(@NotNull final RealCall.AsyncCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            final int n = 0;
            this.readyAsyncCalls.add(call);
            if (!call.getCall().getForWebSocket()) {
                final RealCall.AsyncCall existingCall = this.findExistingCallWithHost(call.getHost());
                if (existingCall != null) {
                    call.reuseCallsPerHostFrom(existingCall);
                }
            }
            final Unit instance = Unit.INSTANCE;
        }
        this.promoteAndExecute();
    }
    
    private final RealCall.AsyncCall findExistingCallWithHost(final String host) {
        for (final RealCall.AsyncCall existingCall : this.runningAsyncCalls) {
            if (Intrinsics.areEqual(existingCall.getHost(), host)) {
                return existingCall;
            }
        }
        for (final RealCall.AsyncCall existingCall : this.readyAsyncCalls) {
            if (Intrinsics.areEqual(existingCall.getHost(), host)) {
                return existingCall;
            }
        }
        return null;
    }
    
    public final synchronized void cancelAll() {
        for (final RealCall.AsyncCall call : this.readyAsyncCalls) {
            call.getCall().cancel();
        }
        for (final RealCall.AsyncCall call : this.runningAsyncCalls) {
            call.getCall().cancel();
        }
        for (final RealCall call2 : this.runningSyncCalls) {
            call2.cancel();
        }
    }
    
    private final boolean promoteAndExecute() {
        final Object $this$assertThreadDoesntHoldLock$iv = this;
        final int $i$f$assertThreadDoesntHoldLock = 0;
        if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
        }
        final List executableCalls = new ArrayList();
        boolean isRunning = false;
        synchronized (this) {
            final int n = 0;
            final Iterator<RealCall.AsyncCall> iterator = this.readyAsyncCalls.iterator();
            Intrinsics.checkNotNullExpressionValue(iterator, "readyAsyncCalls.iterator()");
            final Iterator i = iterator;
            while (i.hasNext()) {
                final RealCall.AsyncCall asyncCall = i.next();
                if (this.runningAsyncCalls.size() >= this.maxRequests) {
                    break;
                }
                if (asyncCall.getCallsPerHost().get() >= this.maxRequestsPerHost) {
                    continue;
                }
                i.remove();
                asyncCall.getCallsPerHost().incrementAndGet();
                final List list = executableCalls;
                Intrinsics.checkNotNullExpressionValue(asyncCall, "asyncCall");
                list.add(asyncCall);
                this.runningAsyncCalls.add(asyncCall);
            }
            isRunning = (this.runningCallsCount() > 0);
            final Unit instance = Unit.INSTANCE;
        }
        for (int j = 0; j < executableCalls.size(); ++j) {
            final RealCall.AsyncCall asyncCall2 = executableCalls.get(j);
            asyncCall2.executeOn(this.executorService());
        }
        return isRunning;
    }
    
    public final synchronized void executed$okhttp(@NotNull final RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.runningSyncCalls.add(call);
    }
    
    public final void finished$okhttp(@NotNull final RealCall.AsyncCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.getCallsPerHost().decrementAndGet();
        this.finished(this.runningAsyncCalls, call);
    }
    
    public final void finished$okhttp(@NotNull final RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.finished(this.runningSyncCalls, call);
    }
    
    private final <T> void finished(final Deque<T> calls, final T call) {
        Object idleCallback = null;
        synchronized (this) {
            final int n = 0;
            if (!calls.remove(call)) {
                throw new AssertionError((Object)"Call wasn't in-flight!");
            }
            idleCallback = this.idleCallback;
            final Unit instance = Unit.INSTANCE;
        }
        final boolean isRunning = this.promoteAndExecute();
        if (!isRunning && idleCallback != null) {
            ((Runnable)idleCallback).run();
        }
    }
    
    @NotNull
    public final synchronized List<Call> queuedCalls() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.readyAsyncCalls:Ljava/util/ArrayDeque;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$map */
        //    10: aload_1         /* $this$map$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: aload_1         /* $this$map$iv */
        //    17: bipush          10
        //    19: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    22: invokespecial   java/util/ArrayList.<init>:(I)V
        //    25: checkcast       Ljava/util/Collection;
        //    28: astore          destination$iv$iv
        //    30: iconst_0       
        //    31: istore          $i$f$mapTo
        //    33: aload_3         /* $this$mapTo$iv$iv */
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          6
        //    41: aload           6
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            91
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          item$iv$iv
        //    60: aload           destination$iv$iv
        //    62: aload           item$iv$iv
        //    64: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;
        //    67: astore          8
        //    69: astore          10
        //    71: iconst_0       
        //    72: istore          $i$a$-map-Dispatcher$queuedCalls$1
        //    74: aload           it
        //    76: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.getCall:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;
        //    79: aload           10
        //    81: swap           
        //    82: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    87: pop            
        //    88: goto            41
        //    91: aload           destination$iv$iv
        //    93: checkcast       Ljava/util/List;
        //    96: nop            
        //    97: invokestatic    java/util/Collections.unmodifiableList:(Ljava/util/List;)Ljava/util/List;
        //   100: dup            
        //   101: ldc_w           "unmodifiableList(readyAsyncCalls.map { it.call })"
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   107: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/Call;>;
        //    StackMapTable: 00 02 FF 00 29 00 07 07 00 02 07 01 52 01 07 01 52 07 01 5C 01 07 00 DF 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final synchronized List<Call> runningCalls() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.runningSyncCalls:Ljava/util/ArrayDeque;
        //     4: checkcast       Ljava/util/Collection;
        //     7: aload_0         /* this */
        //     8: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.runningAsyncCalls:Ljava/util/ArrayDeque;
        //    11: checkcast       Ljava/lang/Iterable;
        //    14: astore_1       
        //    15: astore          10
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$map */
        //    19: aload_1         /* $this$map$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: aload_1         /* $this$map$iv */
        //    26: bipush          10
        //    28: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    31: invokespecial   java/util/ArrayList.<init>:(I)V
        //    34: checkcast       Ljava/util/Collection;
        //    37: astore          destination$iv$iv
        //    39: iconst_0       
        //    40: istore          $i$f$mapTo
        //    42: aload_3         /* $this$mapTo$iv$iv */
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          6
        //    50: aload           6
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            100
        //    60: aload           6
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          item$iv$iv
        //    69: aload           destination$iv$iv
        //    71: aload           item$iv$iv
        //    73: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;
        //    76: astore          8
        //    78: astore          11
        //    80: iconst_0       
        //    81: istore          $i$a$-map-Dispatcher$runningCalls$1
        //    83: aload           it
        //    85: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.getCall:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;
        //    88: aload           11
        //    90: swap           
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            50
        //   100: aload           destination$iv$iv
        //   102: checkcast       Ljava/util/List;
        //   105: nop            
        //   106: aload           10
        //   108: swap           
        //   109: checkcast       Ljava/lang/Iterable;
        //   112: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   115: invokestatic    java/util/Collections.unmodifiableList:(Ljava/util/List;)Ljava/util/List;
        //   118: dup            
        //   119: ldc_w           "unmodifiableList(running\u2026yncCalls.map { it.call })"
        //   122: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   125: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/Call;>;
        //    StackMapTable: 00 02 FF 00 32 00 0B 07 00 02 07 01 52 01 07 01 52 07 01 5C 01 07 00 DF 00 00 00 07 01 5C 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final synchronized int queuedCallsCount() {
        return this.readyAsyncCalls.size();
    }
    
    public final synchronized int runningCallsCount() {
        return this.runningAsyncCalls.size() + this.runningSyncCalls.size();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "executorService", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_executorService")
    @NotNull
    @java.lang.Deprecated
    public final ExecutorService -deprecated_executorService() {
        return this.executorService();
    }
}
