// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.JvmClassMappingKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\u001e\u0010\u0003\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005H\u0016J\u0014\u0010\u0011\u001a\u00020\u00122\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016R)\u0010\u0003\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lkotlinx/serialization/internal/ClassValueCache;", "T", "Lkotlinx/serialization/internal/SerializerCache;", "compute", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getCompute", "()Lkotlin/jvm/functions/Function1;", "classValue", "Lkotlinx/serialization/internal/ClassValueReferences;", "Lkotlinx/serialization/internal/CacheEntry;", "get", "key", "", "isStored", "", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n84#2,3:220\n89#2:224\n1#3:223\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n52#1:220,3\n52#1:224\n52#1:223\n*E\n" })
final class ClassValueCache<T> implements SerializerCache<T>
{
    @NotNull
    private final Function1<KClass<?>, KSerializer<T>> compute;
    @NotNull
    private final ClassValueReferences<CacheEntry<T>> classValue;
    
    public ClassValueCache(@NotNull final Function1<? super KClass<?>, ? extends KSerializer<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = (Function1<KClass<?>, KSerializer<T>>)compute;
        this.classValue = new ClassValueReferences<CacheEntry<T>>();
    }
    
    @NotNull
    public final Function1<KClass<?>, KSerializer<T>> getCompute() {
        return this.compute;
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
        //     7: getfield        kotlinx/serialization/internal/ClassValueCache.classValue:Lkotlinx/serialization/internal/ClassValueReferences;
        //    10: astore_2       
        //    11: aload_1         /* key */
        //    12: invokestatic    kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lkotlin/reflect/KClass;)Ljava/lang/Class;
        //    15: astore_3        /* key$iv */
        //    16: iconst_0       
        //    17: istore          $i$f$getOrSet
        //    19: aload_2         /* this_$iv */
        //    20: aload_3         /* key$iv */
        //    21: invokevirtual   kotlinx/serialization/internal/ClassValueReferences.get:(Ljava/lang/Class;)Ljava/lang/Object;
        //    24: dup            
        //    25: ldc             "get(...)"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: checkcast       Lkotlinx/serialization/internal/MutableSoftReference;
        //    33: astore          ref$iv
        //    35: aload           ref$iv
        //    37: getfield        kotlinx/serialization/internal/MutableSoftReference.reference:Ljava/lang/ref/SoftReference;
        //    40: invokevirtual   java/lang/ref/SoftReference.get:()Ljava/lang/Object;
        //    43: dup            
        //    44: ifnull          57
        //    47: astore          it$iv
        //    49: iconst_0       
        //    50: istore          $i$a$-let-ClassValueReferences$getOrSet$1$iv
        //    52: aload           it$iv
        //    54: goto            75
        //    57: pop            
        //    58: aload           ref$iv
        //    60: new             Lkotlinx/serialization/internal/ClassValueCache$get$$inlined$getOrSet$1;
        //    63: dup            
        //    64: aload_0         /* this */
        //    65: aload_1         /* key */
        //    66: invokespecial   kotlinx/serialization/internal/ClassValueCache$get$$inlined$getOrSet$1.<init>:(Lkotlinx/serialization/internal/ClassValueCache;Lkotlin/reflect/KClass;)V
        //    69: checkcast       Lkotlin/jvm/functions/Function0;
        //    72: invokevirtual   kotlinx/serialization/internal/MutableSoftReference.getOrSetWithLock:(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
        //    75: checkcast       Lkotlinx/serialization/internal/CacheEntry;
        //    78: getfield        kotlinx/serialization/internal/CacheEntry.serializer:Lkotlinx/serialization/KSerializer;
        //    81: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<Ljava/lang/Object;>;)Lkotlinx/serialization/KSerializer<TT;>;
        //    StackMapTable: 00 02 FF 00 39 00 06 07 00 02 07 00 60 07 00 3C 07 00 62 01 07 00 55 00 01 07 00 05 51 07 00 05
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
        return this.classValue.isStored(JvmClassMappingKt.getJavaClass(key));
    }
}
