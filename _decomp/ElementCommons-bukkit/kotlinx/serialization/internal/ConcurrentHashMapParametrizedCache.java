// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.reflect.KType;
import java.util.List;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012,\u0010\u0003\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u0004¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R4\u0010\u0003\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016" }, d2 = { "Lkotlinx/serialization/internal/ConcurrentHashMapParametrizedCache;", "T", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "compute", "Lkotlin/Function2;", "Lkotlin/reflect/KClass;", "", "", "Lkotlin/reflect/KType;", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lkotlinx/serialization/internal/ParametrizedCacheEntry;", "get", "Lkotlin/Result;", "key", "types", "get-gIAlu-s", "(Lkotlin/reflect/KClass;Ljava/util/List;)Ljava/lang/Object;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapParametrizedCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n72#2,2:220\n72#2,2:229\n1#3:222\n1#3:232\n212#4:223\n213#4:228\n214#4:231\n1557#5:224\n1628#5,3:225\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapParametrizedCache\n*L\n158#1:220,2\n159#1:229,2\n158#1:222\n159#1:232\n159#1:223\n159#1:228\n159#1:231\n159#1:224\n159#1:225,3\n*E\n" })
final class ConcurrentHashMapParametrizedCache<T> implements ParametrizedSerializerCache<T>
{
    @NotNull
    private final Function2<KClass<Object>, List<? extends KType>, KSerializer<T>> compute;
    @NotNull
    private final ConcurrentHashMap<Class<?>, ParametrizedCacheEntry<T>> cache;
    
    public ConcurrentHashMapParametrizedCache(@NotNull final Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = (Function2<KClass<Object>, List<? extends KType>, KSerializer<T>>)compute;
        this.cache = new ConcurrentHashMap<Class<?>, ParametrizedCacheEntry<T>>();
    }
    
