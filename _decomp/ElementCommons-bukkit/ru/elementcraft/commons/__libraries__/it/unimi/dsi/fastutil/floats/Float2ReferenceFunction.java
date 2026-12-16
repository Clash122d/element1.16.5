// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Float2ReferenceFunction<V> extends Function<Float, V>, DoubleFunction<V>
{
    @Deprecated
    default V apply(final double operand) {
        return this.get(SafeMath.safeDoubleToFloat(operand));
    }
    
    default V put(final float key, final V value) {
        throw new UnsupportedOperationException();
    }
    
    V get(final float p0);
    
    default V getOrDefault(final float key, final V defaultValue) {
        final V v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default V remove(final float key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default V put(final Float key, final V value) {
        final float k = key;
        final boolean containsKey = this.containsKey(k);
        final V v = this.put(k, value);
        return containsKey ? v : null;
    }
    
    @Deprecated
    default V get(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        final V v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? v : null;
    }
    
    @Deprecated
    default V getOrDefault(final Object key, final V defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final float k = (float)key;
        final V v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? v : defaultValue;
    }
    
    @Deprecated
    default V remove(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        return this.containsKey(k) ? this.remove(k) : null;
    }
    
    default boolean containsKey(final float key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((float)key);
    }
    
    default void defaultReturnValue(final V rv) {
        throw new UnsupportedOperationException();
    }
    
    default V defaultReturnValue() {
        return null;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, V> compose(final java.util.function.Function<? super T, ? extends Float> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    default Float2ByteFunction andThenByte(final Reference2ByteFunction<V> after) {
        return k -> after.getByte(this.get(k));
    }
    
    default Byte2ReferenceFunction<V> composeByte(final Byte2FloatFunction before) {
        return (Byte2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Float2ShortFunction andThenShort(final Reference2ShortFunction<V> after) {
        return k -> after.getShort(this.get(k));
    }
    
    default Short2ReferenceFunction<V> composeShort(final Short2FloatFunction before) {
        return (Short2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Float2IntFunction andThenInt(final Reference2IntFunction<V> after) {
        return k -> after.getInt(this.get(k));
    }
    
    default Int2ReferenceFunction<V> composeInt(final Int2FloatFunction before) {
        return (Int2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Float2LongFunction andThenLong(final Reference2LongFunction<V> after) {
        return k -> after.getLong(this.get(k));
    }
    
    default Long2ReferenceFunction<V> composeLong(final Long2FloatFunction before) {
        return (Long2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Float2CharFunction andThenChar(final Reference2CharFunction<V> after) {
        return k -> after.getChar(this.get(k));
    }
    
    default Char2ReferenceFunction<V> composeChar(final Char2FloatFunction before) {
        return (Char2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default Float2FloatFunction andThenFloat(final Reference2FloatFunction<V> after) {
        return k -> after.getFloat(this.get(k));
    }
    
    default Float2ReferenceFunction<V> composeFloat(final Float2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2DoubleFunction andThenDouble(final Reference2DoubleFunction<V> after) {
        return k -> after.getDouble(this.get(k));
    }
    
    default Double2ReferenceFunction<V> composeDouble(final Double2FloatFunction before) {
        return (Double2ReferenceFunction<V>)(k -> this.get(before.get(k)));
    }
    
    default <T> Float2ObjectFunction<T> andThenObject(final Reference2ObjectFunction<? super V, ? extends T> after) {
        return (Float2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2ReferenceFunction<T, V> composeObject(final Object2FloatFunction<? super T> before) {
        return (Object2ReferenceFunction<T, V>)(k -> this.get(before.getFloat(k)));
    }
    
    default <T> Float2ReferenceFunction<T> andThenReference(final Reference2ReferenceFunction<? super V, ? extends T> after) {
        return k -> after.get(this.get(k));
    }
    
    default <T> Reference2ReferenceFunction<T, V> composeReference(final Reference2FloatFunction<? super T> before) {
        return (Reference2ReferenceFunction<T, V>)(k -> this.get(before.getFloat(k)));
    }
}
