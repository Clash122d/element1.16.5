// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Types;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.util.Collection;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\u001a(\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a.\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00060\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a.\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\b0\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00060\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a(\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u000b0\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a.\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00060\u000b0\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a.\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\b0\u000b0\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a(\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u000f0\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a(\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\b0\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a(\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00120\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000¨\u0006\u0013" }, d2 = { "collectionOf", "Lru/elementcraft/commons/__libraries__/com/google/inject/TypeLiteral;", "", "T", "elementType", "collectionOfJakartaProvidersOf", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "collectionOfProvidersOf", "Lru/elementcraft/commons/__libraries__/com/google/inject/Provider;", "jakartaProviderOf", "mutableCollectionOf", "", "mutableCollectionOfJakartaProvidersOf", "mutableCollectionOfProvidersOf", "mutableSetOf", "", "providerOf", "setOf", "", "kotlin-guice" })
public final class KotlinMultibinderKt
{
    @NotNull
    public static final <T> TypeLiteral<Set<T>> setOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = elementType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "elementType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.setOf$kotlin_guice(type));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Set<T>>");
        }
        return (TypeLiteral<Set<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<T>> collectionOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = elementType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "elementType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.collectionOf$kotlin_guice(type));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Collection<T>>");
        }
        return (TypeLiteral<Collection<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Provider<T>> providerOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final TypeLiteral<?> value = TypeLiteral.get(Types.providerOf(elementType.getType()));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<com.google.inject.Provider<T>>");
        }
        return (TypeLiteral<Provider<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<Provider<T>>> collectionOfProvidersOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(elementType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(elementType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.collectionOf$kotlin_guice(provider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Collection<com.google.inject.Provider<T>>>");
        }
        return (TypeLiteral<Collection<Provider<T>>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> collectionOfJakartaProvidersOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(elementType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(elementType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.collectionOf$kotlin_guice(jakartaProvider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.Collection<jakarta.inject.Provider<T>>>");
        }
        return (TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Set<T>> mutableSetOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = elementType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "elementType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableSetOf$kotlin_guice(type));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableSet<T>>");
        }
        return (TypeLiteral<Set<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<T>> mutableCollectionOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type type = elementType.getType();
        Intrinsics.checkNotNullExpressionValue(type, "elementType.type");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableCollectionOf$kotlin_guice(type));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableCollection<T>>");
        }
        return (TypeLiteral<Collection<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>> jakartaProviderOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final TypeLiteral<?> value = TypeLiteral.get(Types.jakartaProviderOf(elementType.getType()));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<jakarta.inject.Provider<T>>");
        }
        return (TypeLiteral<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<Provider<T>>> mutableCollectionOfProvidersOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final ParameterizedType provider = Types.providerOf(elementType.getType());
        Intrinsics.checkNotNullExpressionValue(provider, "Types.providerOf(elementType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableCollectionOf$kotlin_guice(provider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableCollection<com.google.inject.Provider<T>>>");
        }
        return (TypeLiteral<Collection<Provider<T>>>)value;
    }
    
    @NotNull
    public static final <T> TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>> mutableCollectionOfJakartaProvidersOf(@NotNull final TypeLiteral<T> elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final KotlinTypes instance = KotlinTypes.INSTANCE;
        final Type jakartaProvider = Types.jakartaProviderOf(elementType.getType());
        Intrinsics.checkNotNullExpressionValue(jakartaProvider, "Types.jakartaProviderOf(elementType.type)");
        final TypeLiteral<?> value = TypeLiteral.get(instance.mutableCollectionOf$kotlin_guice(jakartaProvider));
        if (value == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.google.inject.TypeLiteral<kotlin.collections.MutableCollection<jakarta.inject.Provider<T>>>");
        }
        return (TypeLiteral<Collection<ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<T>>>)value;
    }
}
