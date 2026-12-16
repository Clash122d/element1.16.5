// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ByteFunction;
import java.util.function.IntPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Int2BooleanFunction extends Function<Integer, Boolean>, IntPredicate
{
    default boolean test(final int operand) {
        return this.get(operand);
    }
    
    default boolean put(final int key, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    boolean get(final int p0);
    
    default boolean getOrDefault(final int key, final boolean defaultValue) {
        final boolean v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default boolean remove(final int key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Boolean put(final Integer key, final Boolean value) {
        final int k = key;
        final boolean containsKey = this.containsKey(k);
        final boolean v = this.put(k, (boolean)value);
        return containsKey ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean get(final Object key) {
        if (key == null) {
            return null;
        }
        final int k = (int)key;
        final boolean v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean getOrDefault(final Object key, final Boolean defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final int k = (int)key;
        final boolean v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Boolean remove(final Object key) {
        if (key == null) {
            return null;
        }
        final int k = (int)key;
        return this.containsKey(k) ? Boolean.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final int key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((int)key);
    }
    
    default void defaultReturnValue(final boolean rv) {
        throw new UnsupportedOperationException();
    }
    
    default boolean defaultReturnValue() {
        return false;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Boolean> compose(final java.util.function.Function<? super T, ? extends Integer> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Integer, T> andThen(final java.util.function.Function<? super Boolean, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Int2ByteFunction andThenByte(final Boolean2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2BooleanFunction composeByte(final Byte2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2ShortFunction andThenShort(final Boolean2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2BooleanFunction composeShort(final Short2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2IntFunction andThenInt(final Boolean2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2BooleanFunction composeInt(final Int2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2LongFunction andThenLong(final Boolean2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2BooleanFunction composeLong(final Long2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2CharFunction andThenChar(final Boolean2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2BooleanFunction composeChar(final Char2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2FloatFunction andThenFloat(final Boolean2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2BooleanFunction composeFloat(final Float2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Int2DoubleFunction andThenDouble(final Boolean2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2BooleanFunction composeDouble(final Double2IntFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Int2ObjectFunction<T> andThenObject(final Boolean2ObjectFunction<? extends T> after) {
        return (Int2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2BooleanFunction<T> composeObject(final Object2IntFunction<? super T> before) {
        return k -> this.get(before.getInt(k));
    }
    
    default <T> Int2ReferenceFunction<T> andThenReference(final Boolean2ReferenceFunction<? extends T> after) {
        return (Int2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2BooleanFunction<T> composeReference(final Reference2IntFunction<? super T> before) {
        return k -> this.get(before.getInt(k));
    }
}
