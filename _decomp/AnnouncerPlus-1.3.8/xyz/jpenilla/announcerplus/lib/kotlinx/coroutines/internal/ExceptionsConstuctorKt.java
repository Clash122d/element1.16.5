// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a*\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002\u001a1\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00072\u0014\b\u0004\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0006H\u0082\b\u001a!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00052\u0006\u0010\u0011\u001a\u0002H\u0010H\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0082\u0010\u001a\u0018\u0010\u0015\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"4\u0010\u0002\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00062\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006¨\u0006\u0018" }, d2 = { "cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Ctor;", "throwableFields", "", "createConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", "E", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ExceptionsConstuctorKt
{
    private static final int throwableFields;
    private static final ReentrantReadWriteLock cacheLock;
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors;
    
    @Nullable
    public static final <E extends Throwable> E tryCopyException(@NotNull final E exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CopyableThrowable;
        //     4: ifeq            74
        //     7: iconst_0       
        //     8: istore_1       
        //     9: nop            
        //    10: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    13: astore_2       
        //    14: iconst_0       
        //    15: istore_3        /* $i$a$-runCatching-ExceptionsConstuctorKt$tryCopyException$1 */
        //    16: aload_0         /* exception */
        //    17: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CopyableThrowable;
        //    20: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CopyableThrowable.createCopy:()Ljava/lang/Throwable;
        //    25: astore_3        /* $i$a$-runCatching-ExceptionsConstuctorKt$tryCopyException$1 */
        //    26: iconst_0       
        //    27: istore          4
        //    29: aload_3        
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: astore_2       
        //    34: goto            54
        //    37: astore_3       
        //    38: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    41: astore          4
        //    43: iconst_0       
        //    44: istore          5
        //    46: aload_3        
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    53: astore_2       
        //    54: aload_2        
        //    55: astore_1       
        //    56: iconst_0       
        //    57: istore_2       
        //    58: aload_1        
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.isFailure-impl:(Ljava/lang/Object;)Z
        //    62: ifeq            69
        //    65: aconst_null    
        //    66: goto            70
        //    69: aload_1        
        //    70: checkcast       Ljava/lang/Throwable;
        //    73: areturn        
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //    77: astore_1       
        //    78: iconst_0       
        //    79: istore_2       
        //    80: iconst_0       
        //    81: istore_3       
        //    82: aload_1        
        //    83: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    86: astore_3       
        //    87: aload_3        
        //    88: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //    91: nop            
        //    92: iconst_0       
        //    93: istore          $i$a$-read-ExceptionsConstuctorKt$tryCopyException$2
        //    95: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //    98: aload_0         /* exception */
        //    99: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   102: invokevirtual   java/util/WeakHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   105: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   108: astore          null
        //   110: aload_3        
        //   111: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   114: aload           4
        //   116: goto            128
        //   119: astore          4
        //   121: aload_3        
        //   122: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   125: aload           4
        //   127: athrow         
        //   128: dup            
        //   129: ifnull          155
        //   132: astore_1       
        //   133: iconst_0       
        //   134: istore_2       
        //   135: iconst_0       
        //   136: istore_3       
        //   137: aload_1        
        //   138: astore          cachedCtor
        //   140: iconst_0       
        //   141: istore          $i$a$-let-ExceptionsConstuctorKt$tryCopyException$3
        //   143: aload           cachedCtor
        //   145: aload_0         /* exception */
        //   146: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   151: checkcast       Ljava/lang/Throwable;
        //   154: areturn        
        //   155: pop            
        //   156: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.throwableFields:I
        //   159: aload_0         /* exception */
        //   160: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   163: iconst_0       
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.fieldsCountOrDefault:(Ljava/lang/Class;I)I
        //   167: if_icmpeq       370
        //   170: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   173: astore_1       
        //   174: iconst_0       
        //   175: istore_2       
        //   176: iconst_0       
        //   177: istore_3       
        //   178: aload_1        
        //   179: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   182: astore_3       
        //   183: aload_1        
        //   184: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //   187: ifne            197
        //   190: aload_1        
        //   191: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //   194: goto            198
        //   197: iconst_0       
        //   198: istore          4
        //   200: iconst_0       
        //   201: istore          5
        //   203: iconst_0       
        //   204: istore          6
        //   206: iconst_0       
        //   207: istore          6
        //   209: iload           4
        //   211: istore          7
        //   213: iload           6
        //   215: iload           7
        //   217: if_icmpge       237
        //   220: iload           6
        //   222: istore          8
        //   224: iconst_0       
        //   225: istore          9
        //   227: aload_3        
        //   228: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   231: iinc            6, 1
        //   234: goto            213
        //   237: aload_1        
        //   238: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   241: astore          5
        //   243: aload           5
        //   245: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //   248: nop            
        //   249: iconst_0       
        //   250: istore          $i$a$-write-ExceptionsConstuctorKt$tryCopyException$4
        //   252: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //   255: checkcast       Ljava/util/Map;
        //   258: aload_0         /* exception */
        //   259: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   262: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$4$1.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$4$1;
        //   265: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   270: pop            
        //   271: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   274: astore          6
        //   276: iconst_0       
        //   277: istore          7
        //   279: iconst_0       
        //   280: istore          8
        //   282: iconst_0       
        //   283: istore          8
        //   285: iload           4
        //   287: istore          9
        //   289: iload           8
        //   291: iload           9
        //   293: if_icmpge       313
        //   296: iload           8
        //   298: istore          10
        //   300: iconst_0       
        //   301: istore          11
        //   303: aload_3        
        //   304: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   307: iinc            8, 1
        //   310: goto            289
        //   313: aload           5
        //   315: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   318: goto            368
        //   321: astore          6
        //   323: iconst_0       
        //   324: istore          7
        //   326: iconst_0       
        //   327: istore          8
        //   329: iconst_0       
        //   330: istore          8
        //   332: iload           4
        //   334: istore          9
        //   336: iload           8
        //   338: iload           9
        //   340: if_icmpge       360
        //   343: iload           8
        //   345: istore          10
        //   347: iconst_0       
        //   348: istore          11
        //   350: aload_3        
        //   351: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   354: iinc            8, 1
        //   357: goto            336
        //   360: aload           5
        //   362: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   365: aload           6
        //   367: athrow         
        //   368: aconst_null    
        //   369: areturn        
        //   370: aconst_null    
        //   371: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   374: astore_1        /* ctor */
        //   375: aload_0         /* exception */
        //   376: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   379: invokevirtual   java/lang/Class.getConstructors:()[Ljava/lang/reflect/Constructor;
        //   382: astore_3        /* $this$sortedByDescending$iv */
        //   383: iconst_0       
        //   384: istore          $i$f$sortedByDescending
        //   386: aload_3         /* $this$sortedByDescending$iv */
        //   387: iconst_0       
        //   388: istore          5
        //   390: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$$inlined$sortedByDescending$1;
        //   393: dup            
        //   394: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$$inlined$sortedByDescending$1.<init>:()V
        //   397: checkcast       Ljava/util/Comparator;
        //   400: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.sortedWith:([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;
        //   403: astore_2        /* constructors */
        //   404: aload_2         /* constructors */
        //   405: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   410: astore          4
        //   412: aload           4
        //   414: invokeinterface java/util/Iterator.hasNext:()Z
        //   419: ifeq            448
        //   422: aload           4
        //   424: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   429: checkcast       Ljava/lang/reflect/Constructor;
        //   432: astore_3        /* constructor */
        //   433: aload_3         /* constructor */
        //   434: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.createConstructor:(Ljava/lang/reflect/Constructor;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   437: astore_1        /* ctor */
        //   438: aload_1         /* ctor */
        //   439: ifnull          445
        //   442: goto            448
        //   445: goto            412
        //   448: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.cacheLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //   451: astore_3       
        //   452: iconst_0       
        //   453: istore          4
        //   455: iconst_0       
        //   456: istore          5
        //   458: aload_3        
        //   459: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //   462: astore          5
        //   464: aload_3        
        //   465: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //   468: ifne            478
        //   471: aload_3        
        //   472: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //   475: goto            479
        //   478: iconst_0       
        //   479: istore          6
        //   481: iconst_0       
        //   482: istore          7
        //   484: iconst_0       
        //   485: istore          8
        //   487: iconst_0       
        //   488: istore          8
        //   490: iload           6
        //   492: istore          9
        //   494: iload           8
        //   496: iload           9
        //   498: if_icmpge       519
        //   501: iload           8
        //   503: istore          10
        //   505: iconst_0       
        //   506: istore          11
        //   508: aload           5
        //   510: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //   513: iinc            8, 1
        //   516: goto            494
        //   519: aload_3        
        //   520: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //   523: astore          7
        //   525: aload           7
        //   527: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //   530: nop            
        //   531: iconst_0       
        //   532: istore          $i$a$-write-ExceptionsConstuctorKt$tryCopyException$5
        //   534: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.exceptionCtors:Ljava/util/WeakHashMap;
        //   537: checkcast       Ljava/util/Map;
        //   540: aload_0         /* exception */
        //   541: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   544: aload_1         /* ctor */
        //   545: dup            
        //   546: ifnull          552
        //   549: goto            559
        //   552: pop            
        //   553: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$5$1.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt$tryCopyException$5$1;
        //   556: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   559: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   564: pop            
        //   565: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   568: astore          8
        //   570: iconst_0       
        //   571: istore          9
        //   573: iconst_0       
        //   574: istore          10
        //   576: iconst_0       
        //   577: istore          10
        //   579: iload           6
        //   581: istore          11
        //   583: iload           10
        //   585: iload           11
        //   587: if_icmpge       608
        //   590: iload           10
        //   592: istore          12
        //   594: iconst_0       
        //   595: istore          13
        //   597: aload           5
        //   599: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   602: iinc            10, 1
        //   605: goto            583
        //   608: aload           7
        //   610: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   613: goto            664
        //   616: astore          8
        //   618: iconst_0       
        //   619: istore          9
        //   621: iconst_0       
        //   622: istore          10
        //   624: iconst_0       
        //   625: istore          10
        //   627: iload           6
        //   629: istore          11
        //   631: iload           10
        //   633: iload           11
        //   635: if_icmpge       656
        //   638: iload           10
        //   640: istore          12
        //   642: iconst_0       
        //   643: istore          13
        //   645: aload           5
        //   647: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   650: iinc            10, 1
        //   653: goto            631
        //   656: aload           7
        //   658: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   661: aload           8
        //   663: athrow         
        //   664: aload_1         /* ctor */
        //   665: dup            
        //   666: ifnull          681
        //   669: aload_0         /* exception */
        //   670: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   675: checkcast       Ljava/lang/Throwable;
        //   678: goto            683
        //   681: pop            
        //   682: aconst_null    
        //   683: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;)TE;
        //    StackMapTable: 00 24 FF 00 25 00 02 07 00 32 01 00 01 07 00 32 FD 00 10 07 00 04 07 00 32 FF 00 0E 00 04 07 00 32 07 00 04 01 07 00 32 00 00 40 07 00 04 F8 00 03 FF 00 2C 00 04 07 00 32 07 00 50 01 07 00 56 00 01 07 00 32 FF 00 08 00 05 07 00 32 07 00 50 01 07 00 56 07 00 67 00 01 07 00 67 5A 07 00 67 29 40 01 FF 00 0E 00 08 07 00 32 07 00 50 01 07 00 56 01 01 01 01 00 00 17 FF 00 33 00 0B 07 00 32 07 00 50 01 07 00 56 01 07 00 7F 07 00 8E 01 01 01 01 00 00 17 FF 00 07 00 08 07 00 32 07 00 50 01 07 00 56 01 07 00 7F 00 01 00 01 07 00 32 FF 00 0E 00 0A 07 00 32 07 00 50 01 07 00 56 01 07 00 7F 07 00 32 01 01 01 00 00 17 FF 00 07 00 0B 07 00 32 07 00 50 01 07 00 56 01 07 00 7F 07 00 8E 01 01 01 01 00 00 FF 00 01 00 05 07 00 32 07 00 50 01 07 00 56 07 00 67 00 00 FF 00 29 00 06 07 00 32 07 00 67 07 00 A7 07 00 04 07 00 AD 01 00 00 FF 00 20 00 06 07 00 32 07 00 67 07 00 A7 07 00 B7 07 00 AD 01 00 00 FF 00 02 00 06 07 00 32 07 00 67 07 00 A7 07 00 04 07 00 AD 01 00 00 FF 00 1D 00 06 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 00 00 40 01 FF 00 0E 00 0A 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 01 01 01 00 00 18 FF 00 20 00 0D 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 01 01 00 00 01 00 03 07 00 82 07 00 94 07 00 67 FF 00 06 00 0D 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 01 01 00 00 01 00 03 07 00 82 07 00 94 07 00 67 FF 00 17 00 0D 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 07 00 8E 01 01 01 01 00 00 18 FF 00 07 00 0A 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 00 01 00 01 07 00 32 FF 00 0E 00 0C 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 07 00 32 01 01 01 00 00 18 FF 00 07 00 0D 07 00 32 07 00 67 07 00 A7 07 00 50 01 07 00 56 01 07 00 7F 07 00 8E 01 01 01 01 00 00 50 07 00 67 41 07 00 32
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  9      34     37     54     Ljava/lang/Throwable;
        //  91     110    119    128    Any
        //  119    121    119    128    Any
        //  248    276    321    368    Any
        //  321    323    321    368    Any
        //  530    570    616    664    Any
        //  616    618    616    664    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:547)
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
    
    private static final Function1<Throwable, Throwable> createConstructor(final Constructor<?> constructor) {
        final Class[] p = constructor.getParameterTypes();
        return switch (p.length) {
            case 2 -> {
                if (Intrinsics.areEqual(p[0], String.class) && Intrinsics.areEqual(p[1], Throwable.class)) {
                    final int $i$f$safeCtor = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2.getMessage(), e2);
                                if (instance == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                o = Result.constructor-impl(instance);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object arg0 = o;
                            return (Throwable)(Result.isFailure-impl(arg0) ? null : arg0);
                        }
                    };
                }
                yield null;
            }
            case 1 -> {
                final Class clazz = p[0];
                if (Intrinsics.areEqual(clazz, Throwable.class)) {
                    final int $i$f$safeCtor2 = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2);
                                if (instance == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                o = Result.constructor-impl(instance);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object arg0 = o;
                            return (Throwable)(Result.isFailure-impl(arg0) ? null : arg0);
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, String.class)) {
                    final int $i$f$safeCtor2 = 0;
                    yield new Function1<Throwable, Throwable>(constructor) {
                        @Nullable
                        @Override
                        public final Throwable invoke(@NotNull final Throwable e) {
                            Object o;
                            try {
                                final Result.Companion companion = Result.Companion;
                                final int n = 0;
                                final Throwable e2 = e;
                                final int n2 = 0;
                                final Throwable instance = this.$constructor$inlined.newInstance(e2.getMessage());
                                if (instance == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                }
                                final Throwable it = instance;
                                final int n3 = 0;
                                it.initCause(e2);
                                o = Result.constructor-impl(it);
                            }
                            catch (final Throwable exception) {
                                final Result.Companion companion2 = Result.Companion;
                                o = Result.constructor-impl(ResultKt.createFailure(exception));
                            }
                            final Object arg0 = o;
                            return (Throwable)(Result.isFailure-impl(arg0) ? null : arg0);
                        }
                    };
                }
                yield null;
            }
            case 0 -> {
                final int $i$f$safeCtor = 0;
                yield new Function1<Throwable, Throwable>(constructor) {
                    @Nullable
                    @Override
                    public final Throwable invoke(@NotNull final Throwable e) {
                        Object o;
                        try {
                            final Result.Companion companion = Result.Companion;
                            final int n = 0;
                            final Throwable e2 = e;
                            final int n2 = 0;
                            final Throwable instance = this.$constructor$inlined.newInstance(new Object[0]);
                            if (instance == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                            }
                            final Throwable it = instance;
                            final int n3 = 0;
                            it.initCause(e2);
                            o = Result.constructor-impl(it);
                        }
                        catch (final Throwable exception) {
                            final Result.Companion companion2 = Result.Companion;
                            o = Result.constructor-impl(ResultKt.createFailure(exception));
                        }
                        final Object arg0 = o;
                        return (Throwable)(Result.isFailure-impl(arg0) ? null : arg0);
                    }
                };
            }
            default -> null;
        };
    }
    
    private static final Function1<Throwable, Throwable> safeCtor(final Function1<? super Throwable, ? extends Throwable> block) {
        final int $i$f$safeCtor = 0;
        return (Function1<Throwable, Throwable>)new ExceptionsConstuctorKt$safeCtor.ExceptionsConstuctorKt$safeCtor$1((Function1)block);
    }
    
    private static final int fieldsCountOrDefault(final Class<?> $this$fieldsCountOrDefault, final int defaultValue) {
        final KClass<Object> kotlinClass = JvmClassMappingKt.getKotlinClass($this$fieldsCountOrDefault);
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final KClass $this$runCatching = kotlinClass;
            final int n = 0;
            o = Result.constructor-impl(fieldsCount$default($this$fieldsCountOrDefault, 0, 1, null));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object arg0 = o;
        final Integer value = defaultValue;
        return ((Number)(Result.isFailure-impl(arg0) ? value : arg0)).intValue();
    }
    
    private static final int fieldsCount(Class<?> $this$fieldsCount, int accumulator) {
        int totalFields;
        while (true) {
            final Object[] $this$count$iv = $this$fieldsCount.getDeclaredFields();
            final int $i$f$count = 0;
            int count$iv = 0;
            for (final Field it : $this$count$iv) {
                final Object element$iv = it;
                final int n = 0;
                if (!Modifier.isStatic(it.getModifiers())) {
                    ++count$iv;
                }
            }
            final int fieldsCount = count$iv;
            totalFields = accumulator + fieldsCount;
            final Class superclass = $this$fieldsCount.getSuperclass();
            if (superclass == null) {
                break;
            }
            final Class clazz;
            final Class superClass = clazz = superclass;
            accumulator = totalFields;
            $this$fieldsCount = clazz;
        }
        return totalFields;
    }
    
    static /* synthetic */ int fieldsCount$default(final Class $this$fieldsCount, int accumulator, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            accumulator = 0;
        }
        return fieldsCount($this$fieldsCount, accumulator);
    }
    
    static {
        throwableFields = fieldsCountOrDefault(Throwable.class, -1);
        cacheLock = new ReentrantReadWriteLock();
        exceptionCtors = new WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>>();
    }
}
