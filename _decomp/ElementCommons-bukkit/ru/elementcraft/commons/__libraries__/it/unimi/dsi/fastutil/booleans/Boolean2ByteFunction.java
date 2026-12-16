// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Boolean2ByteFunction extends Function<Boolean, Byte>
{
    default byte put(final boolean key, final byte value) {
        throw new UnsupportedOperationException();
    }
    
    byte get(final boolean p0);
    
    default byte getOrDefault(final boolean key, final byte defaultValue) {
        final byte v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default byte remove(final boolean key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Byte put(final Boolean key, final Byte value) {
        final boolean k = key;
        final boolean containsKey = this.containsKey(k);
        final byte v = this.put(k, (byte)value);
        return containsKey ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte get(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        final byte v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : null;
    }
    
    @Deprecated
    default Byte getOrDefault(final Object key, final Byte defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final boolean k = (boolean)key;
        final byte v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Byte.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Byte remove(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        return this.containsKey(k) ? Byte.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final boolean key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((boolean)key);
    }
    
    default void defaultReturnValue(final byte rv) {
        throw new UnsupportedOperationException();
    }
    
    default byte defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Byte> compose(final java.util.function.Function<? super T, ? extends Boolean> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Boolean, T> andThen(final java.util.function.Function<? super Byte, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Boolean2ByteFunction andThenByte(final Byte2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2ByteFunction composeByte(final Byte2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2ShortFunction andThenShort(final Byte2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2ByteFunction composeShort(final Short2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2IntFunction andThenInt(final Byte2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2ByteFunction composeInt(final Int2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2LongFunction andThenLong(final Byte2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2ByteFunction composeLong(final Long2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2CharFunction andThenChar(final Byte2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2ByteFunction composeChar(final Char2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2FloatFunction andThenFloat(final Byte2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2ByteFunction composeFloat(final Float2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2DoubleFunction andThenDouble(final Byte2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2ByteFunction composeDouble(final Double2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Boolean2ObjectFunction<T> andThenObject(final Byte2ObjectFunction<? extends T> after) {
        return (Boolean2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ByteFunction<T> composeObject(final Object2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
    
    default <T> Boolean2ReferenceFunction<T> andThenReference(final Byte2ReferenceFunction<? extends T> after) {
        return (Boolean2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2ByteFunction<T> composeReference(final Reference2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
}
