// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.Boolean2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.DoublePredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Float2BooleanFunction extends Function<Float, Boolean>, DoublePredicate
{
    @Deprecated
    default boolean test(final double operand) {
        return this.get(SafeMath.safeDoubleToFloat(operand));
    }
    
    default boolean put(final float key, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    boolean get(final float p0);
    
    default boolean getOrDefault(final float key, final boolean defaultValue) {
        final boolean v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default boolean remove(final float key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Boolean put(final Float key, final Boolean value) {
        final float k = key;
        final boolean containsKey = this.containsKey(k);
        final boolean v = this.put(k, (boolean)value);
        return containsKey ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean get(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        final boolean v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : null;
    }
    
    @Deprecated
    default Boolean getOrDefault(final Object key, final Boolean defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final float k = (float)key;
        final boolean v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Boolean.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Boolean remove(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        return this.containsKey(k) ? Boolean.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final float key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((float)key);
    }
    
    default void defaultReturnValue(final boolean rv) {
        throw new UnsupportedOperationException();
    }
    
    default boolean defaultReturnValue() {
        return false;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Boolean> compose(final java.util.function.Function<? super T, ? extends Float> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Float, T> andThen(final java.util.function.Function<? super Boolean, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Float2ByteFunction andThenByte(final Boolean2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2BooleanFunction composeByte(final Byte2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2ShortFunction andThenShort(final Boolean2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2BooleanFunction composeShort(final Short2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2IntFunction andThenInt(final Boolean2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2BooleanFunction composeInt(final Int2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2LongFunction andThenLong(final Boolean2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2BooleanFunction composeLong(final Long2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2CharFunction andThenChar(final Boolean2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2BooleanFunction composeChar(final Char2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2FloatFunction andThenFloat(final Boolean2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2BooleanFunction composeFloat(final Float2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2DoubleFunction andThenDouble(final Boolean2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2BooleanFunction composeDouble(final Double2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Float2ObjectFunction<T> andThenObject(final Boolean2ObjectFunction<? extends T> after) {
        return (Float2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2BooleanFunction<T> composeObject(final Object2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
    
    default <T> Float2ReferenceFunction<T> andThenReference(final Boolean2ReferenceFunction<? extends T> after) {
        return (Float2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2BooleanFunction<T> composeReference(final Reference2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
}
