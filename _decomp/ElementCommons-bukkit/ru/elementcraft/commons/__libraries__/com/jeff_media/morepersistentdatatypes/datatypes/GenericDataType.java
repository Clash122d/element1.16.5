// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.function.Function;
import org.bukkit.persistence.PersistentDataType;

public class GenericDataType<T, Z> implements PersistentDataType<T, Z>
{
    private static final Class<?>[] ALLOWED_TYPES;
    private final Class<T> primitiveType;
    private final Class<Z> complexType;
    private final Function<T, Z> toComplex;
    private final Function<Z, T> toPrimitive;
    
    public GenericDataType(final Class<T> primitiveType, final Class<Z> complexType, final Function<T, Z> toComplex, final Function<Z, T> toPrimitive) {
        if (Arrays.stream(GenericDataType.ALLOWED_TYPES).noneMatch(clazz -> clazz.equals(primitiveType))) {
            throw new IllegalArgumentException(String.format("Not a valid primitive type: %s. Valid primitive types are: %s", primitiveType.getName(), Arrays.stream(GenericDataType.ALLOWED_TYPES).map((Function<? super Class<?>, ?>)Class::getSimpleName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "))));
        }
        this.primitiveType = primitiveType;
        this.complexType = complexType;
        this.toComplex = toComplex;
        this.toPrimitive = toPrimitive;
    }
    
    @NotNull
    public Class<T> getPrimitiveType() {
        return this.primitiveType;
    }
    
    @NotNull
    public Class<Z> getComplexType() {
        return this.complexType;
    }
    
    @NotNull
    public T toPrimitive(@NotNull final Z z, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        return this.toPrimitive.apply(z);
    }
    
    @NotNull
    public Z fromPrimitive(@NotNull final T t, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        return this.toComplex.apply(t);
    }
    
    static {
        ALLOWED_TYPES = new Class[] { Byte.class, byte[].class, Double.class, Float.class, Integer.class, int[].class, Long.class, long[].class, Short.class, String.class, PersistentDataContainer.class, PersistentDataContainer[].class };
    }
}
