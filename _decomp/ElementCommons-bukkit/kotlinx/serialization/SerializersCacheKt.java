// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.CachingKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlin.reflect.KClassifier;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PlatformKt;
import kotlin.reflect.KType;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.internal.ParametrizedSerializerCache;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.internal.SerializerCache;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001aA\u0010\u0014\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000f0\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\u0010\u0019\u001a\u001b\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u001b*\u0006\u0012\u0002\b\u00030\u0011H\u0080\b\"$\u0010\u0000\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0004\"\u001e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\n8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0004\"\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0004¨\u0006\u001c" }, d2 = { "SERIALIZERS_CACHE", "Lkotlinx/serialization/internal/SerializerCache;", "", "getSERIALIZERS_CACHE$annotations", "()V", "getSERIALIZERS_CACHE", "()Lkotlinx/serialization/internal/SerializerCache;", "SERIALIZERS_CACHE_NULLABLE", "getSERIALIZERS_CACHE_NULLABLE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "getPARAMETRIZED_SERIALIZERS_CACHE$annotations", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "getPARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$annotations", "findCachedSerializer", "Lkotlinx/serialization/KSerializer;", "clazz", "Lkotlin/reflect/KClass;", "isNullable", "", "findParametrizedCachedSerializer", "Lkotlin/Result;", "types", "", "Lkotlin/reflect/KType;", "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Ljava/lang/Object;", "polymorphicIfInterface", "Lkotlinx/serialization/PolymorphicSerializer;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSerializersCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,79:1\n78#1:81\n78#1:82\n78#2:80\n78#2:83\n78#2:84\n*S KotlinDebug\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n*L\n22#1:81\n28#1:82\n54#1:80\n28#1:83\n45#1:84\n*E\n" })
public final class SerializersCacheKt
{
    @NotNull
    private static final SerializerCache<?> SERIALIZERS_CACHE;
    @NotNull
    private static final SerializerCache<Object> SERIALIZERS_CACHE_NULLABLE;
    @NotNull
    private static final ParametrizedSerializerCache<?> PARAMETRIZED_SERIALIZERS_CACHE;
    @NotNull
    private static final ParametrizedSerializerCache<Object> PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE;
    
    @NotNull
    public static final SerializerCache<?> getSERIALIZERS_CACHE() {
        return SerializersCacheKt.SERIALIZERS_CACHE;
    }
    
    @Nullable
    public static final KSerializer<Object> findCachedSerializer(@NotNull final KClass<Object> clazz, final boolean isNullable) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        KSerializer<Object> value2;
        if (!isNullable) {
            final KSerializer<?> value = SerializersCacheKt.SERIALIZERS_CACHE.get(clazz);
            if (value != null) {
                final KSerializer $this$cast$iv = value;
                final int $i$f$cast = 0;
                value2 = $this$cast$iv;
            }
            else {
                value2 = null;
            }
        }
        else {
            value2 = SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.get(clazz);
        }
        return value2;
    }
    
    @NotNull
    public static final Object findParametrizedCachedSerializer(@NotNull final KClass<Object> clazz, @NotNull final List<? extends KType> types, final boolean isNullable) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        return isNullable ? SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.get-gIAlu-s(clazz, types) : SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE.get-gIAlu-s(clazz, types);
    }
    
    @Nullable
    public static final PolymorphicSerializer<?> polymorphicIfInterface(@NotNull final KClass<?> $this$polymorphicIfInterface) {
        Intrinsics.checkNotNullParameter($this$polymorphicIfInterface, "<this>");
        final int $i$f$polymorphicIfInterface = 0;
        return PlatformKt.isInterface($this$polymorphicIfInterface) ? new PolymorphicSerializer<Object>($this$polymorphicIfInterface) : null;
    }
    
    private static final KSerializer SERIALIZERS_CACHE$lambda$0(final KClass it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KSerializer<Object> serializerOrNull;
        if ((serializerOrNull = SerializersKt.serializerOrNull((KClass<Object>)it)) == null) {
            final KClass $this$polymorphicIfInterface$iv = it;
            final int $i$f$polymorphicIfInterface = 0;
            serializerOrNull = (PlatformKt.isInterface((KClass<Object>)$this$polymorphicIfInterface$iv) ? new PolymorphicSerializer<Object>($this$polymorphicIfInterface$iv) : null);
        }
        return serializerOrNull;
    }
    
    private static final KSerializer SERIALIZERS_CACHE_NULLABLE$lambda$1(final KClass it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KSerializer serializerOrNull;
        Object o;
        if ((o = (serializerOrNull = SerializersKt.serializerOrNull((KClass<T>)it))) == null) {
            final KClass $this$polymorphicIfInterface$iv = it;
            final int $i$f$polymorphicIfInterface = 0;
            serializerOrNull = (KSerializer)(o = (PlatformKt.isInterface((KClass<Object>)$this$polymorphicIfInterface$iv) ? new PolymorphicSerializer<Object>($this$polymorphicIfInterface$iv) : null));
        }
        if (o != null) {
            final KSerializer<Object> nullable = BuiltinSerializersKt.getNullable((KSerializer<Object>)serializerOrNull);
            if (nullable != null) {
                final KSerializer $this$cast$iv = nullable;
                final int $i$f$cast = 0;
                return $this$cast$iv;
            }
        }
        return null;
    }
    
    private static final KClassifier PARAMETRIZED_SERIALIZERS_CACHE$lambda$3$lambda$2(final List $types) {
        Intrinsics.checkNotNullParameter($types, "$types");
        return $types.get(0).getClassifier();
    }
    
    private static final KSerializer PARAMETRIZED_SERIALIZERS_CACHE$lambda$3(final KClass clazz, final List types) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        final List<KSerializer<Object>> serializersForParameters = SerializersKt.serializersForParameters(SerializersModuleBuildersKt.EmptySerializersModule(), types, true);
        Intrinsics.checkNotNull(serializersForParameters);
        final List serializers = serializersForParameters;
        return SerializersKt.parametrizedSerializerOrNull(clazz, serializers, SerializersCacheKt::PARAMETRIZED_SERIALIZERS_CACHE$lambda$3$lambda$2);
    }
    
    private static final KClassifier PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5$lambda$4(final List $types) {
        Intrinsics.checkNotNullParameter($types, "$types");
        return $types.get(0).getClassifier();
    }
    
    private static final KSerializer PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5(final KClass clazz, final List types) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        final List<KSerializer<Object>> serializersForParameters = SerializersKt.serializersForParameters(SerializersModuleBuildersKt.EmptySerializersModule(), types, true);
        Intrinsics.checkNotNull(serializersForParameters);
        final List serializers = serializersForParameters;
        final KSerializer<?> parametrizedSerializerOrNull = SerializersKt.parametrizedSerializerOrNull(clazz, serializers, SerializersCacheKt::PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5$lambda$4);
        if (parametrizedSerializerOrNull != null) {
            final KSerializer<Object> nullable = BuiltinSerializersKt.getNullable(parametrizedSerializerOrNull);
            if (nullable != null) {
                final KSerializer $this$cast$iv = nullable;
                final int $i$f$cast = 0;
                return $this$cast$iv;
            }
        }
        return null;
    }
    
    static {
        SERIALIZERS_CACHE = CachingKt.createCache((Function1<? super KClass<?>, ? extends KSerializer<?>>)SerializersCacheKt::SERIALIZERS_CACHE$lambda$0);
        SERIALIZERS_CACHE_NULLABLE = CachingKt.createCache((Function1<? super KClass<?>, ? extends KSerializer<Object>>)SerializersCacheKt::SERIALIZERS_CACHE_NULLABLE$lambda$1);
        PARAMETRIZED_SERIALIZERS_CACHE = CachingKt.createParametrizedCache((Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<?>>)SerializersCacheKt::PARAMETRIZED_SERIALIZERS_CACHE$lambda$3);
        PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE = CachingKt.createParametrizedCache((Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<Object>>)SerializersCacheKt::PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5);
    }
}
