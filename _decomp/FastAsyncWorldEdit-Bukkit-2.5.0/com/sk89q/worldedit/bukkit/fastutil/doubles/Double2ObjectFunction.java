// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.doubles;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ByteFunction;
import java.util.function.DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Double2ObjectFunction<V> extends Function<Double, V>, DoubleFunction<V>
{
    default V apply(final double operand) {
        return this.get(operand);
    }
    
    default V put(final double key, final V value) {
        throw new UnsupportedOperationException();
    }
    
    V get(final double p0);
    
    default V getOrDefault(final double key, final V defaultValue) {
        final V v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default V remove(final double key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default V put(final Double key, final V value) {
        final double k = key;
        final boolean containsKey = this.containsKey(k);
        final V v = this.put(k, value);
        return containsKey ? v : null;
    }
    
    @Deprecated
    default V get(final Object key) {
        if (key == null) {
            return null;
        }
        final double k = (double)key;
        final V v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? v : null;
    }
    
    @Deprecated
    default V getOrDefault(final Object key, final V defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final double k = (double)key;
        final V v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? v : defaultValue;
    }
    
    @Deprecated
    default V remove(final Object key) {
        if (key == null) {
            return null;
        }
        final double k = (double)key;
        return this.containsKey(k) ? this.remove(k) : null;
    }
    
    default boolean containsKey(final double key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((double)key);
    }
    
    default void defaultReturnValue(final V rv) {
        throw new UnsupportedOperationException();
    }
    
    default V defaultReturnValue() {
        return null;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, V> compose(final java.util.function.Function<? super T, ? extends Double> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    default Double2ByteFunction andThenByte(final Object2ByteFunction<V> after) {
        return k -> after.getByte(this.get(k));
    }
    
    default Byte2ObjectFunction<V> composeByte(final Byte2DoubleFunction before) {
        return (Byte2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2ShortFunction andThenShort(final Object2ShortFunction<V> after) {
        return k -> after.getShort(this.get(k));
    }
    
    default Short2ObjectFunction<V> composeShort(final Short2DoubleFunction before) {
        return (Short2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2IntFunction andThenInt(final Object2IntFunction<V> after) {
        return k -> after.getInt(this.get(k));
    }
    
    default Int2ObjectFunction<V> composeInt(final Int2DoubleFunction before) {
        return (Int2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2LongFunction andThenLong(final Object2LongFunction<V> after) {
        return k -> after.getLong(this.get(k));
    }
    
    default Long2ObjectFunction<V> composeLong(final Long2DoubleFunction before) {
        return (Long2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2CharFunction andThenChar(final Object2CharFunction<V> after) {
        return k -> after.getChar(this.get(k));
    }
    
    default Char2ObjectFunction<V> composeChar(final Char2DoubleFunction before) {
        return (Char2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2FloatFunction andThenFloat(final Object2FloatFunction<V> after) {
        return k -> after.getFloat(this.get(k));
    }
    
    default Float2ObjectFunction<V> composeFloat(final Float2DoubleFunction before) {
        return (Float2ObjectFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Double2DoubleFunction andThenDouble(final Object2DoubleFunction<V> after) {
        return k -> after.getDouble(this.get(k));
    }
    
    default Double2ObjectFunction<V> composeDouble(final Double2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Double2ObjectFunction<T> andThenObject(final Object2ObjectFunction<? super V, ? extends T> after) {
        return k -> after.get(this.get(k));
    }
    
    default <T> Object2ObjectFunction<T, V> composeObject(final Object2DoubleFunction<? super T> before) {
        return (Object2ObjectFunction<T, V>)(k -> this.get(before.getDouble(k)));
    }
    
    default <T> Double2ReferenceFunction<T> andThenReference(final Object2ReferenceFunction<? super V, ? extends T> after) {
        return (Double2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ObjectFunction<T, V> composeReference(final Reference2DoubleFunction<? super T> before) {
        return (Reference2ObjectFunction<T, V>)(k -> this.get(before.getDouble(k)));
    }
}
