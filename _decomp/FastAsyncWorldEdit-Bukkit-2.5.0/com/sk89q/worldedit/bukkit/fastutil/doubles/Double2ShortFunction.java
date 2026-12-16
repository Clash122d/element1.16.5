// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.doubles;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ByteFunction;
import java.util.function.DoubleToIntFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Double2ShortFunction extends Function<Double, Short>, DoubleToIntFunction
{
    default int applyAsInt(final double operand) {
        return this.get(operand);
    }
    
    default short put(final double key, final short value) {
        throw new UnsupportedOperationException();
    }
    
    short get(final double p0);
    
    default short getOrDefault(final double key, final short defaultValue) {
        final short v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default short remove(final double key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Short put(final Double key, final Short value) {
        final double k = key;
        final boolean containsKey = this.containsKey(k);
        final short v = this.put(k, (short)value);
        return containsKey ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short get(final Object key) {
        if (key == null) {
            return null;
        }
        final double k = (double)key;
        final short v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short getOrDefault(final Object key, final Short defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final double k = (double)key;
        final short v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Short remove(final Object key) {
        if (key == null) {
            return null;
        }
        final double k = (double)key;
        return this.containsKey(k) ? Short.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final double key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((double)key);
    }
    
    default void defaultReturnValue(final short rv) {
        throw new UnsupportedOperationException();
    }
    
    default short defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Short> compose(final java.util.function.Function<? super T, ? extends Double> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Double, T> andThen(final java.util.function.Function<? super Short, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Double2ByteFunction andThenByte(final Short2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ShortFunction composeByte(final Byte2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2ShortFunction andThenShort(final Short2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ShortFunction composeShort(final Short2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2IntFunction andThenInt(final Short2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ShortFunction composeInt(final Int2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2LongFunction andThenLong(final Short2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ShortFunction composeLong(final Long2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2CharFunction andThenChar(final Short2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ShortFunction composeChar(final Char2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2FloatFunction andThenFloat(final Short2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ShortFunction composeFloat(final Float2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Double2DoubleFunction andThenDouble(final Short2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ShortFunction composeDouble(final Double2DoubleFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Double2ObjectFunction<T> andThenObject(final Short2ObjectFunction<? extends T> after) {
        return (Double2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ShortFunction<T> composeObject(final Object2DoubleFunction<? super T> before) {
        return k -> this.get(before.getDouble(k));
    }
    
    default <T> Double2ReferenceFunction<T> andThenReference(final Short2ReferenceFunction<? extends T> after) {
        return (Double2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ShortFunction<T> composeReference(final Reference2DoubleFunction<? super T> before) {
        return k -> this.get(before.getDouble(k));
    }
}
