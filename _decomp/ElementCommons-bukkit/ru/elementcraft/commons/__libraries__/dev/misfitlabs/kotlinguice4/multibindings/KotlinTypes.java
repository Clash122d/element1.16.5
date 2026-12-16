// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Types;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 2 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0013¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/dev/misfitlabs/kotlinguice4/multibindings/KotlinTypes;", "", "()V", "collectionOf", "Ljava/lang/reflect/ParameterizedType;", "elementType", "Ljava/lang/reflect/Type;", "collectionOf$kotlin_guice", "mapOf", "keyType", "valueType", "mapOf$kotlin_guice", "mutableCollectionOf", "mutableCollectionOf$kotlin_guice", "mutableMapOf", "mutableMapOf$kotlin_guice", "mutableSetOf", "mutableSetOf$kotlin_guice", "setOf", "setOf$kotlin_guice", "kotlin-guice" })
public final class KotlinTypes
{
    @NotNull
    public static final KotlinTypes INSTANCE;
    
    @NotNull
    public final ParameterizedType collectionOf$kotlin_guice(@NotNull final Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Collection.class, Types.subtypeOf(elementType));
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026s.subtypeOf(elementType))");
        return parameterizedType;
    }
    
    @NotNull
    public final ParameterizedType mutableCollectionOf$kotlin_guice(@NotNull final Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Collection.class, elementType);
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026             elementType)");
        return parameterizedType;
    }
    
    @NotNull
    public final ParameterizedType setOf$kotlin_guice(@NotNull final Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Set.class, Types.subtypeOf(elementType));
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026s.subtypeOf(elementType))");
        return parameterizedType;
    }
    
    @NotNull
    public final ParameterizedType mutableSetOf$kotlin_guice(@NotNull final Type elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Set.class, elementType);
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026             elementType)");
        return parameterizedType;
    }
    
    @NotNull
    public final ParameterizedType mapOf$kotlin_guice(@NotNull final Type keyType, @NotNull final Type valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Map.class, keyType, Types.subtypeOf(valueType));
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026pes.subtypeOf(valueType))");
        return parameterizedType;
    }
    
    @NotNull
    public final ParameterizedType mutableMapOf$kotlin_guice(@NotNull final Type keyType, @NotNull final Type valueType) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        final ParameterizedType parameterizedType = Types.newParameterizedType(Map.class, keyType, valueType);
        Intrinsics.checkNotNullExpressionValue(parameterizedType, "Types.newParameterizedTy\u2026               valueType)");
        return parameterizedType;
    }
    
    private KotlinTypes() {
    }
    
    static {
        INSTANCE = new KotlinTypes();
    }
}
