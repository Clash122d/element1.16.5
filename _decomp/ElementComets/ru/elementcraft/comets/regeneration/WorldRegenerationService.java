// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.regeneration;

import ru.elementcraft.commons.universal.timer.TimerRunnable;
import org.bukkit.ChatColor;
import kotlin.collections.CollectionsKt;
import java.util.Collection;
import ru.elementcraft.commons.universal.ExtensionsKt;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.ObjectSetFactory;
import java.util.TimerTask;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Set;
import java.util.Timer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u001e
                                                   \u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\fJ\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u0018J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/comets/regeneration/WorldRegenerationService;", "", "logger", "Lorg/slf4j/Logger;", "timer", "Ljava/util/Timer;", "objectSetFactory", "Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/ObjectSetFactory;", "<init>", "(Lorg/slf4j/Logger;Ljava/util/Timer;Lio/github/blackbaroness/fastutilextender/common/set/factory/ObjectSetFactory;)V", "queue", "", "Lru/elementcraft/comets/regeneration/RegenerationTarget;", "queueLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "tickTask", "Ljava/util/TimerTask;", "cleanupTask", "enable", "", "disable", "regenerateForcefully", "registerTask", "regenerationTarget", "", "createTickTask", "createCleanupTask", "log", "message", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        WorldRegenerationService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WorldRegenerationService.kt
                        ru/elementcraft/comets/regeneration/WorldRegenerationService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,99:1
                        774#2:100
                        865#2,2:101
                        1863#2,2:103
                        774#2:105
                        865#2,2:106
                        774#2:108
                        865#2,2:109
                        1863#2,2:111
                        774#2:113
                        865#2,2:114
                        1863#2,2:116
                        *S KotlinDebug
                        *F
                        + 1 WorldRegenerationService.kt
                        ru/elementcraft/comets/regeneration/WorldRegenerationService
                        *L
                        41#1:100
                        41#1:101,2
                        41#1:103,2
                        71#1:105
                        71#1:106,2
                        72#1:108
                        72#1:109,2
                        73#1:111,2
                        86#1:113
                        86#1:114,2
                        86#1:116,2
                        *E
                        """ })
public final class WorldRegenerationService
{
    @NotNull
    private final Logger logger;
    @NotNull
    private final Timer timer;
    @NotNull
    private final Set<RegenerationTarget> queue;
    @NotNull
    private final ReentrantReadWriteLock queueLock;
    @NotNull
    private final TimerTask tickTask;
    @NotNull
    private final TimerTask cleanupTask;
    
    @Inject
    public WorldRegenerationService(@NotNull final Logger logger, @NotNull final Timer timer, @NotNull final ObjectSetFactory objectSetFactory) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)timer, "timer");
        Intrinsics.checkNotNullParameter((Object)objectSetFactory, "objectSetFactory");
        this.logger = logger;
        this.timer = timer;
        final ObjectSet build = objectSetFactory.builder().build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        this.queue = (Set<RegenerationTarget>)build;
        this.queueLock = new ReentrantReadWriteLock();
        this.tickTask = this.createTickTask();
        this.cleanupTask = this.createCleanupTask();
    }
    
    public final void enable() {
        final Timer timer = this.timer;
        final TimerTask tickTask = this.tickTask;
        final Duration duration = null;
        final Duration ofSeconds = Duration.ofSeconds(20L);
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "ofSeconds(...)");
        ExtensionsKt.schedule$default(timer, tickTask, duration, ofSeconds, 2, (Object)null);
        final Timer timer2 = this.timer;
        final TimerTask cleanupTask = this.cleanupTask;
        final Duration duration2 = null;
        final Duration ofSeconds2 = Duration.ofSeconds(10L);
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds2, "ofSeconds(...)");
        ExtensionsKt.schedule$default(timer2, cleanupTask, duration2, ofSeconds2, 2, (Object)null);
    }
    
    public final void disable() {
        this.tickTask.cancel();
        this.cleanupTask.cancel();
        this.regenerateForcefully();
    }
    
    public final void regenerateForcefully() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     4: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //     7: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    10: nop            
        //    11: aload_0         /* this */
        //    12: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queue:Ljava/util/Set;
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_1        /* $this$filter$iv */
        //    19: iconst_0       
        //    20: istore_2        /* $i$f$filter */
        //    21: aload_1         /* $this$filter$iv */
        //    22: astore_3       
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: invokespecial   java/util/ArrayList.<init>:()V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$filterTo
        //    38: aload_3         /* $this$filterTo$iv$iv */
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          6
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            107
        //    56: aload           6
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          element$iv$iv
        //    65: aload           element$iv$iv
        //    67: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //    70: astore          it
        //    72: iconst_0       
        //    73: istore          $i$a$-filter-WorldRegenerationService$regenerateForcefully$1
        //    75: aload           it
        //    77: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.getState:()Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    80: getstatic       ru/elementcraft/comets/regeneration/RegenerationTarget$State.FINISHED:Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    83: if_acmpeq       90
        //    86: iconst_1       
        //    87: goto            91
        //    90: iconst_0       
        //    91: ifeq            46
        //    94: aload           destination$iv$iv
        //    96: aload           element$iv$iv
        //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   103: pop            
        //   104: goto            46
        //   107: aload           destination$iv$iv
        //   109: checkcast       Ljava/util/List;
        //   112: nop            
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: astore_1       
        //   117: nop            
        //   118: iconst_0       
        //   119: istore_2        /* $i$f$forEach */
        //   120: aload_1         /* $this$forEach$iv */
        //   121: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   126: astore_3       
        //   127: aload_3        
        //   128: invokeinterface java/util/Iterator.hasNext:()Z
        //   133: ifeq            184
        //   136: aload_3        
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: astore          element$iv
        //   144: aload           element$iv
        //   146: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //   149: astore          it
        //   151: iconst_0       
        //   152: istore          $i$a$-forEach-WorldRegenerationService$regenerateForcefully$2
        //   154: aload_0         /* this */
        //   155: getstatic       org/bukkit/ChatColor.RED:Lorg/bukkit/ChatColor;
        //   158: getstatic       org/bukkit/ChatColor.RESET:Lorg/bukkit/ChatColor;
        //   161: aload           it
        //   163: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.targetArea:()Lru/elementcraft/commons/paper/area/Area;
        //   166: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Lorg/bukkit/ChatColor;Lorg/bukkit/ChatColor;Lru/elementcraft/commons/paper/area/Area;)Ljava/lang/String;
        //   171: invokespecial   ru/elementcraft/comets/regeneration/WorldRegenerationService.log:(Ljava/lang/Object;)V
        //   174: aload           it
        //   176: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.finishNow:()V
        //   179: nop            
        //   180: nop            
        //   181: goto            127
        //   184: nop            
        //   185: aload_0         /* this */
        //   186: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   189: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   192: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   195: goto            211
        //   198: astore_1       
        //   199: aload_0         /* this */
        //   200: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   203: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   206: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   209: aload_1        
        //   210: athrow         
        //   211: return         
        //    StackMapTable: 00 08 FF 00 2E 00 07 07 00 02 07 00 96 01 07 00 96 07 00 9B 01 07 00 A1 00 00 FE 00 2B 07 00 04 07 00 3B 01 40 01 F8 00 0F FF 00 13 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00 38 FF 00 0D 00 01 07 00 02 00 01 07 00 DA FF 00 0C 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  10     185    198    211    Any
        //  198    199    198    211    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    public final void registerTask(@NotNull final RegenerationTarget regenerationTarget) {
        Intrinsics.checkNotNullParameter((Object)regenerationTarget, "regenerationTarget");
        this.queueLock.writeLock().lock();
        try {
            this.queue.add(regenerationTarget);
        }
        finally {
            this.queueLock.writeLock().unlock();
        }
    }
    
    @NotNull
    public final Collection<RegenerationTarget> queue() {
        this.queueLock.readLock().lock();
        try {
            return CollectionsKt.toHashSet((Iterable)this.queue);
        }
        finally {
            this.queueLock.readLock().unlock();
        }
    }
    
    private final TimerTask createTickTask() {
        return ((TimerRunnable)WorldRegenerationService::createTickTask$lambda$5).wrap();
    }
    
    private final TimerTask createCleanupTask() {
        return ((TimerRunnable)WorldRegenerationService::createCleanupTask$lambda$8).wrap();
    }
    
    private final void log(final Object message) {
        this.logger.info(ChatColor.YELLOW + "[Regeneration]" + ChatColor.RESET + " " + message);
    }
    
    private static final void createTickTask$lambda$5(final WorldRegenerationService this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     4: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //     7: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    10: nop            
        //    11: aload_0         /* this$0 */
        //    12: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queue:Ljava/util/Set;
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_1        /* $this$filter$iv */
        //    19: iconst_0       
        //    20: istore_2        /* $i$f$filter */
        //    21: aload_1         /* $this$filter$iv */
        //    22: astore_3       
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: invokespecial   java/util/ArrayList.<init>:()V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$filterTo
        //    38: aload_3         /* $this$filterTo$iv$iv */
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          6
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            107
        //    56: aload           6
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          element$iv$iv
        //    65: aload           element$iv$iv
        //    67: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //    70: astore          it
        //    72: iconst_0       
        //    73: istore          $i$a$-filter-WorldRegenerationService$createTickTask$1$1
        //    75: aload           it
        //    77: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.getState:()Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    80: getstatic       ru/elementcraft/comets/regeneration/RegenerationTarget$State.IDLE:Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    83: if_acmpne       90
        //    86: iconst_1       
        //    87: goto            91
        //    90: iconst_0       
        //    91: ifeq            46
        //    94: aload           destination$iv$iv
        //    96: aload           element$iv$iv
        //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   103: pop            
        //   104: goto            46
        //   107: aload           destination$iv$iv
        //   109: checkcast       Ljava/util/List;
        //   112: nop            
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: astore_1       
        //   117: nop            
        //   118: iconst_0       
        //   119: istore_2        /* $i$f$filter */
        //   120: aload_1         /* $this$filter$iv */
        //   121: astore_3       
        //   122: new             Ljava/util/ArrayList;
        //   125: dup            
        //   126: invokespecial   java/util/ArrayList.<init>:()V
        //   129: checkcast       Ljava/util/Collection;
        //   132: astore          destination$iv$iv
        //   134: iconst_0       
        //   135: istore          $i$f$filterTo
        //   137: aload_3         /* $this$filterTo$iv$iv */
        //   138: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   143: astore          6
        //   145: aload           6
        //   147: invokeinterface java/util/Iterator.hasNext:()Z
        //   152: ifeq            206
        //   155: aload           6
        //   157: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   162: astore          element$iv$iv
        //   164: aload           element$iv$iv
        //   166: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //   169: astore          it
        //   171: iconst_0       
        //   172: istore          $i$a$-filter-WorldRegenerationService$createTickTask$1$2
        //   174: aload           it
        //   176: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.nonPlayerArea:()Lru/elementcraft/commons/paper/area/Area;
        //   179: invokevirtual   ru/elementcraft/commons/paper/area/Area.playersInside:()Ljava/util/stream/Stream;
        //   182: invokeinterface java/util/stream/Stream.findAny:()Ljava/util/Optional;
        //   187: invokevirtual   java/util/Optional.isEmpty:()Z
        //   190: ifeq            145
        //   193: aload           destination$iv$iv
        //   195: aload           element$iv$iv
        //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: goto            145
        //   206: aload           destination$iv$iv
        //   208: checkcast       Ljava/util/List;
        //   211: nop            
        //   212: checkcast       Ljava/lang/Iterable;
        //   215: astore_1       
        //   216: nop            
        //   217: iconst_0       
        //   218: istore_2        /* $i$f$forEach */
        //   219: aload_1         /* $this$forEach$iv */
        //   220: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   225: astore_3       
        //   226: aload_3        
        //   227: invokeinterface java/util/Iterator.hasNext:()Z
        //   232: ifeq            280
        //   235: aload_3        
        //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   241: astore          element$iv
        //   243: aload           element$iv
        //   245: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //   248: astore          it
        //   250: iconst_0       
        //   251: istore          $i$a$-forEach-WorldRegenerationService$createTickTask$1$3
        //   253: aload           it
        //   255: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.startRegenerationIfNotStarted:()Z
        //   258: ifeq            275
        //   261: aload_0         /* this$0 */
        //   262: aload           it
        //   264: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.targetArea:()Lru/elementcraft/commons/paper/area/Area;
        //   267: invokedynamic   BootstrapMethod #4, makeConcatWithConstants:(Lru/elementcraft/commons/paper/area/Area;)Ljava/lang/String;
        //   272: invokespecial   ru/elementcraft/comets/regeneration/WorldRegenerationService.log:(Ljava/lang/Object;)V
        //   275: nop            
        //   276: nop            
        //   277: goto            226
        //   280: nop            
        //   281: aload_0         /* this$0 */
        //   282: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   285: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   288: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   291: goto            307
        //   294: astore_1       
        //   295: aload_0         /* this$0 */
        //   296: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   299: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   302: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   305: aload_1        
        //   306: athrow         
        //   307: return         
        //    MethodParameters:
        //  Name    Flags      
        //  ------  ---------
        //  this$0  SYNTHETIC
        //    StackMapTable: 00 0B FF 00 2E 00 07 07 00 02 07 00 96 01 07 00 96 07 00 9B 01 07 00 A1 00 00 FE 00 2B 07 00 04 07 00 3B 01 40 01 F8 00 0F 25 3C FF 00 13 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00 FD 00 30 07 00 3B 01 F9 00 04 FF 00 0D 00 01 07 00 02 00 01 07 00 DA FF 00 0C 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  10     281    294    307    Any
        //  294    295    294    307    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    private static final void createCleanupTask$lambda$8(final WorldRegenerationService this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     4: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //     7: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //    10: nop            
        //    11: aload_0         /* this$0 */
        //    12: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queue:Ljava/util/Set;
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_1        /* $this$filter$iv */
        //    19: iconst_0       
        //    20: istore_2        /* $i$f$filter */
        //    21: aload_1         /* $this$filter$iv */
        //    22: astore_3       
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: invokespecial   java/util/ArrayList.<init>:()V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$filterTo
        //    38: aload_3         /* $this$filterTo$iv$iv */
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          6
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            107
        //    56: aload           6
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          element$iv$iv
        //    65: aload           element$iv$iv
        //    67: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //    70: astore          it
        //    72: iconst_0       
        //    73: istore          $i$a$-filter-WorldRegenerationService$createCleanupTask$1$1
        //    75: aload           it
        //    77: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.getState:()Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    80: getstatic       ru/elementcraft/comets/regeneration/RegenerationTarget$State.FINISHED:Lru/elementcraft/comets/regeneration/RegenerationTarget$State;
        //    83: if_acmpne       90
        //    86: iconst_1       
        //    87: goto            91
        //    90: iconst_0       
        //    91: ifeq            46
        //    94: aload           destination$iv$iv
        //    96: aload           element$iv$iv
        //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   103: pop            
        //   104: goto            46
        //   107: aload           destination$iv$iv
        //   109: checkcast       Ljava/util/List;
        //   112: nop            
        //   113: checkcast       Ljava/lang/Iterable;
        //   116: astore_1       
        //   117: nop            
        //   118: iconst_0       
        //   119: istore_2        /* $i$f$forEach */
        //   120: aload_1         /* $this$forEach$iv */
        //   121: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   126: astore_3       
        //   127: aload_3        
        //   128: invokeinterface java/util/Iterator.hasNext:()Z
        //   133: ifeq            185
        //   136: aload_3        
        //   137: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   142: astore          element$iv
        //   144: aload           element$iv
        //   146: checkcast       Lru/elementcraft/comets/regeneration/RegenerationTarget;
        //   149: astore          it
        //   151: iconst_0       
        //   152: istore          $i$a$-forEach-WorldRegenerationService$createCleanupTask$1$2
        //   154: aload_0         /* this$0 */
        //   155: aload           it
        //   157: invokevirtual   ru/elementcraft/comets/regeneration/RegenerationTarget.targetArea:()Lru/elementcraft/commons/paper/area/Area;
        //   160: invokedynamic   BootstrapMethod #5, makeConcatWithConstants:(Lru/elementcraft/commons/paper/area/Area;)Ljava/lang/String;
        //   165: invokespecial   ru/elementcraft/comets/regeneration/WorldRegenerationService.log:(Ljava/lang/Object;)V
        //   168: aload_0         /* this$0 */
        //   169: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queue:Ljava/util/Set;
        //   172: aload           it
        //   174: invokeinterface java/util/Set.remove:(Ljava/lang/Object;)Z
        //   179: pop            
        //   180: nop            
        //   181: nop            
        //   182: goto            127
        //   185: nop            
        //   186: aload_0         /* this$0 */
        //   187: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   190: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   193: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   196: goto            212
        //   199: astore_1       
        //   200: aload_0         /* this$0 */
        //   201: getfield        ru/elementcraft/comets/regeneration/WorldRegenerationService.queueLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   204: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   207: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   210: aload_1        
        //   211: athrow         
        //   212: return         
        //    MethodParameters:
        //  Name    Flags      
        //  ------  ---------
        //  this$0  SYNTHETIC
        //    StackMapTable: 00 08 FF 00 2E 00 07 07 00 02 07 00 96 01 07 00 96 07 00 9B 01 07 00 A1 00 00 FE 00 2B 07 00 04 07 00 3B 01 40 01 F8 00 0F FF 00 13 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00 39 FF 00 0D 00 01 07 00 02 00 01 07 00 DA FF 00 0C 00 05 07 00 02 07 00 96 01 07 00 A1 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  10     186    199    212    Any
        //  199    200    199    212    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
}
