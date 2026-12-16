// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import java.util.List;
import java.util.Iterator;
import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import me.lucko.helper.terminable.composite.CompositeClosingException;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Throwables;
import me.lucko.helper.terminable.Terminable;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.Schedulers;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import java.util.concurrent.locks.Lock;
import kotlin.collections.ArrayDeque;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import me.lucko.helper.terminable.composite.CompositeTerminable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000N
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00012\u000e\u0010\u0010\u001a
                                                   \u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;", "Lme/lucko/helper/terminable/composite/CompositeTerminable;", "logger", "Lorg/slf4j/Logger;", "cleanupPeriod", "Lkotlin/time/Duration;", "<init>", "(Lorg/slf4j/Logger;Lkotlin/time/Duration;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "closeables", "Lkotlin/collections/ArrayDeque;", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;", "lock", "Ljava/util/concurrent/locks/Lock;", "closed", "", "with", "closeable", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "close", "", "closeAndReportException", "cleanup", "isClosed", "doClose", "", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError;", "CloseableWrapper", "RegisteredTerminable", "CaughtError", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        SmartLifoCompositeTerminable.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SmartLifoCompositeTerminable.kt
                        ru/elementcraft/commons/paper/SmartLifoCompositeTerminable
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        *L
                        1#1,146:1
                        1#2:147
                        1557#3:148
                        1628#3,3:149
                        1368#3:152
                        1454#3,5:153
                        1317#4,2:158
                        *S KotlinDebug
                        *F
                        + 1 SmartLifoCompositeTerminable.kt
                        ru/elementcraft/commons/paper/SmartLifoCompositeTerminable
                        *L
                        55#1:148
                        55#1:149,3
                        62#1:152
                        62#1:153,5
                        85#1:158,2
                        *E
                        """ })
public final class SmartLifoCompositeTerminable implements CompositeTerminable
{
    @NotNull
    private final Logger logger;
    @NotNull
    private final ArrayDeque<RegisteredTerminable> closeables;
    @NotNull
    private final Lock lock;
    private boolean closed;
    
    private SmartLifoCompositeTerminable(final Logger logger, final Duration cleanupPeriod) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        this.closeables = new ArrayDeque<RegisteredTerminable>(1000);
        this.lock = new ReentrantLock();
        if (cleanupPeriod != null) {
            Schedulers.builder().async().every(ExtensionsKt.toTicks-LRDsOJo(cleanupPeriod.unbox-impl())).run(SmartLifoCompositeTerminable::_init_$lambda$0).bindWith((TerminableConsumer)this);
        }
    }
    
    @NotNull
    public CompositeTerminable with(@Nullable final AutoCloseable closeable) {
        if (closeable == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                this.logger.warn("Someone trying to register terminable to the closed composite! Stacktrace: ", (Throwable)new Exception());
                return (CompositeTerminable)this;
            }
            final Terminable normalizedCloseable = (closeable instanceof Terminable) ? closeable : ((Terminable)new CloseableWrapper(closeable));
            final ArrayDeque<RegisteredTerminable> closeables = this.closeables;
            final Terminable terminable = normalizedCloseable;
            final String stackTraceAsString = Throwables.getStackTraceAsString(new Throwable());
            Intrinsics.checkNotNullExpressionValue(stackTraceAsString, "getStackTraceAsString(...)");
            closeables.addLast(new RegisteredTerminable(terminable, stackTraceAsString));
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        return (CompositeTerminable)this;
    }
    
    public void close() throws CompositeClosingException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable.doClose:()Ljava/util/List;
        //     4: astore_2       
        //     5: aload_2        
        //     6: astore_3        /* it */
        //     7: iconst_0       
        //     8: istore          $i$a$-takeIf-SmartLifoCompositeTerminable$close$1
        //    10: aload_3         /* it */
        //    11: checkcast       Ljava/util/Collection;
        //    14: invokeinterface java/util/Collection.isEmpty:()Z
        //    19: ifne            26
        //    22: iconst_1       
        //    23: goto            27
        //    26: iconst_0       
        //    27: nop            
        //    28: ifeq            35
        //    31: aload_2        
        //    32: goto            36
        //    35: aconst_null    
        //    36: astore_1       
        //    37: aload_1        
        //    38: ifnull          158
        //    41: aload_1        
        //    42: astore_3        /* $this$close_u24lambda_u244 */
        //    43: iconst_0       
        //    44: istore          $i$a$-run-SmartLifoCompositeTerminable$close$2
        //    46: aload_3         /* $this$close_u24lambda_u244 */
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$map$iv
        //    52: iconst_0       
        //    53: istore          $i$f$map
        //    55: aload           $this$map$iv
        //    57: astore          7
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: aload           $this$map$iv
        //    65: bipush          10
        //    67: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    70: invokespecial   java/util/ArrayList.<init>:(I)V
        //    73: checkcast       Ljava/util/Collection;
        //    76: astore          destination$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$mapTo
        //    81: aload           $this$mapTo$iv$iv
        //    83: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    88: astore          10
        //    90: aload           10
        //    92: invokeinterface java/util/Iterator.hasNext:()Z
        //    97: ifeq            140
        //   100: aload           10
        //   102: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   107: astore          item$iv$iv
        //   109: aload           destination$iv$iv
        //   111: aload           item$iv$iv
        //   113: checkcast       Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError;
        //   116: astore          12
        //   118: astore          13
        //   120: iconst_0       
        //   121: istore          $i$a$-map-SmartLifoCompositeTerminable$close$2$1
        //   123: aload           it
        //   125: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError.getException:()Ljava/lang/Throwable;
        //   128: aload           13
        //   130: swap           
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            90
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: nop            
        //   146: astore          15
        //   148: new             Lme/lucko/helper/terminable/composite/CompositeClosingException;
        //   151: dup            
        //   152: aload           15
        //   154: invokespecial   me/lucko/helper/terminable/composite/CompositeClosingException.<init>:(Ljava/util/List;)V
        //   157: athrow         
        //   158: return         
        //    Exceptions:
        //  throws me.lucko.helper.terminable.composite.CompositeClosingException
        //    StackMapTable: 00 07 FF 00 1A 00 05 07 00 02 00 07 00 E9 07 00 E9 01 00 00 40 01 07 40 07 00 E9 FF 00 35 00 0B 07 00 02 07 00 E9 07 00 E9 07 00 E9 01 07 00 EB 01 07 00 EB 07 00 E3 01 07 00 FA 00 00 31 FF 00 11 00 05 07 00 02 07 00 E9 07 00 E9 07 00 E9 01 00 00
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
    
    public void closeAndReportException() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable.doClose:()Ljava/util/List;
        //     4: astore_1        /* errors */
        //     5: aload_1         /* errors */
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_3        /* $this$flatMap$iv */
        //    10: iconst_0       
        //    11: istore          $i$f$flatMap
        //    13: aload_3         /* $this$flatMap$iv */
        //    14: astore          5
        //    16: new             Ljava/util/ArrayList;
        //    19: dup            
        //    20: invokespecial   java/util/ArrayList.<init>:()V
        //    23: checkcast       Ljava/util/Collection;
        //    26: astore          destination$iv$iv
        //    28: iconst_0       
        //    29: istore          $i$f$flatMapTo
        //    31: aload           $this$flatMapTo$iv$iv
        //    33: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    38: astore          8
        //    40: aload           8
        //    42: invokeinterface java/util/Iterator.hasNext:()Z
        //    47: ifeq            200
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    57: astore          element$iv$iv
        //    59: aload           element$iv$iv
        //    61: checkcast       Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError;
        //    64: astore          it
        //    66: iconst_0       
        //    67: istore          $i$a$-flatMap-SmartLifoCompositeTerminable$closeAndReportException$lines$1
        //    69: bipush          9
        //    71: anewarray       Ljava/lang/String;
        //    74: astore          12
        //    76: aload           12
        //    78: iconst_0       
        //    79: ldc_w           ""
        //    82: aastore        
        //    83: aload           12
        //    85: iconst_1       
        //    86: ldc_w           "-"
        //    89: checkcast       Ljava/lang/CharSequence;
        //    92: bipush          90
        //    94: invokestatic    kotlin/text/StringsKt.repeat:(Ljava/lang/CharSequence;I)Ljava/lang/String;
        //    97: aastore        
        //    98: aload           12
        //   100: iconst_2       
        //   101: aload           it
        //   103: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError.getTerminable:()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;
        //   106: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable.originalClass:()Lkotlin/reflect/KClass;
        //   109: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Lkotlin/reflect/KClass;)Ljava/lang/String;
        //   114: aastore        
        //   115: aload           12
        //   117: iconst_3       
        //   118: ldc_w           "Error:"
        //   121: aastore        
        //   122: aload           12
        //   124: iconst_4       
        //   125: aload           it
        //   127: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError.getException:()Ljava/lang/Throwable;
        //   130: invokestatic    ru/elementcraft/commons/__libraries__/com/google/common/base/Throwables.getStackTraceAsString:(Ljava/lang/Throwable;)Ljava/lang/String;
        //   133: aastore        
        //   134: aload           12
        //   136: iconst_5       
        //   137: ldc_w           "***** Creation stacktrace:"
        //   140: aastore        
        //   141: aload           12
        //   143: bipush          6
        //   145: aload           it
        //   147: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError.getTerminable:()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;
        //   150: invokevirtual   ru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable.getCreationStackTrace:()Ljava/lang/String;
        //   153: aastore        
        //   154: aload           12
        //   156: bipush          7
        //   158: ldc_w           "-"
        //   161: checkcast       Ljava/lang/CharSequence;
        //   164: bipush          90
        //   166: invokestatic    kotlin/text/StringsKt.repeat:(Ljava/lang/CharSequence;I)Ljava/lang/String;
        //   169: aastore        
        //   170: aload           12
        //   172: bipush          8
        //   174: ldc_w           ""
        //   177: aastore        
        //   178: aload           12
        //   180: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   183: checkcast       Ljava/lang/Iterable;
        //   186: nop            
        //   187: astore          list$iv$iv
        //   189: aload           destination$iv$iv
        //   191: aload           list$iv$iv
        //   193: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   196: pop            
        //   197: goto            40
        //   200: aload           destination$iv$iv
        //   202: checkcast       Ljava/util/List;
        //   205: nop            
        //   206: checkcast       Ljava/util/Collection;
        //   209: invokestatic    kotlin/collections/CollectionsKt.toMutableList:(Ljava/util/Collection;)Ljava/util/List;
        //   212: astore_2        /* lines */
        //   213: aload_2         /* lines */
        //   214: checkcast       Ljava/util/Collection;
        //   217: invokeinterface java/util/Collection.isEmpty:()Z
        //   222: ifne            229
        //   225: iconst_1       
        //   226: goto            230
        //   229: iconst_0       
        //   230: ifeq            280
        //   233: aload_2         /* lines */
        //   234: iconst_0       
        //   235: ldc_w           "Errors caught while closing composite!"
        //   238: invokeinterface java/util/List.add:(ILjava/lang/Object;)V
        //   243: aload_0         /* this */
        //   244: getfield        ru/elementcraft/commons/paper/SmartLifoCompositeTerminable.logger:Lorg/slf4j/Logger;
        //   247: aload_2         /* lines */
        //   248: checkcast       Ljava/lang/Iterable;
        //   251: invokestatic    java/lang/System.lineSeparator:()Ljava/lang/String;
        //   254: dup            
        //   255: ldc_w           "lineSeparator(...)"
        //   258: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   261: checkcast       Ljava/lang/CharSequence;
        //   264: aconst_null    
        //   265: aconst_null    
        //   266: iconst_0       
        //   267: aconst_null    
        //   268: aconst_null    
        //   269: bipush          62
        //   271: aconst_null    
        //   272: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   275: invokeinterface org/slf4j/Logger.error:(Ljava/lang/String;)V
        //   280: return         
        //    StackMapTable: 00 05 FF 00 28 00 09 07 00 02 07 00 E9 00 07 00 EB 01 07 00 EB 07 00 E3 01 07 00 FA 00 00 FB 00 9F FF 00 1C 00 09 07 00 02 07 00 E9 07 00 E9 07 00 EB 01 07 00 EB 07 00 E3 01 07 00 FA 00 00 40 01 31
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
    
    public void cleanup() {
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            this.closeables.removeIf(SmartLifoCompositeTerminable::cleanup$lambda$10$lambda$7);
            final Sequence $this$forEach$iv = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)this.closeables), (Function1<? super Object, ?>)SmartLifoCompositeTerminable::cleanup$lambda$10$lambda$8);
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final CompositeTerminable it = (CompositeTerminable)element$iv;
                final int n2 = 0;
                it.cleanup();
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    public boolean isClosed() {
        return this.closed;
    }
    
    private final List<CaughtError> doClose() {
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            if (this.closed) {
                final int n2 = 0;
                throw new IllegalArgumentException("This composite is already closed ".toString());
            }
            this.closed = true;
            final ObjectList<Object> create = FastList.objects.create();
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            final ObjectList caughtErrors = create;
            while (true) {
                final RegisteredTerminable registeredTerminable = this.closeables.removeLastOrNull();
                if (registeredTerminable == null) {
                    break;
                }
                final RegisteredTerminable closeable = registeredTerminable;
                try {
                    if (closeable.getTerminable().isClosed()) {
                        continue;
                    }
                    closeable.getTerminable().close();
                }
                catch (final Throwable throwable) {
                    caughtErrors.add(new CaughtError(throwable, closeable));
                }
            }
            return caughtErrors;
        }
        finally {
            lock.unlock();
        }
    }
    
    private static final void _init_$lambda$0(final SmartLifoCompositeTerminable this$0) {
        this$0.cleanup();
    }
    
    private static final boolean cleanup$lambda$10$lambda$6(final RegisteredTerminable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTerminable().isClosed();
    }
    
    private static final boolean cleanup$lambda$10$lambda$7(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final CompositeTerminable cleanup$lambda$10$lambda$8(final RegisteredTerminable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final Terminable terminable = it.getTerminable();
        return (terminable instanceof CompositeTerminable) ? terminable : null;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012
                                                       \u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020
                                                       H\u0016R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010	\u001a\u00020
                                                       X\u0082\u000e¢\u0006\u0002
                                                       \u0000¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CloseableWrapper;", "Lme/lucko/helper/terminable/Terminable;", "wrapped", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "(Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable;Ljava/lang/AutoCloseable;)V", "getWrapped", "()Ljava/lang/AutoCloseable;", "closed", "", "close", "", "isClosed", "paper" })
    private final class CloseableWrapper implements Terminable
    {
        @NotNull
        private final AutoCloseable wrapped;
        private boolean closed;
        
        public CloseableWrapper(final AutoCloseable wrapped) {
            Intrinsics.checkNotNullParameter(wrapped, "wrapped");
            this.wrapped = wrapped;
        }
        
        @NotNull
        public final AutoCloseable getWrapped() {
            return this.wrapped;
        }
        
        public void close() {
            this.wrapped.close();
            this.closed = true;
        }
        
        public boolean isClosed() {
            return this.closed;
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00008
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0007
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0004
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012
                                                       \b\u0001\u0012\u00060\u000ej\u0002`\u000f0\rJ	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000b¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;", "", "terminable", "Lme/lucko/helper/terminable/Terminable;", "creationStackTrace", "", "<init>", "(Lme/lucko/helper/terminable/Terminable;Ljava/lang/String;)V", "getTerminable", "()Lme/lucko/helper/terminable/Terminable;", "getCreationStackTrace", "()Ljava/lang/String;", "originalClass", "Lkotlin/reflect/KClass;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
    private static final class RegisteredTerminable
    {
        @NotNull
        private final Terminable terminable;
        @NotNull
        private final String creationStackTrace;
        
        public RegisteredTerminable(@NotNull final Terminable terminable, @NotNull final String creationStackTrace) {
            Intrinsics.checkNotNullParameter(terminable, "terminable");
            Intrinsics.checkNotNullParameter(creationStackTrace, "creationStackTrace");
            this.terminable = terminable;
            this.creationStackTrace = creationStackTrace;
        }
        
        @NotNull
        public final Terminable getTerminable() {
            return this.terminable;
        }
        
        @NotNull
        public final String getCreationStackTrace() {
            return this.creationStackTrace;
        }
        
        @NotNull
        public final KClass<? extends AutoCloseable> originalClass() {
            if (this.terminable instanceof final CloseableWrapper closeableWrapper) {
                return Reflection.getOrCreateKotlinClass(closeableWrapper.getWrapped().getClass());
            }
            return Reflection.getOrCreateKotlinClass(this.terminable.getClass());
        }
        
        @NotNull
        public final Terminable component1() {
            return this.terminable;
        }
        
        @NotNull
        public final String component2() {
            return this.creationStackTrace;
        }
        
        @NotNull
        public final RegisteredTerminable copy(@NotNull final Terminable terminable, @NotNull final String creationStackTrace) {
            Intrinsics.checkNotNullParameter(terminable, "terminable");
            Intrinsics.checkNotNullParameter(creationStackTrace, "creationStackTrace");
            return new RegisteredTerminable(terminable, creationStackTrace);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "RegisteredTerminable(terminable=" + this.terminable + ", creationStackTrace=" + this.creationStackTrace;
        }
        
        @Override
        public int hashCode() {
            int result = this.terminable.hashCode();
            result = result * 31 + this.creationStackTrace.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisteredTerminable)) {
                return false;
            }
            final RegisteredTerminable registeredTerminable = (RegisteredTerminable)other;
            return Intrinsics.areEqual(this.terminable, registeredTerminable.terminable) && Intrinsics.areEqual(this.creationStackTrace, registeredTerminable.creationStackTrace);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000,
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u0003
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b
                                                       
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J	\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000b¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$CaughtError;", "", "exception", "", "terminable", "Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;", "<init>", "(Ljava/lang/Throwable;Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;)V", "getException", "()Ljava/lang/Throwable;", "getTerminable", "()Lru/elementcraft/commons/paper/SmartLifoCompositeTerminable$RegisteredTerminable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "paper" })
    private static final class CaughtError
    {
        @NotNull
        private final Throwable exception;
        @NotNull
        private final RegisteredTerminable terminable;
        
        public CaughtError(@NotNull final Throwable exception, @NotNull final RegisteredTerminable terminable) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            Intrinsics.checkNotNullParameter(terminable, "terminable");
            this.exception = exception;
            this.terminable = terminable;
        }
        
        @NotNull
        public final Throwable getException() {
            return this.exception;
        }
        
        @NotNull
        public final RegisteredTerminable getTerminable() {
            return this.terminable;
        }
        
        @NotNull
        public final Throwable component1() {
            return this.exception;
        }
        
        @NotNull
        public final RegisteredTerminable component2() {
            return this.terminable;
        }
        
        @NotNull
        public final CaughtError copy(@NotNull final Throwable exception, @NotNull final RegisteredTerminable terminable) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            Intrinsics.checkNotNullParameter(terminable, "terminable");
            return new CaughtError(exception, terminable);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CaughtError(exception=" + this.exception + ", terminable=" + this.terminable;
        }
        
        @Override
        public int hashCode() {
            int result = this.exception.hashCode();
            result = result * 31 + this.terminable.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CaughtError)) {
                return false;
            }
            final CaughtError caughtError = (CaughtError)other;
            return Intrinsics.areEqual(this.exception, caughtError.exception) && Intrinsics.areEqual(this.terminable, caughtError.terminable);
        }
    }
}
