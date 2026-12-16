// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ByteFunction;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Reference2BooleanFunction<K> extends Function<K, Boolean>, Predicate<K>
{
    default boolean test(final K operand) {
        return this.getBoolean(operand);
    }
    
    default boolean put(final K key, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    boolean getBoolean(final Object p0);
    
    default boolean getOrDefault(final Object key, final boolean defaultValue) {
        final boolean v;
        return ((v = this.getBoolean(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default boolean removeBoolean(final Object key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Boolean put(final K key, final Boolean value) {
        final K k = key;
        final boolean containsKey = this.containsKey(k);
        final boolean v = this.put(k, (boolean)value);
        return containsKey ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean get(final Object key) {
        final Object k = key;
        final boolean v;
        return ((v = this.getBoolean(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean getOrDefault(final Object key, final Boolean defaultValue) {
        final Object k = key;
        final boolean v = this.getBoolean(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Boolean remove(final Object key) {
        final Object k = key;
        return this.containsKey(k) ? Boolean.valueOf(this.removeBoolean(k)) : null;
    }
    
    default void defaultReturnValue(final boolean rv) {
        throw new UnsupportedOperationException();
    }
    
    default boolean defaultReturnValue() {
        return false;
    }
    
    @Deprecated
    default <T> java.util.function.Function<K, T> andThen(final java.util.function.Function<? super Boolean, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Reference2ByteFunction<K> andThenByte(final Boolean2ByteFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Byte2BooleanFunction composeByte(final Byte2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2ShortFunction<K> andThenShort(final Boolean2ShortFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Short2BooleanFunction composeShort(final Short2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2IntFunction<K> andThenInt(final Boolean2IntFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Int2BooleanFunction composeInt(final Int2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2LongFunction<K> andThenLong(final Boolean2LongFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Long2BooleanFunction composeLong(final Long2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2CharFunction<K> andThenChar(final Boolean2CharFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Char2BooleanFunction composeChar(final Char2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2FloatFunction<K> andThenFloat(final Boolean2FloatFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Float2BooleanFunction composeFloat(final Float2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default Reference2DoubleFunction<K> andThenDouble(final Boolean2DoubleFunction after) {
        return k -> after.get(this.getBoolean(k));
    }
    
    default Double2BooleanFunction composeDouble(final Double2ReferenceFunction<K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default <T> Reference2ObjectFunction<K, T> andThenObject(final Boolean2ObjectFunction<? extends T> after) {
        return (Reference2ObjectFunction<K, T>)(k -> after.get(this.getBoolean(k)));
    }
    
    default <T> Object2BooleanFunction<T> composeObject(final Object2ReferenceFunction<? super T, ? extends K> before) {
        return k -> this.getBoolean(before.get(k));
    }
    
    default <T> Reference2ReferenceFunction<K, T> andThenReference(final Boolean2ReferenceFunction<? extends T> after) {
        return (Reference2ReferenceFunction<K, T>)(k -> after.get(this.getBoolean(k)));
    }
    
    default <T> Reference2BooleanFunction<T> composeReference(final Reference2ReferenceFunction<? super T, ? extends K> before) {
        return k -> this.getBoolean(before.get(k));
    }
}
