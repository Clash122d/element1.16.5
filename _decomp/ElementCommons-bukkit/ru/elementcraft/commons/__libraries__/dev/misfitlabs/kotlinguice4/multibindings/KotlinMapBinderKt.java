// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import java.util.Collection;
import java.util.Set;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Types;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import kotlin.PublishedApi;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\u001aH\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aH\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aB\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00050\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0001\u001aN\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\r0\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\r0\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aH\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aH\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u0011\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u00120\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u0013\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u00120\u000b0\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aB\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00050\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aH\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u0017\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u00180\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u0019\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u00180\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u001a\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00040\u001b0\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aN\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u001b0\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000\u001aH\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t0\u00150\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0001H\u0000¨\u0006\u001e" }, d2 = { "entryOfJakartaProviderOf", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "", "K", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "V", "keyType", "valueType", "entryOfProviderOf", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "mapOf", "", "mapOfCollectionOfJakartaProviderOf", "", "mapOfCollectionOfProviderOf", "mapOfJakartaProviderOf", "mapOfProviderOf", "mapOfSetOfJakartaProviderOf", "", "mapOfSetOfProviderOf", "mutableMapOf", "", "mutableMapOfJakartaProviderOf", "mutableMapOfMutableCollectionOfJakartaProviderOf", "", "mutableMapOfMutableCollectionOfProviderOf", "mutableMapOfMutableSetOfJakartaProviderOf", "", "mutableMapOfMutableSetOfProviderOf", "mutableMapOfProviderOf", "kotlin-guice" })
public final class KotlinMapBinderKt
{
    @PublishedApi
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, V>> mapOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final Type type2 = valueType.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "valueType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, type2));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, V>>");
        }
        return (TypeLiteral<Map<K, V>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Provider<V>>> mapOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, provider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, com.google.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map<K, Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> mapOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final Type providerType = Types.jakartaProviderOf(valueType.getType());
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type2 = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "keyType.type");
        final Type type3 = providerType;
        Intrinsics.checkNotNullExpressionValue(type3, "providerType");
        final ParameterizedType type = instance.mapOf$kotlin_guice(type2, type3);
        final TypeLiteral<?> value = TypeLiteral.get(type);
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, jakarta.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Set<Provider<V>>>> mapOfSetOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, instance2.setOf$kotlin_guice(provider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, kotlin.collections.Set<com.google.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Set<Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mapOfSetOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, instance2.setOf$kotlin_guice(jakartaProvider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, kotlin.collections.Set<jakarta.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Collection<Provider<V>>>> mapOfCollectionOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, instance2.collectionOf$kotlin_guice(provider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, kotlin.collections.Collection<com.google.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Collection<Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mapOfCollectionOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mapOf$kotlin_guice(type, instance2.collectionOf$kotlin_guice(jakartaProvider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map<K, kotlin.collections.Collection<jakarta.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map.Entry<K, Provider<V>>> entryOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final TypeLiteral<?> value = TypeLiteral.get(Types.newParameterizedTypeWithOwner(Map.class, Map.Entry.class, keyType.getType(), Types.providerOf(valueType.getType())));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map.Entry<K, com.google.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map.Entry<K, Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> entryOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final TypeLiteral<?> value = TypeLiteral.get(Types.newParameterizedTypeWithOwner(Map.class, Map.Entry.class, keyType.getType(), Types.jakartaProviderOf(valueType.getType())));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Map.Entry<K, jakarta.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map.Entry<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, V>> mutableMapOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final Type type2 = valueType.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "valueType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, type2));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, V>>");
        }
        return (TypeLiteral<Map<K, V>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Provider<V>>> mutableMapOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, provider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, com.google.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map<K, Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>> mutableMapOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final Type jakartaProvider = Types.jakartaProviderOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, jakartaProvider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, jakarta.inject.Provider<V>>>");
        }
        return (TypeLiteral<Map<K, ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Set<Provider<V>>>> mutableMapOfMutableSetOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, instance2.mutableSetOf$kotlin_guice(provider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, kotlin.collections.MutableSet<com.google.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Set<Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mutableMapOfMutableSetOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, instance2.mutableSetOf$kotlin_guice(jakartaProvider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, kotlin.collections.MutableSet<jakarta.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Set<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Collection<Provider<V>>>> mutableMapOfMutableCollectionOfProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, instance2.mutableCollectionOf$kotlin_guice(provider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, kotlin.collections.MutableCollection<com.google.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Collection<Provider<V>>>>)value;
    }
    
    @NotNull
    public static final <K, V> TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>> mutableMapOfMutableCollectionOfJakartaProviderOf(@NotNull final TypeLiteral<K> keyType, @NotNull final TypeLiteral<V> valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = keyType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "keyType.type");
        final KotlinTypes instance2 = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(valueType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(valueType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableMapOf$kotlin_guice(type, instance2.mutableCollectionOf$kotlin_guice(jakartaProvider)));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableMap<K, kotlin.collections.MutableCollection<jakarta.inject.Provider<V>>>>");
        }
        return (TypeLiteral<Map<K, Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<V>>>>)value;
    }
}
