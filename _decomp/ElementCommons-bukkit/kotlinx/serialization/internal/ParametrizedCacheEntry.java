// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.Result;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\u000fH\u0086\b\u00f8\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u0005\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012" }, d2 = { "Lkotlinx/serialization/internal/ParametrizedCacheEntry;", "T", "", "<init>", "()V", "serializers", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/serialization/internal/KTypeWrapper;", "Lkotlin/Result;", "Lkotlinx/serialization/KSerializer;", "computeIfAbsent", "types", "Lkotlin/reflect/KType;", "producer", "Lkotlin/Function0;", "computeIfAbsent-gIAlu-s", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1557#2:220\n1628#2,3:221\n72#3,2:224\n1#4:226\n1#4:227\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n*L\n212#1:220\n212#1:221,3\n213#1:224,2\n213#1:227\n*E\n" })
final class ParametrizedCacheEntry<T>
{
    @NotNull
    private final ConcurrentHashMap<List<KTypeWrapper>, Result<KSerializer<T>>> serializers;
    
    public ParametrizedCacheEntry() {
        this.serializers = new ConcurrentHashMap<List<KTypeWrapper>, Result<KSerializer<T>>>();
    }
    
    @NotNull
    public final Object computeIfAbsent-gIAlu-s(@NotNull final List<? extends KType> types, @NotNull final Function0<? extends KSerializer<T>> producer) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* producer */
        //     7: ldc             "producer"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_3        /* $i$f$computeIfAbsent-gIAlu-s */
        //    14: aload_1         /* types */
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore          $this$map$iv
        //    20: iconst_0       
        //    21: istore          $i$f$map
        //    23: aload           $this$map$iv
        //    25: astore          7
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: aload           $this$map$iv
        //    33: bipush          10
        //    35: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    38: invokespecial   java/util/ArrayList.<init>:(I)V
        //    41: checkcast       Ljava/util/Collection;
        //    44: astore          destination$iv$iv
        //    46: iconst_0       
        //    47: istore          $i$f$mapTo
        //    49: aload           $this$mapTo$iv$iv
        //    51: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    56: astore          10
        //    58: aload           10
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            112
        //    68: aload           10
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: astore          item$iv$iv
        //    77: aload           destination$iv$iv
        //    79: aload           item$iv$iv
        //    81: checkcast       Lkotlin/reflect/KType;
        //    84: astore          12
        //    86: astore          14
        //    88: iconst_0       
        //    89: istore          $i$a$-map-ParametrizedCacheEntry$computeIfAbsent$wrappedTypes$1
        //    91: new             Lkotlinx/serialization/internal/KTypeWrapper;
        //    94: dup            
        //    95: aload           it
        //    97: invokespecial   kotlinx/serialization/internal/KTypeWrapper.<init>:(Lkotlin/reflect/KType;)V
        //   100: aload           14
        //   102: swap           
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            58
        //   112: aload           destination$iv$iv
        //   114: checkcast       Ljava/util/List;
        //   117: nop            
        //   118: astore          wrappedTypes
        //   120: aload_0         /* this */
        //   121: invokestatic    kotlinx/serialization/internal/ParametrizedCacheEntry.access$getSerializers$p:(Lkotlinx/serialization/internal/ParametrizedCacheEntry;)Ljava/util/concurrent/ConcurrentHashMap;
        //   124: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //   127: astore          $this$getOrPut$iv
        //   129: iconst_0       
        //   130: istore          $i$f$getOrPut
        //   132: aload           $this$getOrPut$iv
        //   134: aload           wrappedTypes
        //   136: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   141: dup            
        //   142: ifnonnull       220
        //   145: pop            
        //   146: iconst_0       
        //   147: istore          $i$a$-getOrPut-ParametrizedCacheEntry$computeIfAbsent$1
        //   149: nop            
        //   150: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   153: pop            
        //   154: iconst_0       
        //   155: istore          $i$a$-runCatching-ParametrizedCacheEntry$computeIfAbsent$1$1
        //   157: aload_2         /* producer */
        //   158: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //   163: checkcast       Lkotlinx/serialization/KSerializer;
        //   166: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   169: astore          9
        //   171: goto            190
        //   174: astore          10
        //   176: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   179: pop            
        //   180: aload           10
        //   182: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   185: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   188: astore          9
        //   190: aload           9
        //   192: invokestatic    kotlin/Result.box-impl:(Ljava/lang/Object;)Lkotlin/Result;
        //   195: nop            
        //   196: astore          default$iv
        //   198: iconst_0       
        //   199: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //   201: aload           $this$getOrPut$iv
        //   203: aload           wrappedTypes
        //   205: aload           default$iv
        //   207: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   212: dup            
        //   213: ifnonnull       219
        //   216: pop            
        //   217: aload           default$iv
        //   219: nop            
        //   220: nop            
        //   221: dup            
        //   222: ldc             "getOrPut(...)"
        //   224: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   227: checkcast       Lkotlin/Result;
        //   230: invokevirtual   kotlin/Result.unbox-impl:()Ljava/lang/Object;
        //   233: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lkotlin/reflect/KType;>;Lkotlin/jvm/functions/Function0<+Lkotlinx/serialization/KSerializer<TT;>;>;)Ljava/lang/Object;
        //    StackMapTable: 00 06 FF 00 3A 00 0B 07 00 02 07 00 50 07 00 52 01 00 07 00 3D 01 07 00 3D 07 00 4A 01 07 00 54 00 00 35 FF 00 3D 00 0B 07 00 02 07 00 50 07 00 52 01 07 00 50 07 00 3D 07 00 6D 01 01 00 07 00 54 00 01 07 00 33 FF 00 0F 00 0B 07 00 02 07 00 50 07 00 52 01 07 00 50 07 00 3D 07 00 6D 01 01 07 00 05 07 00 05 00 00 FF 00 1C 00 0D 07 00 02 07 00 50 07 00 52 01 07 00 50 07 00 3D 07 00 6D 01 01 07 00 05 07 00 05 07 00 73 01 00 01 07 00 05 FF 00 00 00 0B 07 00 02 07 00 50 07 00 52 01 07 00 50 07 00 3D 07 00 6D 01 00 00 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  149    171    174    190    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
