// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import ru.elementcraft.commons.__libraries__.okhttp3.ConnectionPool;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.lang.ref.Reference;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.Task;
import java.util.Iterator;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskQueue;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u000e\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0005J\u0018\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u000e\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "", "taskRunner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskRunner;", "maxIdleConnections", "", "keepAliveDuration", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "(Lokhttp3/internal/concurrent/TaskRunner;IJLjava/util/concurrent/TimeUnit;)V", "cleanupQueue", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;", "cleanupTask", "ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool$cleanupTask$1", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool$cleanupTask$1;", "connections", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "keepAliveDurationNs", "callAcquirePooledConnection", "", "address", "Lru/elementcraft/commons/__libraries__/okhttp3/Address;", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "routes", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "requireMultiplexed", "cleanup", "now", "connectionBecameIdle", "connection", "connectionCount", "evictAll", "", "idleConnectionCount", "pruneAndGetAllocationCount", "put", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nRealConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealConnectionPool.kt\nokhttp3/internal/connection/RealConnectionPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,250:1\n1#2:251\n1774#3,4:252\n608#4,4:256\n608#4,4:260\n608#4,4:264\n*S KotlinDebug\n*F\n+ 1 RealConnectionPool.kt\nokhttp3/internal/connection/RealConnectionPool\n*L\n60#1:252,4\n95#1:256,4\n106#1:260,4\n215#1:264,4\n*E\n" })
public final class RealConnectionPool
{
    @NotNull
    public static final Companion Companion;
    private final int maxIdleConnections;
    private final long keepAliveDurationNs;
    @NotNull
    private final TaskQueue cleanupQueue;
    @NotNull
    private final RealConnectionPool$cleanupTask.RealConnectionPool$cleanupTask$1 cleanupTask;
    @NotNull
    private final ConcurrentLinkedQueue<RealConnection> connections;
    
