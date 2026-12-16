// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Byte2ByteFunction extends Function<Byte, Byte>, IntUnaryOperator
{
    @Deprecated
    default int applyAsInt(final int operand) {
        return this.get(SafeMath.safeIntToByte(operand));
    }
    
    default byte put(final byte key, final byte value) {
        throw new UnsupportedOperationException();
    }
    
    byte get(final byte p0);
    
    default byte getOrDefault(final byte key, final byte defaultValue) {
        final byte v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default byte remove(final byte key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Byte put(final Byte key, final Byte value) {
        final byte k = key;
        final boolean containsKey = this.containsKey(k);
        final byte v = this.put(k, (byte)value);
        return containsKey ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte get(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        final byte v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte getOrDefault(final Object key, final Byte defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final byte k = (byte)key;
        final byte v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Byte remove(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        return this.containsKey(k) ? Byte.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final byte key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((byte)key);
    }
    
    default void defaultReturnValue(final byte rv) {
        throw new UnsupportedOperationException();
    }
    
    default byte defaultReturnValue() {
        return 0;
    }
    
    default Byte2ByteFunction identity() {
        return k -> k;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Byte> compose(final java.util.function.Function<? super T, ? extends Byte> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Byte, T> andThen(final java.util.function.Function<? super Byte, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Byte2ByteFunction andThenByte(final Byte2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ByteFunction composeByte(final Byte2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2ShortFunction andThenShort(final Byte2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ByteFunction composeShort(final Short2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2IntFunction andThenInt(final Byte2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ByteFunction composeInt(final Int2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2LongFunction andThenLong(final Byte2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ByteFunction composeLong(final Long2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2CharFunction andThenChar(final Byte2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ByteFunction composeChar(final Char2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2FloatFunction andThenFloat(final Byte2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ByteFunction composeFloat(final Float2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2DoubleFunction andThenDouble(final Byte2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ByteFunction composeDouble(final Double2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Byte2ObjectFunction<T> andThenObject(final Byte2ObjectFunction<? extends T> after) {
        return (Byte2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ByteFunction<T> composeObject(final Object2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
    
    default <T> Byte2ReferenceFunction<T> andThenReference(final Byte2ReferenceFunction<? extends T> after) {
        return (Byte2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ByteFunction<T> composeReference(final Reference2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
}
