// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.reflect.KType;
import java.util.List;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012,\u0010\u0003\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u0004¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R4\u0010\u0003\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lkotlinx/serialization/internal/ClassValueParametrizedCache;", "T", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "compute", "Lkotlin/Function2;", "Lkotlin/reflect/KClass;", "", "", "Lkotlin/reflect/KType;", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "classValue", "Lkotlinx/serialization/internal/ClassValueReferences;", "Lkotlinx/serialization/internal/ParametrizedCacheEntry;", "get", "Lkotlin/Result;", "key", "types", "get-gIAlu-s", "(Lkotlin/reflect/KClass;Ljava/util/List;)Ljava/lang/Object;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueParametrizedCache\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Caching.kt\nkotlinx/serialization/internal/ParametrizedCacheEntry\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,219:1\n84#2,3:220\n89#2:224\n1#3:223\n1#3:234\n212#4:225\n213#4:230\n214#4:233\n1557#5:226\n1628#5,3:227\n72#6,2:231\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueParametrizedCache\n*L\n128#1:220,3\n128#1:224\n128#1:223\n129#1:234\n129#1:225\n129#1:230\n129#1:233\n129#1:226\n129#1:227,3\n129#1:231,2\n*E\n" })
final class ClassValueParametrizedCache<T> implements ParametrizedSerializerCache<T>
{
    @NotNull
    private final Function2<KClass<Object>, List<? extends KType>, KSerializer<T>> compute;
    @NotNull
    private final ClassValueReferences<ParametrizedCacheEntry<T>> classValue;
    
