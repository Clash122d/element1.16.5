// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.floats;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.SafeMath;
import java.util.function.DoubleToLongFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Float2LongFunction extends Function<Float, Long>, DoubleToLongFunction
{
    @Deprecated
    default long applyAsLong(final double operand) {
        return this.get(SafeMath.safeDoubleToFloat(operand));
    }
    
    default long put(final float key, final long value) {
        throw new UnsupportedOperationException();
    }
    
    long get(final float p0);
    
    default long getOrDefault(final float key, final long defaultValue) {
        final long v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default long remove(final float key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Long put(final Float key, final Long value) {
        final float k = key;
        final boolean containsKey = this.containsKey(k);
        final long v = this.put(k, (long)value);
        return containsKey ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long get(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        final long v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long getOrDefault(final Object key, final Long defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final float k = (float)key;
        final long v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Long remove(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        return this.containsKey(k) ? Long.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final float key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((float)key);
    }
    
    default void defaultReturnValue(final long rv) {
        throw new UnsupportedOperationException();
    }
    
    default long defaultReturnValue() {
        return 0L;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Long> compose(final java.util.function.Function<? super T, ? extends Float> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Float, T> andThen(final java.util.function.Function<? super Long, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Float2ByteFunction andThenByte(final Long2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2LongFunction composeByte(final Byte2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2ShortFunction andThenShort(final Long2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2LongFunction composeShort(final Short2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2IntFunction andThenInt(final Long2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2LongFunction composeInt(final Int2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2LongFunction andThenLong(final Long2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2LongFunction composeLong(final Long2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2CharFunction andThenChar(final Long2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2LongFunction composeChar(final Char2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2FloatFunction andThenFloat(final Long2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2LongFunction composeFloat(final Float2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2DoubleFunction andThenDouble(final Long2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2LongFunction composeDouble(final Double2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Float2ObjectFunction<T> andThenObject(final Long2ObjectFunction<? extends T> after) {
        return (Float2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2LongFunction<T> composeObject(final Object2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
    
    default <T> Float2ReferenceFunction<T> andThenReference(final Long2ReferenceFunction<? extends T> after) {
        return (Float2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2LongFunction<T> composeReference(final Reference2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
}
