/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.serialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersCacheKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.HashSetSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=5, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\b\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a\u0016\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a6\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a\u0018\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001a\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a:\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a\u001c\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a+\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0002\u00a2\u0006\u0002\b\u0010\u001aG\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0001*\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u00a2\u0006\u0002\b\u0013\u001a2\u0010\u0014\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001\u0018\u00010\n*\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000f\u001a\u00020\fH\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\bH\u0007\u001a$\u0010\r\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\bH\u0007\u001aB\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00040\b2\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00010\n2\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0000\u001a7\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00040\b2\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00010\nH\u0002\u00a2\u0006\u0002\b\u001c\u001aG\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00040\b2\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00010\n2\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002\u00a2\u0006\u0002\b\u001e\u001a1\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010 \u001a\u00020\fH\u0002\u00a2\u0006\u0002\b!\u001a\u0014\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010#\u001a\u00020$H\u0001\u001a \u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010%\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0001\u001a7\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010%\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0010\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010'H\u0001\u00a2\u0006\u0002\u0010(\u001a \u0010)\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010%\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0001\u001a7\u0010)\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010%\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0010\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010'H\u0001\u00a2\u0006\u0002\u0010(\u00a8\u0006*"}, d2={"serializer", "Lkotlinx/serialization/KSerializer;", "T", "Lkotlinx/serialization/modules/SerializersModule;", "", "type", "Lkotlin/reflect/KType;", "kClass", "Lkotlin/reflect/KClass;", "typeArgumentsSerializers", "", "isNullable", "", "serializerOrNull", "serializerByKTypeImpl", "failOnMissingTypeArgSerializer", "serializerByKTypeImpl$SerializersKt__SerializersKt", "serializerByKClassImpl", "rootClass", "serializerByKClassImpl$SerializersKt__SerializersKt", "serializersForParameters", "typeArguments", "parametrizedSerializerOrNull", "serializers", "elementClassifierIfArray", "Lkotlin/Function0;", "Lkotlin/reflect/KClassifier;", "compiledParametrizedSerializer", "compiledParametrizedSerializer$SerializersKt__SerializersKt", "builtinParametrizedSerializer", "builtinParametrizedSerializer$SerializersKt__SerializersKt", "nullable", "shouldBeNullable", "nullable$SerializersKt__SerializersKt", "noCompiledSerializer", "forClass", "", "module", "argSerializers", "", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "moduleThenPolymorphic", "kotlinx-serialization-core"}, xs="kotlinx/serialization/SerializersKt")
@SourceDebugExtension(value={"SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,421:1\n78#2:422\n78#2:423\n78#2:430\n78#2:431\n1557#3:424\n1628#3,3:425\n1557#3:432\n1628#3,3:433\n1557#3:436\n1628#3,3:437\n78#4:428\n78#4:429\n37#5,2:440\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n*L\n35#1:422\n54#1:423\n232#1:430\n256#1:431\n190#1:424\n190#1:425,3\n267#1:432\n267#1:433,3\n269#1:436\n269#1:437,3\n223#1:428\n230#1:429\n334#1:440,2\n*E\n"})
final class SerializersKt__SerializersKt {
    public static final /* synthetic */ <T> KSerializer<T> serializer() {
        boolean $i$f$serializer = false;
        Intrinsics.reifiedOperationMarker(6, "T");
        KSerializer<Object> $this$cast$iv = SerializersKt.serializer(null);
        boolean $i$f$cast = false;
        Intrinsics.checkNotNull($this$cast$iv, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return $this$cast$iv;
    }

    public static final /* synthetic */ <T> KSerializer<T> serializer(SerializersModule $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        boolean $i$f$serializer = false;
        Intrinsics.reifiedOperationMarker(6, "T");
        KSerializer<Object> $this$cast$iv = SerializersKt.serializer($this$serializer, null);
        boolean $i$f$cast = false;
        Intrinsics.checkNotNull($this$cast$iv, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return $this$cast$iv;
    }

    @NotNull
    public static final KSerializer<Object> serializer(@NotNull KType type2) {
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), type2);
    }

