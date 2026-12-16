/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.serialization;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=5, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0002\u00a2\u0006\u0002\b\n\u001a-\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\b\u001a\u00020\tH\u0002\u00a2\u0006\u0002\b\r\u001aG\u0010\u000e\u001a\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010\u0001\"\b\b\u0000\u0010\u000f*\u00020\u0002*\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\f2\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0012H\u0002\u00a2\u0006\u0002\b\u0013\u001a)\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0002\u00a2\u0006\u0002\b\u0016\u001a\u0015\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\f*\u00020\u0004H\u0002\u00a2\u0006\u0002\b\u0018\u00a8\u0006\u0019"}, d2={"serializer", "Lkotlinx/serialization/KSerializer;", "", "type", "Ljava/lang/reflect/Type;", "serializerOrNull", "Lkotlinx/serialization/modules/SerializersModule;", "serializerByJavaTypeImpl", "failOnMissingTypeArgSerializer", "", "serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt", "typeSerializer", "Ljava/lang/Class;", "typeSerializer$SerializersKt__SerializersJvmKt", "reflectiveOrContextual", "T", "jClass", "typeArgumentsSerializers", "", "reflectiveOrContextual$SerializersKt__SerializersJvmKt", "genericArraySerializer", "Ljava/lang/reflect/GenericArrayType;", "genericArraySerializer$SerializersKt__SerializersJvmKt", "prettyClass", "prettyClass$SerializersKt__SerializersJvmKt", "kotlinx-serialization-core"}, xs="kotlinx/serialization/SerializersKt")
@SourceDebugExtension(value={"SMAP\nSerializersJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n11102#2:202\n11437#2,3:203\n1557#3:206\n1628#3,3:207\n37#4,2:210\n1#5:212\n*S KotlinDebug\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n*L\n113#1:202\n113#1:203,3\n140#1:206\n140#1:207,3\n169#1:210,2\n*E\n"})
final class SerializersKt__SerializersJvmKt {
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull Type type2) {
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), type2);
    }

    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull Type type2) {
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt.serializerOrNull(SerializersModuleBuildersKt.EmptySerializersModule(), type2);
    }

    @NotNull
    public static final KSerializer<Object> serializer(@NotNull SerializersModule $this$serializer, @NotNull Type type2) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        Intrinsics.checkNotNullParameter(type2, "type");
        KSerializer<Object> kSerializer = SerializersKt__SerializersJvmKt.serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt($this$serializer, type2, true);
        if (kSerializer == null) {
            PlatformKt.serializerNotRegistered(SerializersKt__SerializersJvmKt.prettyClass$SerializersKt__SerializersJvmKt(type2));
            throw new KotlinNothingValueException();
        }
        return kSerializer;
    }

    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull SerializersModule $this$serializerOrNull, @NotNull Type type2) {
        Intrinsics.checkNotNullParameter($this$serializerOrNull, "<this>");
        Intrinsics.checkNotNullParameter(type2, "type");
        return SerializersKt__SerializersJvmKt.serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt($this$serializerOrNull, type2, false);
    }

    /*
     * WARNING - void declaration
     */
    private static final KSerializer<Object> serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(SerializersModule $this$serializerByJavaTypeImpl, Type type2, boolean failOnMissingTypeArgSerializer) {
        KSerializer<Object> kSerializer;
        Type type3 = type2;
        if (type3 instanceof GenericArrayType) {
            kSerializer = SerializersKt__SerializersJvmKt.genericArraySerializer$SerializersKt__SerializersJvmKt($this$serializerByJavaTypeImpl, (GenericArrayType)type2, failOnMissingTypeArgSerializer);
        } else if (type3 instanceof Class) {
            kSerializer = SerializersKt__SerializersJvmKt.typeSerializer$SerializersKt__SerializersJvmKt($this$serializerByJavaTypeImpl, (Class)type2, failOnMissingTypeArgSerializer);
        } else if (type3 instanceof ParameterizedType) {
            List list;
            Object it;
            Collection collection;
            Type[] $this$mapTo$iv$iv;
            boolean $i$f$mapTo;
            Iterable destination$iv$iv;
            boolean $i$f$map;
            Type[] $this$map$iv;
            Type type4 = ((ParameterizedType)type2).getRawType();
            Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type java.lang.Class<*>");
            Class rootClass = (Class)type4;
            Type[] args = ((ParameterizedType)type2).getActualTypeArguments();
            if (failOnMissingTypeArgSerializer) {
                Intrinsics.checkNotNull(args);
                $this$map$iv = args;
                $i$f$map = false;
                Type[] typeArray = $this$map$iv;
                destination$iv$iv = new ArrayList($this$map$iv.length);
                $i$f$mapTo = false;
                int n = $this$mapTo$iv$iv.length;
                for (int j = 0; j < n; ++j) {
                    Type item$iv$iv;
                    Type type5 = item$iv$iv = $this$mapTo$iv$iv[j];
                    collection = destination$iv$iv;
                    boolean bl = false;
                    Intrinsics.checkNotNull(it);
                    collection.add(SerializersKt.serializer($this$serializerByJavaTypeImpl, (Type)it));
                }
                list = (List)destination$iv$iv;
            } else {
                Intrinsics.checkNotNull(args);
                $this$map$iv = args;
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList($this$map$iv.length);
                $i$f$mapTo = false;
                for (Type item$iv$iv : $this$mapTo$iv$iv) {
                    it = item$iv$iv;
                    collection = destination$iv$iv;
                    boolean bl = false;
                    Intrinsics.checkNotNull(it);
                    KSerializer<Object> kSerializer2 = SerializersKt.serializerOrNull($this$serializerByJavaTypeImpl, (Type)it);
                    if (kSerializer2 == null) {
                        return null;
                    }
                    collection.add(kSerializer2);
                }
                list = (List)destination$iv$iv;
            }
            List argsSerializers = list;
            if (Set.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer3 = BuiltinSerializersKt.SetSerializer((KSerializer)argsSerializers.get(0));
                kSerializer = kSerializer3;
                Intrinsics.checkNotNull(kSerializer3, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else if (List.class.isAssignableFrom(rootClass) || Collection.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer4 = BuiltinSerializersKt.ListSerializer((KSerializer)argsSerializers.get(0));
                kSerializer = kSerializer4;
                Intrinsics.checkNotNull(kSerializer4, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else if (Map.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer5 = BuiltinSerializersKt.MapSerializer((KSerializer)argsSerializers.get(0), (KSerializer)argsSerializers.get(1));
                kSerializer = kSerializer5;
                Intrinsics.checkNotNull(kSerializer5, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else if (Map.Entry.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer6 = BuiltinSerializersKt.MapEntrySerializer((KSerializer)argsSerializers.get(0), (KSerializer)argsSerializers.get(1));
                kSerializer = kSerializer6;
                Intrinsics.checkNotNull(kSerializer6, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else if (Pair.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer7 = BuiltinSerializersKt.PairSerializer((KSerializer)argsSerializers.get(0), (KSerializer)argsSerializers.get(1));
                kSerializer = kSerializer7;
                Intrinsics.checkNotNull(kSerializer7, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else if (Triple.class.isAssignableFrom(rootClass)) {
                KSerializer kSerializer8 = BuiltinSerializersKt.TripleSerializer((KSerializer)argsSerializers.get(0), (KSerializer)argsSerializers.get(1), (KSerializer)argsSerializers.get(2));
                kSerializer = kSerializer8;
                Intrinsics.checkNotNull(kSerializer8, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            } else {
                void $this$mapTo$iv$iv2;
                Iterable $this$map$iv2 = argsSerializers;
                boolean $i$f$map2 = false;
                destination$iv$iv = $this$map$iv2;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                boolean $i$f$mapTo2 = false;
                for (Type item$iv$iv : $this$mapTo$iv$iv2) {
                    it = (KSerializer)((Object)item$iv$iv);
                    collection = destination$iv$iv2;
                    boolean bl = false;
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
                    collection.add(it);
                }
                List varargs = (List)destination$iv$iv2;
                kSerializer = SerializersKt__SerializersJvmKt.reflectiveOrContextual$SerializersKt__SerializersJvmKt($this$serializerByJavaTypeImpl, rootClass, varargs);
            }
        } else if (type3 instanceof WildcardType) {
            Type[] typeArray = ((WildcardType)type2).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(typeArray, "getUpperBounds(...)");
            Object object = ArraysKt.first((Object[])typeArray);
            Intrinsics.checkNotNullExpressionValue(object, "first(...)");
            kSerializer = SerializersKt__SerializersJvmKt.serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt$default($this$serializerByJavaTypeImpl, (Type)object, false, 2, null);
        } else {
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type2 + " has type " + Reflection.getOrCreateKotlinClass(type2.getClass()));
        }
        return kSerializer;
    }

    static /* synthetic */ KSerializer serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt$default(SerializersModule serializersModule, Type type2, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return SerializersKt__SerializersJvmKt.serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(serializersModule, type2, bl);
    }

    private static final KSerializer<Object> typeSerializer$SerializersKt__SerializersJvmKt(SerializersModule $this$typeSerializer, Class<?> type2, boolean failOnMissingTypeArgSerializer) {
        KSerializer<Object> kSerializer;
        if (type2.isArray() && !type2.getComponentType().isPrimitive()) {
            KSerializer<Object> kSerializer2;
            Class<?> clazz = type2.getComponentType();
            Intrinsics.checkNotNullExpressionValue(clazz, "getComponentType(...)");
            Class<?> eType = clazz;
            if (failOnMissingTypeArgSerializer) {
                kSerializer2 = SerializersKt.serializer($this$typeSerializer, eType);
            } else {
                kSerializer2 = SerializersKt.serializerOrNull($this$typeSerializer, eType);
                if (kSerializer2 == null) {
                    return null;
                }
            }
            KSerializer<Object> s = kSerializer2;
            KClass<?> kClass = JvmClassMappingKt.getKotlinClass(eType);
            Intrinsics.checkNotNull(kClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            KSerializer<Object[]> arraySerializer = BuiltinSerializersKt.ArraySerializer(kClass, s);
            Intrinsics.checkNotNull(arraySerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            kSerializer = arraySerializer;
        } else {
            Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            kSerializer = SerializersKt__SerializersJvmKt.reflectiveOrContextual$SerializersKt__SerializersJvmKt($this$typeSerializer, type2, CollectionsKt.emptyList());
        }
        return kSerializer;
    }

    private static final <T> KSerializer<T> reflectiveOrContextual$SerializersKt__SerializersJvmKt(SerializersModule $this$reflectiveOrContextual, Class<T> jClass, List<? extends KSerializer<Object>> typeArgumentsSerializers) {
        Collection $this$toTypedArray$iv = typeArgumentsSerializers;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        KSerializer[] kSerializerArray = thisCollection$iv.toArray(new KSerializer[0]);
        KSerializer<T> kSerializer = PlatformKt.constructSerializerForGivenTypeArgs(jClass, Arrays.copyOf(kSerializerArray, kSerializerArray.length));
        if (kSerializer != null) {
            KSerializer<T> it = kSerializer;
            boolean bl = false;
            return it;
        }
        KClass<T> kClass = JvmClassMappingKt.getKotlinClass(jClass);
        KSerializer kSerializer2 = PrimitivesKt.builtinSerializerOrNull(kClass);
        if (kSerializer2 == null && (kSerializer2 = $this$reflectiveOrContextual.getContextual(kClass, typeArgumentsSerializers)) == null) {
            kSerializer2 = jClass.isInterface() ? (KSerializer)new PolymorphicSerializer<T>(JvmClassMappingKt.getKotlinClass(jClass)) : null;
        }
        return kSerializer2;
    }

    private static final KSerializer<Object> genericArraySerializer$SerializersKt__SerializersJvmKt(SerializersModule $this$genericArraySerializer, GenericArrayType type2, boolean failOnMissingTypeArgSerializer) {
        KClass kClass;
        KSerializer<Object> kSerializer;
        Type type3;
        Type it = type2.getGenericComponentType();
        boolean bl = false;
        if (it instanceof WildcardType) {
            Type[] typeArray = ((WildcardType)it).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(typeArray, "getUpperBounds(...)");
            type3 = (Type)ArraysKt.first((Object[])typeArray);
        } else {
            type3 = it;
        }
        Type eType = type3;
        if (failOnMissingTypeArgSerializer) {
            Intrinsics.checkNotNull(eType);
            kSerializer = SerializersKt.serializer($this$genericArraySerializer, eType);
        } else {
            Intrinsics.checkNotNull(eType);
            kSerializer = SerializersKt.serializerOrNull($this$genericArraySerializer, eType);
            if (kSerializer == null) {
                return null;
            }
        }
        KSerializer<Object> serializer = kSerializer;
        Type type4 = eType;
        if (type4 instanceof ParameterizedType) {
            Type type5 = ((ParameterizedType)eType).getRawType();
            Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type java.lang.Class<*>");
            kClass = JvmClassMappingKt.getKotlinClass((Class)type5);
        } else if (type4 instanceof KClass) {
            kClass = (KClass)((Object)eType);
        } else {
            throw new IllegalStateException("unsupported type in GenericArray: " + Reflection.getOrCreateKotlinClass(eType.getClass()));
        }
        KClass kClass2 = kClass;
        Intrinsics.checkNotNull(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        KClass kclass = kClass2;
        KSerializer<Object[]> kSerializer2 = BuiltinSerializersKt.ArraySerializer(kclass, serializer);
        Intrinsics.checkNotNull(kSerializer2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return kSerializer2;
    }

    private static final Class<?> prettyClass$SerializersKt__SerializersJvmKt(Type $this$prettyClass) {
        Class<?> clazz;
        Type it = $this$prettyClass;
        if (it instanceof Class) {
            clazz = (Class<?>)it;
        } else if (it instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType)it).getRawType();
            Intrinsics.checkNotNullExpressionValue(type2, "getRawType(...)");
            clazz = SerializersKt__SerializersJvmKt.prettyClass$SerializersKt__SerializersJvmKt(type2);
        } else if (it instanceof WildcardType) {
            Type[] typeArray = ((WildcardType)it).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(typeArray, "getUpperBounds(...)");
            Object object = ArraysKt.first((Object[])typeArray);
            Intrinsics.checkNotNullExpressionValue(object, "first(...)");
            clazz = SerializersKt__SerializersJvmKt.prettyClass$SerializersKt__SerializersJvmKt((Type)object);
        } else if (it instanceof GenericArrayType) {
            Type type3 = ((GenericArrayType)it).getGenericComponentType();
            Intrinsics.checkNotNullExpressionValue(type3, "getGenericComponentType(...)");
            clazz = SerializersKt__SerializersJvmKt.prettyClass$SerializersKt__SerializersJvmKt(type3);
        } else {
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + it + " has type " + Reflection.getOrCreateKotlinClass(it.getClass()));
        }
        return clazz;
    }
}