    public RealConnectionPool(@NotNull final TaskRunner taskRunner, final int maxIdleConnections, final long keepAliveDuration, @NotNull final TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.maxIdleConnections = maxIdleConnections;
        this.keepAliveDurationNs = timeUnit.toNanos(keepAliveDuration);
        this.cleanupQueue = taskRunner.newQueue();
        this.cleanupTask = new RealConnectionPool$cleanupTask.RealConnectionPool$cleanupTask$1(this, Util.okHttpName + " ConnectionPool");
        this.connections = new ConcurrentLinkedQueue<RealConnection>();
        if (keepAliveDuration <= 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("keepAliveDuration <= 0: " + keepAliveDuration).toString());
        }
    }
    
    public final int idleConnectionCount() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool.connections:Ljava/util/concurrent/ConcurrentLinkedQueue;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1        /* $this$count$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$count */
        //    10: aload_1         /* $this$count$iv */
        //    11: instanceof      Ljava/util/Collection;
        //    14: ifeq            33
        //    17: aload_1         /* $this$count$iv */
        //    18: checkcast       Ljava/util/Collection;
        //    21: invokeinterface java/util/Collection.isEmpty:()Z
        //    26: ifeq            33
        //    29: iconst_0       
        //    30: goto            136
        //    33: iconst_0       
        //    34: istore_3        /* count$iv */
        //    35: aload_1         /* $this$count$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          4
        //    43: aload           4
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            135
        //    53: aload           4
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv
        //    62: aload           element$iv
        //    64: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-count-RealConnectionPool$idleConnectionCount$1
        //    72: aload           it
        //    74: ldc             "it"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: aload           it
        //    81: astore          8
        //    83: aload           8
        //    85: monitorenter   
        //    86: nop            
        //    87: iconst_0       
        //    88: istore          $i$a$-synchronized-RealConnectionPool$idleConnectionCount$1$1
        //    90: aload           it
        //    92: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.getCalls:()Ljava/util/List;
        //    95: invokeinterface java/util/List.isEmpty:()Z
        //   100: istore          null
        //   102: aload           8
        //   104: monitorexit    
        //   105: iload           9
        //   107: goto            118
        //   110: astore          9
        //   112: aload           8
        //   114: monitorexit    
        //   115: aload           9
        //   117: athrow         
        //   118: nop            
        //   119: ifeq            43
        //   122: iinc            count$iv, 1
        //   125: iload_3         /* count$iv */
        //   126: ifge            43
        //   129: invokestatic    kotlin/collections/CollectionsKt.throwCountOverflow:()V
        //   132: goto            43
        //   135: iload_3         /* count$iv */
        //   136: ireturn        
        //    StackMapTable: 00 06 FD 00 21 07 00 A2 01 FD 00 09 01 07 00 AE FF 00 42 00 09 07 00 02 07 00 A2 01 01 07 00 AE 07 00 04 07 00 B7 01 07 00 B7 00 01 07 00 C5 FF 00 07 00 0A 07 00 02 07 00 A2 01 01 07 00 AE 07 00 04 07 00 B7 01 07 00 B7 01 00 01 01 FF 00 10 00 05 07 00 02 07 00 A2 01 01 07 00 AE 00 00 FF 00 00 00 03 07 00 02 07 00 A2 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  86     102    110    118    Any
        //  110    112    110    118    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    public final int connectionCount() {
        return this.connections.size();
    }
    
    public final boolean callAcquirePooledConnection(@NotNull final Address address, @NotNull final RealCall call, @Nullable final List<Route> routes, final boolean requireMultiplexed) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        for (final RealConnection connection : this.connections) {
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                final int n = 0;
                if ((!requireMultiplexed || connection.isMultiplexed$okhttp()) && connection.isEligible$okhttp(address, routes)) {
                    call.acquireConnectionNoEvents(connection);
                    return true;
                }
                final Unit instance = Unit.INSTANCE;
                continue;
            }
            break;
        }
        return false;
    }
    
    public final void put(@NotNull final RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        final Object $this$assertThreadHoldsLock$iv = connection;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        this.connections.add(connection);
        TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, null);
    }
    
    public final boolean connectionBecameIdle(@NotNull final RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        final Object $this$assertThreadHoldsLock$iv = connection;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        boolean b;
        if (connection.getNoNewExchanges() || this.maxIdleConnections == 0) {
            connection.setNoNewExchanges(true);
            this.connections.remove(connection);
            if (this.connections.isEmpty()) {
                this.cleanupQueue.cancelAll();
            }
            b = true;
        }
        else {
            TaskQueue.schedule$default(this.cleanupQueue, (Task)this.cleanupTask, 0L, 2, null);
            b = false;
        }
        return b;
    }
    
    public final void evictAll() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool.connections:Ljava/util/concurrent/ConcurrentLinkedQueue;
        //     4: invokevirtual   java/util/concurrent/ConcurrentLinkedQueue.iterator:()Ljava/util/Iterator;
        //     7: dup            
        //     8: ldc_w           "connections.iterator()"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: astore_1        /* i */
        //    15: aload_1         /* i */
        //    16: invokeinterface java/util/Iterator.hasNext:()Z
        //    21: ifeq            115
        //    24: aload_1         /* i */
        //    25: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    30: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;
        //    33: astore_2        /* connection */
        //    34: aload_2         /* connection */
        //    35: ldc             "connection"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: aload_2         /* connection */
        //    41: astore          4
        //    43: aload           4
        //    45: monitorenter   
        //    46: nop            
        //    47: iconst_0       
        //    48: istore          $i$a$-synchronized-RealConnectionPool$evictAll$socketToClose$1
        //    50: aload_2         /* connection */
        //    51: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.getCalls:()Ljava/util/List;
        //    54: invokeinterface java/util/List.isEmpty:()Z
        //    59: ifeq            80
        //    62: aload_1         /* i */
        //    63: invokeinterface java/util/Iterator.remove:()V
        //    68: aload_2         /* connection */
        //    69: iconst_1       
        //    70: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.setNoNewExchanges:(Z)V
        //    73: aload_2         /* connection */
        //    74: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.socket:()Ljava/net/Socket;
        //    77: goto            81
        //    80: aconst_null    
        //    81: astore          null
        //    83: aload           4
        //    85: monitorexit    
        //    86: aload           5
        //    88: goto            99
        //    91: astore          5
        //    93: aload           4
        //    95: monitorexit    
        //    96: aload           5
        //    98: athrow         
        //    99: astore_3        /* socketToClose */
        //   100: aload_3         /* socketToClose */
        //   101: dup            
        //   102: ifnull          111
        //   105: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/net/Socket;)V
        //   108: goto            15
        //   111: pop            
        //   112: goto            15
        //   115: aload_0         /* this */
        //   116: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool.connections:Ljava/util/concurrent/ConcurrentLinkedQueue;
        //   119: invokevirtual   java/util/concurrent/ConcurrentLinkedQueue.isEmpty:()Z
        //   122: ifeq            132
        //   125: aload_0         /* this */
        //   126: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool.cleanupQueue:Lru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue;
        //   129: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/concurrent/TaskQueue.cancelAll:()V
        //   132: return         
        //    StackMapTable: 00 08 FC 00 0F 07 00 AE FF 00 40 00 06 07 00 02 07 00 AE 07 00 B7 00 07 00 B7 01 00 00 40 07 01 34 FF 00 09 00 05 07 00 02 07 00 AE 07 00 B7 00 07 00 B7 00 01 07 00 C5 FF 00 07 00 06 07 00 02 07 00 AE 07 00 B7 00 07 00 B7 07 01 34 00 01 07 01 34 FF 00 0B 00 06 07 00 02 07 00 AE 07 00 B7 07 01 34 07 00 B7 07 01 34 00 01 07 01 34 FF 00 03 00 02 07 00 02 07 00 AE 00 00 10
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  46     83     91     99     Any
        //  91     93     91     99     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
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
    
    public final long cleanup(final long now) {
        int inUseConnectionCount = 0;
        int idleConnectionCount = 0;
        Object longestIdleConnection = null;
        long longestIdleDurationNs = 0L;
        longestIdleDurationNs = Long.MIN_VALUE;
        for (final RealConnection connection : this.connections) {
            Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                final int n = 0;
                if (this.pruneAndGetAllocationCount(connection, now) > 0) {
                    final int i = inUseConnectionCount;
                    inUseConnectionCount = i + 1;
                    i;
                }
                else {
                    ++idleConnectionCount;
                    final long idleDurationNs = now - connection.getIdleAtNs$okhttp();
                    if (idleDurationNs > longestIdleDurationNs) {
                        longestIdleDurationNs = idleDurationNs;
                        longestIdleConnection = connection;
                    }
                    final Unit instance = Unit.INSTANCE;
                }
                continue;
            }
            break;
        }
        if (longestIdleDurationNs >= this.keepAliveDurationNs || idleConnectionCount > this.maxIdleConnections) {
            final Object object = longestIdleConnection;
            Intrinsics.checkNotNull(object);
            final RealConnection connection2 = (RealConnection)object;
            synchronized (connection2) {
                final int n2 = 0;
                if (!connection2.getCalls().isEmpty()) {
                    return 0L;
                }
                if (connection2.getIdleAtNs$okhttp() + longestIdleDurationNs != now) {
                    return 0L;
                }
                connection2.setNoNewExchanges(true);
                this.connections.remove(longestIdleConnection);
            }
            Util.closeQuietly(connection2.socket());
            if (this.connections.isEmpty()) {
                this.cleanupQueue.cancelAll();
            }
            return 0L;
        }
        if (idleConnectionCount > 0) {
            return this.keepAliveDurationNs - longestIdleDurationNs;
        }
        if (inUseConnectionCount > 0) {
            return this.keepAliveDurationNs;
        }
        return -1L;
    }
    
    private final int pruneAndGetAllocationCount(final RealConnection connection, final long now) {
        final Object $this$assertThreadHoldsLock$iv = connection;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        final List references = connection.getCalls();
        int i = 0;
        while (i < references.size()) {
            final Reference reference = references.get(i);
            if (reference.get() != null) {
                ++i;
            }
            else {
                Intrinsics.checkNotNull(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                final RealCall.CallReference callReference = (RealCall.CallReference)reference;
                final String message = "A connection to " + connection.route().address().url() + " was leaked. Did you forget to close a response body?";
                Platform.Companion.get().logCloseableLeak(message, callReference.getCallStackTrace());
                references.remove(i);
                connection.setNoNewExchanges(true);
                if (references.isEmpty()) {
                    connection.setIdleAtNs$okhttp(now - this.keepAliveDurationNs);
                    return 0;
                }
                continue;
            }
        }
        return references.size();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool$Companion;", "", "()V", "get", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionPool;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final RealConnectionPool get(@NotNull final ConnectionPool connectionPool) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            return connectionPool.getDelegate$okhttp();
        }
    }
}
