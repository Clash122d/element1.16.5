// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.chars;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.SafeMath;
import java.util.function.IntToDoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Char2DoubleFunction extends Function<Character, Double>, IntToDoubleFunction
{
    @Deprecated
    default double applyAsDouble(final int operand) {
        return this.get(SafeMath.safeIntToChar(operand));
    }
    
    default double put(final char key, final double value) {
        throw new UnsupportedOperationException();
    }
    
    double get(final char p0);
    
    default double getOrDefault(final char key, final double defaultValue) {
        final double v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default double remove(final char key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Double put(final Character key, final Double value) {
        final char k = key;
        final boolean containsKey = this.containsKey(k);
        final double v = this.put(k, (double)value);
        return containsKey ? Double.valueOf(v) : null;
    }
    
    @Deprecated
    default Double get(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        final double v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Double.valueOf(v) : null;
    }
    
    @Deprecated
    default Double getOrDefault(final Object key, final Double defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final char k = (char)key;
        final double v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Double.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Double remove(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        return this.containsKey(k) ? Double.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final char key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((char)key);
    }
    
    default void defaultReturnValue(final double rv) {
        throw new UnsupportedOperationException();
    }
    
    default double defaultReturnValue() {
        return 0.0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Double> compose(final java.util.function.Function<? super T, ? extends Character> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Character, T> andThen(final java.util.function.Function<? super Double, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Char2ByteFunction andThenByte(final Double2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2DoubleFunction composeByte(final Byte2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2ShortFunction andThenShort(final Double2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2DoubleFunction composeShort(final Short2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2IntFunction andThenInt(final Double2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2DoubleFunction composeInt(final Int2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2LongFunction andThenLong(final Double2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2DoubleFunction composeLong(final Long2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2CharFunction andThenChar(final Double2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2DoubleFunction composeChar(final Char2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2FloatFunction andThenFloat(final Double2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2DoubleFunction composeFloat(final Float2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2DoubleFunction andThenDouble(final Double2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2DoubleFunction composeDouble(final Double2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Char2ObjectFunction<T> andThenObject(final Double2ObjectFunction<? extends T> after) {
        return (Char2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2DoubleFunction<T> composeObject(final Object2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
    
    default <T> Char2ReferenceFunction<T> andThenReference(final Double2ReferenceFunction<? extends T> after) {
        return (Char2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2DoubleFunction<T> composeReference(final Reference2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
}
