// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.objects;

import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ByteFunction;
import java.util.function.ToDoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Reference2FloatFunction<K> extends Function<K, Float>, ToDoubleFunction<K>
{
    default double applyAsDouble(final K operand) {
        return this.getFloat(operand);
    }
    
    default float put(final K key, final float value) {
        throw new UnsupportedOperationException();
    }
    
    float getFloat(final Object p0);
    
    default float getOrDefault(final Object key, final float defaultValue) {
        final float v;
        return ((v = this.getFloat(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default float removeFloat(final Object key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Float put(final K key, final Float value) {
        final K k = key;
        final boolean containsKey = this.containsKey(k);
        final float v = this.put(k, (float)value);
        return containsKey ? Float.valueOf(v) : null;
    }
    
    @Deprecated
    default Float get(final Object key) {
        final Object k = key;
        final float v;
        return ((v = this.getFloat(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Float.valueOf(v) : null;
    }
    
    @Deprecated
    default Float getOrDefault(final Object key, final Float defaultValue) {
        final Object k = key;
        final float v = this.getFloat(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Float.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Float remove(final Object key) {
        final Object k = key;
        return this.containsKey(k) ? Float.valueOf(this.removeFloat(k)) : null;
    }
    
    default void defaultReturnValue(final float rv) {
        throw new UnsupportedOperationException();
    }
    
    default float defaultReturnValue() {
        return 0.0f;
    }
    
    @Deprecated
    default <T> java.util.function.Function<K, T> andThen(final java.util.function.Function<? super Float, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Reference2ByteFunction<K> andThenByte(final Float2ByteFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Byte2FloatFunction composeByte(final Byte2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2ShortFunction<K> andThenShort(final Float2ShortFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Short2FloatFunction composeShort(final Short2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2IntFunction<K> andThenInt(final Float2IntFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Int2FloatFunction composeInt(final Int2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2LongFunction<K> andThenLong(final Float2LongFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Long2FloatFunction composeLong(final Long2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2CharFunction<K> andThenChar(final Float2CharFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Char2FloatFunction composeChar(final Char2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2FloatFunction<K> andThenFloat(final Float2FloatFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Float2FloatFunction composeFloat(final Float2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default Reference2DoubleFunction<K> andThenDouble(final Float2DoubleFunction after) {
        return k -> after.get(this.getFloat(k));
    }
    
    default Double2FloatFunction composeDouble(final Double2ReferenceFunction<K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default <T> Reference2ObjectFunction<K, T> andThenObject(final Float2ObjectFunction<? extends T> after) {
        return (Reference2ObjectFunction<K, T>)(k -> after.get(this.getFloat(k)));
    }
    
    default <T> Object2FloatFunction<T> composeObject(final Object2ReferenceFunction<? super T, ? extends K> before) {
        return k -> this.getFloat(before.get(k));
    }
    
    default <T> Reference2ReferenceFunction<K, T> andThenReference(final Float2ReferenceFunction<? extends T> after) {
        return (Reference2ReferenceFunction<K, T>)(k -> after.get(this.getFloat(k)));
    }
    
    default <T> Reference2FloatFunction<T> composeReference(final Reference2ReferenceFunction<? super T, ? extends K> before) {
        return k -> this.getFloat(before.get(k));
    }
}