    public ClassValueParametrizedCache(@NotNull final Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = (Function2<KClass<Object>, List<? extends KType>, KSerializer<T>>)compute;
        this.classValue = new ClassValueReferences<ParametrizedCacheEntry<T>>();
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
        //    13: getfield        kotlinx/serialization/internal/ClassValueParametrizedCache.classValue:Lkotlinx/serialization/internal/ClassValueReferences;
        //    16: astore_3       
        //    17: aload_1         /* key */
        //    18: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    21: astore          key$iv
        //    23: iconst_0       
        //    24: istore          $i$f$getOrSet
        //    26: aload_3         /* this_$iv */
        //    27: aload           key$iv
        //    29: invokevirtual   kotlinx/serialization/internal/ClassValueReferences.get:(Ljava/lang/Class;)Ljava/lang/Object;
        //    32: dup            
        //    33: ldc             "get(...)"
        //    35: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    38: checkcast       Lkotlinx/serialization/internal/MutableSoftReference;
        //    41: astore          ref$iv
        //    43: aload           ref$iv
        //    45: getfield        kotlinx/serialization/internal/MutableSoftReference.reference:Ljava/lang/ref/SoftReference;
        //    48: invokevirtual   java/lang/ref/SoftReference.get:()Ljava/lang/Object;
        //    51: dup            
        //    52: ifnull          65
        //    55: astore          it$iv
        //    57: iconst_0       
        //    58: istore          $i$a$-let-ClassValueReferences$getOrSet$1$iv
        //    60: aload           it$iv
        //    62: goto            81
        //    65: pop            
        //    66: aload           ref$iv
        //    68: new             Lkotlinx/serialization/internal/ClassValueParametrizedCache$get-gIAlu-s$$inlined$getOrSet$1;
        //    71: dup            
        //    72: invokespecial   kotlinx/serialization/internal/ClassValueParametrizedCache$get-gIAlu-s$$inlined$getOrSet$1.<init>:()V
        //    75: checkcast       Lkotlin/jvm/functions/Function0;
        //    78: invokevirtual   kotlinx/serialization/internal/MutableSoftReference.getOrSetWithLock:(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
        //    81: checkcast       Lkotlinx/serialization/internal/ParametrizedCacheEntry;
        //    84: astore_3       
        //    85: nop            
        //    86: iconst_0       
        //    87: istore          $i$f$computeIfAbsent-gIAlu-s
        //    89: aload_2         /* types */
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: astore          $this$map$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$map
        //    98: aload           $this$map$iv$iv
        //   100: astore          7
        //   102: new             Ljava/util/ArrayList;
        //   105: dup            
        //   106: aload           $this$map$iv$iv
        //   108: bipush          10
        //   110: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokespecial   java/util/ArrayList.<init>:(I)V
        //   116: checkcast       Ljava/util/Collection;
        //   119: astore          destination$iv$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$mapTo
        //   124: aload           $this$mapTo$iv$iv$iv
        //   126: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   131: astore          10
        //   133: aload           10
        //   135: invokeinterface java/util/Iterator.hasNext:()Z
        //   140: ifeq            187
        //   143: aload           10
        //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   150: astore          item$iv$iv$iv
        //   152: aload           destination$iv$iv$iv
        //   154: aload           item$iv$iv$iv
        //   156: checkcast       Lkotlin/reflect/KType;
        //   159: astore          12
        //   161: astore          13
        //   163: iconst_0       
        //   164: istore          $i$a$-map-ParametrizedCacheEntry$computeIfAbsent$wrappedTypes$1$iv
        //   166: new             Lkotlinx/serialization/internal/KTypeWrapper;
        //   169: dup            
        //   170: aload           it$iv
        //   172: invokespecial   kotlinx/serialization/internal/KTypeWrapper.<init>:(Lkotlin/reflect/KType;)V
        //   175: aload           13
        //   177: swap           
        //   178: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   183: pop            
        //   184: goto            133
        //   187: aload           destination$iv$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: astore          wrappedTypes$iv
        //   195: aload_3         /* this_$iv */
        //   196: invokestatic    kotlinx/serialization/internal/ParametrizedCacheEntry.access$getSerializers$p:(Lkotlinx/serialization/internal/ParametrizedCacheEntry;)Ljava/util/concurrent/ConcurrentHashMap;
        //   199: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //   202: astore          $this$getOrPut$iv$iv
        //   204: iconst_0       
        //   205: istore          $i$f$getOrPut
        //   207: aload           $this$getOrPut$iv$iv
        //   209: aload           wrappedTypes$iv
        //   211: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   216: dup            
        //   217: ifnonnull       304
        //   220: pop            
        //   221: iconst_0       
        //   222: istore          $i$a$-getOrPut-ParametrizedCacheEntry$computeIfAbsent$1$iv
        //   224: nop            
        //   225: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   228: pop            
        //   229: iconst_0       
        //   230: istore          $i$a$-runCatching-ParametrizedCacheEntry$computeIfAbsent$1$1$iv
        //   232: iconst_0       
        //   233: istore          $i$a$-computeIfAbsent-gIAlu-s-ClassValueParametrizedCache$get$2
        //   235: aload_0         /* this */
        //   236: getfield        kotlinx/serialization/internal/ClassValueParametrizedCache.compute:Lkotlin/jvm/functions/Function2;
        //   239: aload_1         /* key */
        //   240: aload_2         /* types */
        //   241: invokeinterface kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   246: checkcast       Lkotlinx/serialization/KSerializer;
        //   249: nop            
        //   250: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   253: astore          9
        //   255: goto            274
        //   258: astore          10
        //   260: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   263: pop            
        //   264: aload           10
        //   266: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   269: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   272: astore          9
        //   274: aload           9
        //   276: invokestatic    kotlin/Result.box-impl:(Ljava/lang/Object;)Lkotlin/Result;
        //   279: nop            
        //   280: astore          default$iv$iv
        //   282: iconst_0       
        //   283: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv$iv
        //   285: aload           $this$getOrPut$iv$iv
        //   287: aload           wrappedTypes$iv
        //   289: aload           default$iv$iv
        //   291: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   296: dup            
        //   297: ifnonnull       303
        //   300: pop            
        //   301: aload           default$iv$iv
        //   303: nop            
        //   304: nop            
        //   305: dup            
        //   306: ldc             "getOrPut(...)"
        //   308: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   311: checkcast       Lkotlin/Result;
        //   314: invokevirtual   kotlin/Result.unbox-impl:()Ljava/lang/Object;
        //   317: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<Ljava/lang/Object;>;Ljava/util/List<+Lkotlin/reflect/KType;>;)Ljava/lang/Object;
        //    StackMapTable: 00 08 FF 00 41 00 07 07 00 02 07 00 62 07 00 64 07 00 3E 07 00 66 01 07 00 57 00 01 07 00 05 4F 07 00 05 FF 00 33 00 0B 07 00 02 07 00 62 07 00 64 07 00 71 01 07 00 73 01 07 00 73 07 00 80 01 07 00 86 00 00 35 FF 00 46 00 10 07 00 02 07 00 62 07 00 64 07 00 71 01 07 00 73 07 00 9E 01 01 00 07 00 86 00 00 00 00 07 00 64 00 01 07 00 45 FF 00 0F 00 10 07 00 02 07 00 62 07 00 64 07 00 71 01 07 00 73 07 00 9E 01 01 07 00 05 07 00 05 00 00 00 00 07 00 64 00 00 FF 00 1C 00 10 07 00 02 07 00 62 07 00 64 07 00 71 01 07 00 73 07 00 9E 01 01 07 00 05 07 00 05 07 00 A3 01 00 00 07 00 64 00 01 07 00 05 FF 00 00 00 10 07 00 02 07 00 62 07 00 64 07 00 71 01 07 00 73 07 00 9E 01 00 00 07 00 05 00 00 00 00 07 00 64 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  224    255    258    274    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
