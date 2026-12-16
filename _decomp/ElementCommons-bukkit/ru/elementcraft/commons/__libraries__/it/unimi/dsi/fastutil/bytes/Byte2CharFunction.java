// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Byte2CharFunction extends Function<Byte, Character>, IntUnaryOperator
{
    @Deprecated
    default int applyAsInt(final int operand) {
        return this.get(SafeMath.safeIntToByte(operand));
    }
    
    default char put(final byte key, final char value) {
        throw new UnsupportedOperationException();
    }
    
    char get(final byte p0);
    
    default char getOrDefault(final byte key, final char defaultValue) {
        final char v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default char remove(final byte key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Character put(final Byte key, final Character value) {
        final byte k = key;
        final boolean containsKey = this.containsKey(k);
        final char v = this.put(k, (char)value);
        return containsKey ? Character.valueOf(v) : null;
    }
    
    @Deprecated
    default Character get(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        final char v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Character.valueOf(v) : null;
    }
    
    @Deprecated
    default Character getOrDefault(final Object key, final Character defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final byte k = (byte)key;
        final char v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Character.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Character remove(final Object key) {
        if (key == null) {
            return null;
        }
        final byte k = (byte)key;
        return this.containsKey(k) ? Character.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final byte key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((byte)key);
    }
    
    default void defaultReturnValue(final char rv) {
        throw new UnsupportedOperationException();
    }
    
    default char defaultReturnValue() {
        return '\0';
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Character> compose(final java.util.function.Function<? super T, ? extends Byte> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Byte, T> andThen(final java.util.function.Function<? super Character, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Byte2ByteFunction andThenByte(final Char2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2CharFunction composeByte(final Byte2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2ShortFunction andThenShort(final Char2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2CharFunction composeShort(final Short2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2IntFunction andThenInt(final Char2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2CharFunction composeInt(final Int2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2LongFunction andThenLong(final Char2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2CharFunction composeLong(final Long2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2CharFunction andThenChar(final Char2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2CharFunction composeChar(final Char2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2FloatFunction andThenFloat(final Char2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2CharFunction composeFloat(final Float2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Byte2DoubleFunction andThenDouble(final Char2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2CharFunction composeDouble(final Double2ByteFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Byte2ObjectFunction<T> andThenObject(final Char2ObjectFunction<? extends T> after) {
        return (Byte2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2CharFunction<T> composeObject(final Object2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
    
    default <T> Byte2ReferenceFunction<T> andThenReference(final Char2ReferenceFunction<? extends T> after) {
        return (Byte2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2CharFunction<T> composeReference(final Reference2ByteFunction<? super T> before) {
        return k -> this.get(before.getByte(k));
    }
}
