// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntToLongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Short2LongFunction extends Function<Short, Long>, IntToLongFunction
{
    @Deprecated
    default long applyAsLong(final int operand) {
        return this.get(SafeMath.safeIntToShort(operand));
    }
    
    default long put(final short key, final long value) {
        throw new UnsupportedOperationException();
    }
    
    long get(final short p0);
    
    default long getOrDefault(final short key, final long defaultValue) {
        final long v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default long remove(final short key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Long put(final Short key, final Long value) {
        final short k = key;
        final boolean containsKey = this.containsKey(k);
        final long v = this.put(k, (long)value);
        return containsKey ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long get(final Object key) {
        if (key == null) {
            return null;
        }
        final short k = (short)key;
        final long v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : null;
    }
    
    @Deprecated
    default Long getOrDefault(final Object key, final Long defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final short k = (short)key;
        final long v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Long.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Long remove(final Object key) {
        if (key == null) {
            return null;
        }
        final short k = (short)key;
        return this.containsKey(k) ? Long.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final short key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((short)key);
    }
    
    default void defaultReturnValue(final long rv) {
        throw new UnsupportedOperationException();
    }
    
    default long defaultReturnValue() {
        return 0L;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Long> compose(final java.util.function.Function<? super T, ? extends Short> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Short, T> andThen(final java.util.function.Function<? super Long, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Short2ByteFunction andThenByte(final Long2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2LongFunction composeByte(final Byte2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2ShortFunction andThenShort(final Long2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2LongFunction composeShort(final Short2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2IntFunction andThenInt(final Long2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2LongFunction composeInt(final Int2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2LongFunction andThenLong(final Long2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2LongFunction composeLong(final Long2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2CharFunction andThenChar(final Long2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2LongFunction composeChar(final Char2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2FloatFunction andThenFloat(final Long2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2LongFunction composeFloat(final Float2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Short2DoubleFunction andThenDouble(final Long2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2LongFunction composeDouble(final Double2ShortFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Short2ObjectFunction<T> andThenObject(final Long2ObjectFunction<? extends T> after) {
        return (Short2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2LongFunction<T> composeObject(final Object2ShortFunction<? super T> before) {
        return k -> this.get(before.getShort(k));
    }
    
    default <T> Short2ReferenceFunction<T> andThenReference(final Long2ReferenceFunction<? extends T> after) {
        return (Short2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2LongFunction<T> composeReference(final Reference2ShortFunction<? super T> before) {
        return k -> this.get(before.getShort(k));
    }
}
