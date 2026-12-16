// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.JvmClassMappingKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\u001e\u0010\u0003\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016R&\u0010\u0003\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lkotlinx/serialization/internal/ConcurrentHashMapCache;", "T", "Lkotlinx/serialization/internal/SerializerCache;", "compute", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lkotlinx/serialization/internal/CacheEntry;", "get", "key", "", "isStored", "", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n72#2,2:220\n1#3:222\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n*L\n142#1:220,2\n142#1:222\n*E\n" })
final class ConcurrentHashMapCache<T> implements SerializerCache<T>
{
    @NotNull
    private final Function1<KClass<?>, KSerializer<T>> compute;
    @NotNull
    private final ConcurrentHashMap<Class<?>, CacheEntry<T>> cache;
    
    public ConcurrentHashMapCache(@NotNull final Function1<? super KClass<?>, ? extends KSerializer<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = (Function1<KClass<?>, KSerializer<T>>)compute;
        this.cache = new ConcurrentHashMap<Class<?>, CacheEntry<T>>();
    }
    
    @Nullable
    @Override
    public KSerializer<T> get(@NotNull final KClass<Object> key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "key"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlinx/serialization/internal/ConcurrentHashMapCache.cache:Ljava/util/concurrent/ConcurrentHashMap;
        //    10: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    13: astore_2       
        //    14: aload_1         /* key */
        //    15: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    18: astore_3        /* key$iv */
        //    19: iconst_0       
        //    20: istore          $i$f$getOrPut
        //    22: aload_2         /* $this$getOrPut$iv */
        //    23: aload_3         /* key$iv */
        //    24: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    29: dup            
        //    30: ifnonnull       79
        //    33: pop            
        //    34: iconst_0       
        //    35: istore          $i$a$-getOrPut-ConcurrentHashMapCache$get$1
        //    37: new             Lkotlinx/serialization/internal/CacheEntry;
        //    40: dup            
        //    41: aload_0         /* this */
        //    42: getfield        kotlinx/serialization/internal/ConcurrentHashMapCache.compute:Lkotlin/jvm/functions/Function1;
        //    45: aload_1         /* key */
        //    46: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    51: checkcast       Lkotlinx/serialization/KSerializer;
        //    54: invokespecial   kotlinx/serialization/internal/CacheEntry.<init>:(Lkotlinx/serialization/KSerializer;)V
        //    57: astore          default$iv
        //    59: iconst_0       
        //    60: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //    62: aload_2         /* $this$getOrPut$iv */
        //    63: aload_3         /* key$iv */
        //    64: aload           default$iv
        //    66: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    71: dup            
        //    72: ifnonnull       78
        //    75: pop            
        //    76: aload           default$iv
        //    78: nop            
        //    79: nop            
        //    80: checkcast       Lkotlinx/serialization/internal/CacheEntry;
        //    83: getfield        kotlinx/serialization/internal/CacheEntry.serializer:Lkotlinx/serialization/KSerializer;
        //    86: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<Ljava/lang/Object;>;)Lkotlinx/serialization/KSerializer<TT;>;
        //    StackMapTable: 00 02 FF 00 4E 00 08 07 00 02 07 00 60 07 00 45 07 00 62 01 01 07 00 50 01 00 01 07 00 05 FF 00 00 00 05 07 00 02 07 00 60 07 00 45 07 00 62 01 00 01 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isStored(@NotNull final KClass<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.cache.containsKey(JvmClassMappingKt.getJavaClass((KClass<Object>)key));
    }
}