    @ExperimentalSerializationApi
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull KClass<?> kClass, @NotNull List<? extends KSerializer<?>> typeArgumentsSerializers, boolean isNullable) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        return SerializersKt.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), kClass, typeArgumentsSerializers, isNullable);
    }

    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull KType type2) {
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt.serializerOrNull(SerializersModuleBuildersKt.EmptySerializersModule(), type2);
    }

    @NotNull
    public static final KSerializer<Object> serializer(@NotNull SerializersModule $this$serializer, @NotNull KType type2) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        Intrinsics.checkNotNullParameter(type2, "type");
        KSerializer<Object> kSerializer = SerializersKt__SerializersKt.serializerByKTypeImpl$SerializersKt__SerializersKt($this$serializer, type2, true);
        if (kSerializer == null) {
            PlatformKt.platformSpecificSerializerNotRegistered(Platform_commonKt.kclass(type2));
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @ExperimentalSerializationApi
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull SerializersModule $this$serializer, @NotNull KClass<?> kClass, @NotNull List<? extends KSerializer<?>> typeArgumentsSerializers, boolean isNullable) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        KSerializer<Object> kSerializer = SerializersKt__SerializersKt.serializerByKClassImpl$SerializersKt__SerializersKt($this$serializer, kClass, typeArgumentsSerializers, isNullable);
        if (kSerializer == null) {
            PlatformKt.platformSpecificSerializerNotRegistered(kClass);
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull SerializersModule $this$serializerOrNull, @NotNull KType type2) {
        Intrinsics.checkNotNullParameter($this$serializerOrNull, "<this>");
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt__SerializersKt.serializerByKTypeImpl$SerializersKt__SerializersKt($this$serializerOrNull, type2, false);
    }

    /*
     * WARNING - void declaration
     */
    private static final KSerializer<Object> serializerByKTypeImpl$SerializersKt__SerializersKt(SerializersModule $this$serializerByKTypeImpl, KType type2, boolean failOnMissingTypeArgSerializer) {
        KSerializer<? extends Object> kSerializer;
        KSerializer contextualSerializer;
        KSerializer kSerializer2;
        KSerializer cachedSerializer;
        void $this$mapTo$iv$iv;
        KClass<Object> rootClass = Platform_commonKt.kclass(type2);
        boolean isNullable = type2.isMarkedNullable();
        Iterable $this$map$iv = type2.getArguments();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void p0;
            KTypeProjection kTypeProjection = (KTypeProjection)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Platform_commonKt.typeOrThrow((KTypeProjection)p0));
        }
        List typeArguments = (List)destination$iv$iv;
        Object object = typeArguments.isEmpty() ? (PlatformKt.isInterface(rootClass) && SerializersModule.getContextual$default($this$serializerByKTypeImpl, rootClass, null, 2, null) != null ? null : SerializersCacheKt.findCachedSerializer(rootClass, isNullable)) : ($this$serializerByKTypeImpl.getHasInterfaceContextualSerializers$kotlinx_serialization_core() ? null : (KSerializer)(Result.isFailure-impl($i$f$map = SerializersCacheKt.findParametrizedCachedSerializer(rootClass, typeArguments, isNullable)) ? null : $i$f$map));
        KSerializer kSerializer3 = cachedSerializer = object;
        if (kSerializer3 != null) {
            return kSerializer3;
        }
        if (typeArguments.isEmpty()) {
            kSerializer2 = SerializersKt.serializerOrNull(rootClass);
            if (kSerializer2 == null && (kSerializer2 = SerializersModule.getContextual$default($this$serializerByKTypeImpl, rootClass, null, 2, null)) == null) {
                KClass<Object> $this$polymorphicIfInterface$iv = rootClass;
                boolean $i$f$polymorphicIfInterface = false;
                kSerializer2 = PlatformKt.isInterface($this$polymorphicIfInterface$iv) ? new PolymorphicSerializer<Object>($this$polymorphicIfInterface$iv) : null;
            }
        } else {
            List<KSerializer<Object>> list = SerializersKt.serializersForParameters($this$serializerByKTypeImpl, typeArguments, failOnMissingTypeArgSerializer);
            if (list == null) {
                return null;
            }
            List<KSerializer<Object>> serializers = list;
            kSerializer2 = SerializersKt.parametrizedSerializerOrNull(rootClass, serializers, () -> SerializersKt__SerializersKt.serializerByKTypeImpl$lambda$0$SerializersKt__SerializersKt(typeArguments));
            if (kSerializer2 == null && (kSerializer2 = $this$serializerByKTypeImpl.getContextual(rootClass, serializers)) == null) {
                KClass<Object> $this$polymorphicIfInterface$iv = rootClass;
                boolean $i$f$polymorphicIfInterface = false;
                kSerializer2 = PlatformKt.isInterface($this$polymorphicIfInterface$iv) ? new PolymorphicSerializer<Object>($this$polymorphicIfInterface$iv) : null;
            }
        }
        KSerializer kSerializer4 = contextualSerializer = kSerializer2;
        if (kSerializer4 != null) {
            KSerializer $this$cast$iv = kSerializer4;
            boolean $i$f$cast = false;
            kSerializer = SerializersKt__SerializersKt.nullable$SerializersKt__SerializersKt($this$cast$iv, isNullable);
        } else {
            kSerializer = null;
        }
        return kSerializer;
    }

    private static final KSerializer<Object> serializerByKClassImpl$SerializersKt__SerializersKt(SerializersModule $this$serializerByKClassImpl, KClass<Object> rootClass, List<? extends KSerializer<Object>> typeArgumentsSerializers, boolean isNullable) {
        KSerializer<? extends Object> kSerializer;
        KSerializer<? extends Object> serializer;
        KSerializer<? extends Object> kSerializer2;
        if (typeArgumentsSerializers.isEmpty()) {
            kSerializer2 = SerializersKt.serializerOrNull(rootClass);
            if (kSerializer2 == null) {
                kSerializer2 = SerializersModule.getContextual$default($this$serializerByKClassImpl, rootClass, null, 2, null);
            }
        } else {
            KSerializer<? extends Object> kSerializer3;
            try {
                KSerializer<? extends Object> kSerializer4 = SerializersKt.parametrizedSerializerOrNull(rootClass, typeArgumentsSerializers, SerializersKt__SerializersKt::serializerByKClassImpl$lambda$1$SerializersKt__SerializersKt);
                if (kSerializer4 == null) {
                    kSerializer4 = $this$serializerByKClassImpl.getContextual(rootClass, typeArgumentsSerializers);
                }
                kSerializer3 = kSerializer4;
            }
            catch (IndexOutOfBoundsException e) {
                throw new SerializationException("Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters", e);
            }
            kSerializer2 = kSerializer3;
        }
        KSerializer<? extends Object> kSerializer5 = serializer = kSerializer2;
        if (kSerializer5 != null) {
            KSerializer<? extends Object> $this$cast$iv = kSerializer5;
            boolean $i$f$cast = false;
            kSerializer = SerializersKt__SerializersKt.nullable$SerializersKt__SerializersKt($this$cast$iv, isNullable);
        } else {
            kSerializer = null;
        }
        return kSerializer;
    }

    @Nullable
    public static final List<KSerializer<Object>> serializersForParameters(@NotNull SerializersModule $this$serializersForParameters, @NotNull List<? extends KType> typeArguments, boolean failOnMissingTypeArgSerializer) {
        List list;
        KType it;
        Collection collection;
        Iterable $this$mapTo$iv$iv;
        boolean $i$f$mapTo;
        Collection destination$iv$iv;
        boolean $i$f$map;
        Iterable $this$map$iv;
        Intrinsics.checkNotNullParameter($this$serializersForParameters, "<this>");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (failOnMissingTypeArgSerializer) {
            $this$map$iv = typeArguments;
            $i$f$map = false;
            Iterable iterable = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                KType kType = (KType)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                collection.add(SerializersKt.serializer($this$serializersForParameters, it));
            }
            list = (List)destination$iv$iv;
        } else {
            $this$map$iv = typeArguments;
            $i$f$map = false;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                it = (KType)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                KSerializer<Object> kSerializer = SerializersKt.serializerOrNull($this$serializersForParameters, it);
                if (kSerializer == null) {
                    return null;
                }
                collection.add(kSerializer);
            }
            list = (List)destination$iv$iv;
        }
        List serializers = list;
        return serializers;
    }

    @InternalSerializationApi
    @NotNull
    public static final <T> KSerializer<T> serializer(@NotNull KClass<T> $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        KSerializer<T> kSerializer = SerializersKt.serializerOrNull($this$serializer);
        if (kSerializer == null) {
            Platform_commonKt.serializerNotRegistered($this$serializer);
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @InternalSerializationApi
    @Nullable
    public static final <T> KSerializer<T> serializerOrNull(@NotNull KClass<T> $this$serializerOrNull) {
        Intrinsics.checkNotNullParameter($this$serializerOrNull, "<this>");
        KSerializer<T> kSerializer = PlatformKt.compiledSerializerImpl($this$serializerOrNull);
        if (kSerializer == null) {
            kSerializer = PrimitivesKt.builtinSerializerOrNull($this$serializerOrNull);
        }
        return kSerializer;
    }

    @Nullable
    public static final KSerializer<? extends Object> parametrizedSerializerOrNull(@NotNull KClass<Object> $this$parametrizedSerializerOrNull, @NotNull List<? extends KSerializer<Object>> serializers, @NotNull Function0<? extends KClassifier> elementClassifierIfArray) {
        Intrinsics.checkNotNullParameter($this$parametrizedSerializerOrNull, "<this>");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(elementClassifierIfArray, "elementClassifierIfArray");
        KSerializer<? extends Object> kSerializer = SerializersKt__SerializersKt.builtinParametrizedSerializer$SerializersKt__SerializersKt($this$parametrizedSerializerOrNull, serializers, elementClassifierIfArray);
        if (kSerializer == null) {
            kSerializer = SerializersKt__SerializersKt.compiledParametrizedSerializer$SerializersKt__SerializersKt($this$parametrizedSerializerOrNull, serializers);
        }
        return kSerializer;
    }

    private static final KSerializer<? extends Object> compiledParametrizedSerializer$SerializersKt__SerializersKt(KClass<Object> $this$compiledParametrizedSerializer, List<? extends KSerializer<Object>> serializers) {
        Collection $this$toTypedArray$iv = serializers;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        KSerializer[] kSerializerArray = thisCollection$iv.toArray(new KSerializer[0]);
        return PlatformKt.constructSerializerForGivenTypeArgs($this$compiledParametrizedSerializer, Arrays.copyOf(kSerializerArray, kSerializerArray.length));
    }

    private static final KSerializer<? extends Object> builtinParametrizedSerializer$SerializersKt__SerializersKt(KClass<Object> $this$builtinParametrizedSerializer, List<? extends KSerializer<Object>> serializers, Function0<? extends KClassifier> elementClassifierIfArray) {
        KSerializer<Object> kSerializer;
        KClass<Object> kClass = $this$builtinParametrizedSerializer;
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Collection.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(ArrayList.class))) {
            kSerializer = (KSerializer<Map.Entry<Object, Object>>)new ArrayListSerializer<Object>(serializers.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashSet.class))) {
            kSerializer = new HashSetSerializer<Object>(serializers.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashSet.class))) {
            kSerializer = new LinkedHashSetSerializer<Object>(serializers.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
            kSerializer = new HashMapSerializer<Object, Object>(serializers.get(0), serializers.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashMap.class))) {
            kSerializer = new LinkedHashMapSerializer<Object, Object>(serializers.get(0), serializers.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.Entry.class))) {
            kSerializer = BuiltinSerializersKt.MapEntrySerializer(serializers.get(0), serializers.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Pair.class))) {
            kSerializer = BuiltinSerializersKt.PairSerializer(serializers.get(0), serializers.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Triple.class))) {
            kSerializer = BuiltinSerializersKt.TripleSerializer(serializers.get(0), serializers.get(1), serializers.get(2));
        } else if (PlatformKt.isReferenceArray($this$builtinParametrizedSerializer)) {
            KClassifier kClassifier = elementClassifierIfArray.invoke();
            Intrinsics.checkNotNull(kClassifier, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            kSerializer = BuiltinSerializersKt.ArraySerializer((KClass)kClassifier, serializers.get(0));
        } else {
            kSerializer = null;
        }
        return kSerializer;
    }

    private static final <T> KSerializer<T> nullable$SerializersKt__SerializersKt(KSerializer<T> $this$nullable, boolean shouldBeNullable) {
        if (shouldBeNullable) {
            return BuiltinSerializersKt.getNullable($this$nullable);
        }
        Intrinsics.checkNotNull($this$nullable, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return $this$nullable;
    }

    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull String forClass) {
        Intrinsics.checkNotNullParameter(forClass, "forClass");
        throw new SerializationException(Platform_commonKt.notRegisteredMessage(forClass));
    }

    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull SerializersModule module, @NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        KSerializer kSerializer = SerializersModule.getContextual$default(module, kClass, null, 2, null);
        if (kSerializer == null) {
            Platform_commonKt.serializerNotRegistered(kClass);
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull SerializersModule module, @NotNull KClass<?> kClass, @NotNull KSerializer<?>[] argSerializers) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
        KSerializer<?> kSerializer = module.getContextual(kClass, ArraysKt.asList(argSerializers));
        if (kSerializer == null) {
            Platform_commonKt.serializerNotRegistered(kClass);
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @PublishedApi
    @NotNull
    public static final KSerializer<?> moduleThenPolymorphic(@NotNull SerializersModule module, @NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        KSerializer kSerializer = SerializersModule.getContextual$default(module, kClass, null, 2, null);
        if (kSerializer == null) {
            kSerializer = new PolymorphicSerializer(kClass);
        }
        return kSerializer;
    }

    @PublishedApi
    @NotNull
    public static final KSerializer<?> moduleThenPolymorphic(@NotNull SerializersModule module, @NotNull KClass<?> kClass, @NotNull KSerializer<?>[] argSerializers) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
        KSerializer kSerializer = module.getContextual(kClass, ArraysKt.asList(argSerializers));
        if (kSerializer == null) {
            kSerializer = new PolymorphicSerializer(kClass);
        }
        return kSerializer;
    }

    private static final KClassifier serializerByKTypeImpl$lambda$0$SerializersKt__SerializersKt(List $typeArguments) {
        Intrinsics.checkNotNullParameter($typeArguments, "$typeArguments");
        return ((KType)$typeArguments.get(0)).getClassifier();
    }

    private static final KClassifier serializerByKClassImpl$lambda$1$SerializersKt__SerializersKt() {
        throw new SerializationException("It is not possible to retrieve an array serializer using KClass alone, use KType instead or ArraySerializer factory");
    }
}

