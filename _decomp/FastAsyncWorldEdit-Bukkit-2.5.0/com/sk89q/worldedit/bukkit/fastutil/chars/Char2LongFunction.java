// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.chars;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.SafeMath;
import java.util.function.IntToLongFunction;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Char2LongFunction extends Function<Character, Long>, IntToLongFunction
{
    @Deprecated
    default long applyAsLong(final int operand) {
        return this.get(SafeMath.safeIntToChar(operand));
    }
    
    default long put(final char key, final long value) {
        throw new UnsupportedOperationException();
    }
    
    long get(final char p0);
    
    default long getOrDefault(final char key, final long defaultValue) {
        final long v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default long remove(final char key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Long put(final Character key, final Long value) {
        final char k = key;
        final boolean containsKey = this.containsKey(k);
        final long v = this.put(k, (long)value);
        return containsKey ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long get(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        final long v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long getOrDefault(final Object key, final Long defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final char k = (char)key;
        final long v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Long remove(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        return this.containsKey(k) ? Long.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final char key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((char)key);
    }
    
    default void defaultReturnValue(final long rv) {
        throw new UnsupportedOperationException();
    }
    
    default long defaultReturnValue() {
        return 0L;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Long> compose(final java.util.function.Function<? super T, ? extends Character> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Character, T> andThen(final java.util.function.Function<? super Long, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Char2ByteFunction andThenByte(final Long2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2LongFunction composeByte(final Byte2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2ShortFunction andThenShort(final Long2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2LongFunction composeShort(final Short2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2IntFunction andThenInt(final Long2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2LongFunction composeInt(final Int2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2LongFunction andThenLong(final Long2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2LongFunction composeLong(final Long2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2CharFunction andThenChar(final Long2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2LongFunction composeChar(final Char2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2FloatFunction andThenFloat(final Long2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2LongFunction composeFloat(final Float2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2DoubleFunction andThenDouble(final Long2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2LongFunction composeDouble(final Double2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Char2ObjectFunction<T> andThenObject(final Long2ObjectFunction<? extends T> after) {
        return (Char2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2LongFunction<T> composeObject(final Object2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
    
    default <T> Char2ReferenceFunction<T> andThenReference(final Long2ReferenceFunction<? extends T> after) {
        return (Char2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2LongFunction<T> composeReference(final Reference2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
}
