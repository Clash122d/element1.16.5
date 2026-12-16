// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.chars;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.bytes.Byte2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Char2ShortFunction extends Function<Character, Short>, IntUnaryOperator
{
    @Deprecated
    default int applyAsInt(final int operand) {
        return this.get(SafeMath.safeIntToChar(operand));
    }
    
    default short put(final char key, final short value) {
        throw new UnsupportedOperationException();
    }
    
    short get(final char p0);
    
    default short getOrDefault(final char key, final short defaultValue) {
        final short v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default short remove(final char key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Short put(final Character key, final Short value) {
        final char k = key;
        final boolean containsKey = this.containsKey(k);
        final short v = this.put(k, (short)value);
        return containsKey ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short get(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        final short v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short getOrDefault(final Object key, final Short defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final char k = (char)key;
        final short v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Short remove(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        return this.containsKey(k) ? Short.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final char key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((char)key);
    }
    
    default void defaultReturnValue(final short rv) {
        throw new UnsupportedOperationException();
    }
    
    default short defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Short> compose(final java.util.function.Function<? super T, ? extends Character> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Character, T> andThen(final java.util.function.Function<? super Short, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Char2ByteFunction andThenByte(final Short2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ShortFunction composeByte(final Byte2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2ShortFunction andThenShort(final Short2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ShortFunction composeShort(final Short2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2IntFunction andThenInt(final Short2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ShortFunction composeInt(final Int2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2LongFunction andThenLong(final Short2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ShortFunction composeLong(final Long2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2CharFunction andThenChar(final Short2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ShortFunction composeChar(final Char2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2FloatFunction andThenFloat(final Short2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ShortFunction composeFloat(final Float2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2DoubleFunction andThenDouble(final Short2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ShortFunction composeDouble(final Double2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Char2ObjectFunction<T> andThenObject(final Short2ObjectFunction<? extends T> after) {
        return (Char2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ShortFunction<T> composeObject(final Object2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
    
    default <T> Char2ReferenceFunction<T> andThenReference(final Short2ReferenceFunction<? extends T> after) {
        return (Char2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ShortFunction<T> composeReference(final Reference2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
}
