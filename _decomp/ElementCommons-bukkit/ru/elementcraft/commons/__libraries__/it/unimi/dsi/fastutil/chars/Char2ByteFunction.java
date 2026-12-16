// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Char2ByteFunction extends Function<Character, Byte>, IntUnaryOperator
{
    @Deprecated
    default int applyAsInt(final int operand) {
        return this.get(SafeMath.safeIntToChar(operand));
    }
    
    default byte put(final char key, final byte value) {
        throw new UnsupportedOperationException();
    }
    
    byte get(final char p0);
    
    default byte getOrDefault(final char key, final byte defaultValue) {
        final byte v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default byte remove(final char key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Byte put(final Character key, final Byte value) {
        final char k = key;
        final boolean containsKey = this.containsKey(k);
        final byte v = this.put(k, (byte)value);
        return containsKey ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte get(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        final byte v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte getOrDefault(final Object key, final Byte defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final char k = (char)key;
        final byte v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Byte remove(final Object key) {
        if (key == null) {
            return null;
        }
        final char k = (char)key;
        return this.containsKey(k) ? Byte.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final char key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((char)key);
    }
    
    default void defaultReturnValue(final byte rv) {
        throw new UnsupportedOperationException();
    }
    
    default byte defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Byte> compose(final java.util.function.Function<? super T, ? extends Character> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Character, T> andThen(final java.util.function.Function<? super Byte, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Char2ByteFunction andThenByte(final Byte2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ByteFunction composeByte(final Byte2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2ShortFunction andThenShort(final Byte2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ByteFunction composeShort(final Short2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2IntFunction andThenInt(final Byte2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ByteFunction composeInt(final Int2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2LongFunction andThenLong(final Byte2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ByteFunction composeLong(final Long2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2CharFunction andThenChar(final Byte2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ByteFunction composeChar(final Char2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2FloatFunction andThenFloat(final Byte2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ByteFunction composeFloat(final Float2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Char2DoubleFunction andThenDouble(final Byte2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ByteFunction composeDouble(final Double2CharFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Char2ObjectFunction<T> andThenObject(final Byte2ObjectFunction<? extends T> after) {
        return (Char2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ByteFunction<T> composeObject(final Object2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
    
    default <T> Char2ReferenceFunction<T> andThenReference(final Byte2ReferenceFunction<? extends T> after) {
        return (Char2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ByteFunction<T> composeReference(final Reference2CharFunction<? super T> before) {
        return k -> this.get(before.getChar(k));
    }
}
