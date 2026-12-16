// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.bytes;

import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Reference2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ReferenceFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.objects.Object2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ObjectFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2DoubleFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.floats.Float2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2FloatFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.chars.Char2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2CharFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2LongFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2IntFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ShortFunction;
import com.sk89q.worldedit.bukkit.fastutil.shorts.Short2ByteFunction;
import com.sk89q.worldedit.bukkit.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import com.sk89q.worldedit.bukkit.fastutil.Function;

@FunctionalInterface
public interface Byte2ShortFunction extends Function<Byte, Short>, IntUnaryOperator
{
    @Deprecated
    default int applyAsInt(final int operand) {
        return this.get(SafeMath.safeIntToByte(operand));
    }
    
    default short put(final byte key, final short value) {
        throw new UnsupportedOperationException();
    }
    
    short get(final byte p0);
    
    default short getOrDefault(final byte key, final short defaultValue) {
        final short v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default short remove(final byte key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Short put(final Byte key, final Short value) {
        final byte k = key;
        final boolean containsKey = this.containsKey(k);
        final short v = this.put(k, (short)value);
        return containsKey ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short get(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        final short v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : null;
    }
    
    @Deprecated
    default Short getOrDefault(final Object key, final Short defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final byte k = (byte)key;
        final short v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Short.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Short remove(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        return this.containsKey(k) ? Short.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final byte key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((byte)key);
    }
    
    default void defaultReturnValue(final short rv) {
        throw new UnsupportedOperationException();
    }
    
    default short defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Short> compose(final java.util.function.Function<? super T, ? extends Byte> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Byte, T> andThen(final java.util.function.Function<? super Short, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Byte2ByteFunction andThenByte(final Short2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ShortFunction composeByte(final Byte2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2ShortFunction andThenShort(final Short2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ShortFunction composeShort(final Short2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2IntFunction andThenInt(final Short2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ShortFunction composeInt(final Int2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2LongFunction andThenLong(final Short2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ShortFunction composeLong(final Long2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2CharFunction andThenChar(final Short2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ShortFunction composeChar(final Char2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2FloatFunction andThenFloat(final Short2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ShortFunction composeFloat(final Float2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2DoubleFunction andThenDouble(final Short2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ShortFunction composeDouble(final Double2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Byte2ObjectFunction<T> andThenObject(final Short2ObjectFunction<? extends T> after) {
        return (Byte2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ShortFunction<T> composeObject(final Object2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
    
    default <T> Byte2ReferenceFunction<T> andThenReference(final Short2ReferenceFunction<? extends T> after) {
        return (Byte2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ShortFunction<T> composeReference(final Reference2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
}
