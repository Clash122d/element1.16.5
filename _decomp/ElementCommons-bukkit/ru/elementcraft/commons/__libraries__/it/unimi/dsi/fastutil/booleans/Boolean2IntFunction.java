// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Boolean2IntFunction extends Function<Boolean, Integer>
{
    default int put(final boolean key, final int value) {
        throw new UnsupportedOperationException();
    }
    
    int get(final boolean p0);
    
    default int getOrDefault(final boolean key, final int defaultValue) {
        final int v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default int remove(final boolean key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Integer put(final Boolean key, final Integer value) {
        final boolean k = key;
        final boolean containsKey = this.containsKey(k);
        final int v = this.put(k, (int)value);
        return containsKey ? Integer.valueOf(v) : null;
    }
    
    @Deprecated
    default Integer get(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        final int v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Integer.valueOf(v) : null;
    }
    
    @Deprecated
    default Integer getOrDefault(final Object key, final Integer defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final boolean k = (boolean)key;
        final int v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Integer.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Integer remove(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        return this.containsKey(k) ? Integer.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final boolean key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((boolean)key);
    }
    
    default void defaultReturnValue(final int rv) {
        throw new UnsupportedOperationException();
    }
    
    default int defaultReturnValue() {
        return 0;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Integer> compose(final java.util.function.Function<? super T, ? extends Boolean> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Boolean, T> andThen(final java.util.function.Function<? super Integer, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Boolean2ByteFunction andThenByte(final Int2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2IntFunction composeByte(final Byte2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2ShortFunction andThenShort(final Int2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2IntFunction composeShort(final Short2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2IntFunction andThenInt(final Int2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2IntFunction composeInt(final Int2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2LongFunction andThenLong(final Int2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2IntFunction composeLong(final Long2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2CharFunction andThenChar(final Int2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2IntFunction composeChar(final Char2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2FloatFunction andThenFloat(final Int2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2IntFunction composeFloat(final Float2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2DoubleFunction andThenDouble(final Int2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2IntFunction composeDouble(final Double2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Boolean2ObjectFunction<T> andThenObject(final Int2ObjectFunction<? extends T> after) {
        return (Boolean2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2IntFunction<T> composeObject(final Object2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
    
    default <T> Boolean2ReferenceFunction<T> andThenReference(final Int2ReferenceFunction<? extends T> after) {
        return (Boolean2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2IntFunction<T> composeReference(final Reference2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
}