    @NotNull
    @Override
    public Object get-gIAlu-s(@NotNull final KClass<Object> key, @NotNull final List<? extends KType> types) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "key"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* types */
        //     7: ldc             "types"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlinx/serialization/internal/ConcurrentHashMapParametrizedCache.cache:Ljava/util/concurrent/ConcurrentHashMap;
        //    16: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    19: astore_3       
        //    20: aload_1         /* key */
        //    21: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    24: astore          key$iv
        //    26: iconst_0       
        //    27: istore          $i$f$getOrPut
        //    29: aload_3         /* $this$getOrPut$iv */
        //    30: aload           key$iv
        //    32: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    37: dup            
        //    38: ifnonnull       75
        //    41: pop            
        //    42: iconst_0       
        //    43: istore          $i$a$-getOrPut-ConcurrentHashMapParametrizedCache$get$1
        //    45: new             Lkotlinx/serialization/internal/ParametrizedCacheEntry;
        //    48: dup            
        //    49: invokespecial   kotlinx/serialization/internal/ParametrizedCacheEntry.<init>:()V
        //    52: astore          default$iv
        //    54: iconst_0       
        //    55: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //    57: aload_3         /* $this$getOrPut$iv */
        //    58: aload           key$iv
        //    60: aload           default$iv
        //    62: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    67: dup            
        //    68: ifnonnull       74
        //    71: pop            
        //    72: aload           default$iv
        //    74: nop            
        //    75: nop            
        //    76: checkcast       Lkotlinx/serialization/internal/ParametrizedCacheEntry;
        //    79: astore_3       
        //    80: nop            
        //    81: iconst_0       
        //    82: istore          $i$f$computeIfAbsent-gIAlu-s
        //    84: aload_2         /* types */
        //    85: checkcast       Ljava/lang/Iterable;
        //    88: astore          $this$map$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$map
        //    93: aload           $this$map$iv$iv
        //    95: astore          7
        //    97: new             Ljava/util/ArrayList;
        //   100: dup            
        //   101: aload           $this$map$iv$iv
        //   103: bipush          10
        //   105: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   108: invokespecial   java/util/ArrayList.<init>:(I)V
        //   111: checkcast       Ljava/util/Collection;
        //   114: astore          destination$iv$iv$iv
        //   116: iconst_0       
        //   117: istore          $i$f$mapTo
        //   119: aload           $this$mapTo$iv$iv$iv
        //   121: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   126: astore          10
        //   128: aload           10
        //   130: invokeinterface java/util/Iterator.hasNext:()Z
        //   135: ifeq            182
        //   138: aload           10
        //   140: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   145: astore          item$iv$iv$iv
        //   147: aload           destination$iv$iv$iv
        //   149: aload           item$iv$iv$iv
        //   151: checkcast       Lkotlin/reflect/KType;
        //   154: astore          12
        //   156: astore          13
        //   158: iconst_0       
        //   159: istore          $i$a$-map-ParametrizedCacheEntry$computeIfAbsent$wrappedTypes$1$iv
        //   161: new             Lkotlinx/serialization/internal/KTypeWrapper;
        //   164: dup            
        //   165: aload           it$iv
        //   167: invokespecial   kotlinx/serialization/internal/KTypeWrapper.<init>:(Lkotlin/reflect/KType;)V
        //   170: aload           13
        //   172: swap           
        //   173: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   178: pop            
        //   179: goto            128
        //   182: aload           destination$iv$iv$iv
        //   184: checkcast       Ljava/util/List;
        //   187: nop            
        //   188: astore          wrappedTypes$iv
        //   190: aload_3         /* this_$iv */
        //   191: invokestatic    kotlinx/serialization/internal/ParametrizedCacheEntry.access$getSerializers$p:(Lkotlinx/serialization/internal/ParametrizedCacheEntry;)Ljava/util/concurrent/ConcurrentHashMap;
        //   194: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //   197: astore          $this$getOrPut$iv$iv
        //   199: iconst_0       
        //   200: istore          $i$f$getOrPut
        //   202: aload           $this$getOrPut$iv$iv
        //   204: aload           wrappedTypes$iv
        //   206: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   211: dup            
        //   212: ifnonnull       299
        //   215: pop            
        //   216: iconst_0       
        //   217: istore          $i$a$-getOrPut-ParametrizedCacheEntry$computeIfAbsent$1$iv
        //   219: nop            
        //   220: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   223: pop            
        //   224: iconst_0       
        //   225: istore          $i$a$-runCatching-ParametrizedCacheEntry$computeIfAbsent$1$1$iv
        //   227: iconst_0       
        //   228: istore          $i$a$-computeIfAbsent-gIAlu-s-ConcurrentHashMapParametrizedCache$get$2
        //   230: aload_0         /* this */
        //   231: getfield        kotlinx/serialization/internal/ConcurrentHashMapParametrizedCache.compute:Lkotlin/jvm/functions/Function2;
        //   234: aload_1         /* key */
        //   235: aload_2         /* types */
        //   236: invokeinterface kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   241: checkcast       Lkotlinx/serialization/KSerializer;
        //   244: nop            
        //   245: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   248: astore          9
        //   250: goto            269
        //   253: astore          10
        //   255: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   258: pop            
        //   259: aload           10
        //   261: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   264: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   267: astore          9
        //   269: aload           9
        //   271: invokestatic    kotlin/Result.box-impl:(Ljava/lang/Object;)Lkotlin/Result;
        //   274: nop            
        //   275: astore          default$iv$iv
        //   277: iconst_0       
        //   278: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv$iv
        //   280: aload           $this$getOrPut$iv$iv
        //   282: aload           wrappedTypes$iv
        //   284: aload           default$iv$iv
        //   286: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   291: dup            
        //   292: ifnonnull       298
        //   295: pop            
        //   296: aload           default$iv$iv
        //   298: nop            
        //   299: nop            
        //   300: dup            
        //   301: ldc             "getOrPut(...)"
        //   303: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   306: checkcast       Lkotlin/Result;
        //   309: invokevirtual   kotlin/Result.unbox-impl:()Ljava/lang/Object;
        //   312: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<Ljava/lang/Object;>;Ljava/util/List<+Lkotlin/reflect/KType;>;)Ljava/lang/Object;
        //    StackMapTable: 00 08 FF 00 4A 00 09 07 00 02 07 00 5C 07 00 5E 07 00 4A 07 00 60 01 01 07 00 55 01 00 01 07 00 05 FF 00 00 00 06 07 00 02 07 00 5C 07 00 5E 07 00 4A 07 00 60 01 00 01 07 00 05 FF 00 34 00 0B 07 00 02 07 00 5C 07 00 5E 07 00 55 01 07 00 62 01 07 00 62 07 00 6F 01 07 00 75 00 00 35 FF 00 46 00 10 07 00 02 07 00 5C 07 00 5E 07 00 55 01 07 00 62 07 00 4A 01 01 00 07 00 75 00 00 00 00 07 00 5E 00 01 07 00 46 FF 00 0F 00 10 07 00 02 07 00 5C 07 00 5E 07 00 55 01 07 00 62 07 00 4A 01 01 07 00 05 07 00 05 00 00 00 00 07 00 5E 00 00 FF 00 1C 00 10 07 00 02 07 00 5C 07 00 5E 07 00 55 01 07 00 62 07 00 4A 01 01 07 00 05 07 00 05 07 00 8E 01 00 00 07 00 5E 00 01 07 00 05 FF 00 00 00 10 07 00 02 07 00 5C 07 00 5E 07 00 55 01 07 00 62 07 00 4A 01 00 00 07 00 05 00 00 00 00 07 00 5E 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  219    250    253    269    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
