// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.DoubleToIntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Float2CharFunction extends Function<Float, Character>, DoubleToIntFunction
{
    @Deprecated
    default int applyAsInt(final double operand) {
        return this.get(SafeMath.safeDoubleToFloat(operand));
    }
    
    default char put(final float key, final char value) {
        throw new UnsupportedOperationException();
    }
    
    char get(final float p0);
    
    default char getOrDefault(final float key, final char defaultValue) {
        final char v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default char remove(final float key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Character put(final Float key, final Character value) {
        final float k = key;
        final boolean containsKey = this.containsKey(k);
        final char v = this.put(k, (char)value);
        return containsKey ? Character.valueOf(v) : null;
    }
    
    @Deprecated
    default Character get(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        final char v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Character.valueOf(v) : null;
    }
    
    @Deprecated
    default Character getOrDefault(final Object key, final Character defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final float k = (float)key;
        final char v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Character.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Character remove(final Object key) {
        if (key == null) {
            return null;
        }
        final float k = (float)key;
        return this.containsKey(k) ? Character.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final float key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((float)key);
    }
    
    default void defaultReturnValue(final char rv) {
        throw new UnsupportedOperationException();
    }
    
    default char defaultReturnValue() {
        return '\0';
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Character> compose(final java.util.function.Function<? super T, ? extends Float> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Float, T> andThen(final java.util.function.Function<? super Character, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Float2ByteFunction andThenByte(final Char2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2CharFunction composeByte(final Byte2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2ShortFunction andThenShort(final Char2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2CharFunction composeShort(final Short2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2IntFunction andThenInt(final Char2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2CharFunction composeInt(final Int2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2LongFunction andThenLong(final Char2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2CharFunction composeLong(final Long2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2CharFunction andThenChar(final Char2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2CharFunction composeChar(final Char2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2FloatFunction andThenFloat(final Char2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2CharFunction composeFloat(final Float2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Float2DoubleFunction andThenDouble(final Char2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2CharFunction composeDouble(final Double2FloatFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Float2ObjectFunction<T> andThenObject(final Char2ObjectFunction<? extends T> after) {
        return (Float2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2CharFunction<T> composeObject(final Object2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
    
    default <T> Float2ReferenceFunction<T> andThenReference(final Char2ReferenceFunction<? extends T> after) {
        return (Float2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2CharFunction<T> composeReference(final Reference2FloatFunction<? super T> before) {
        return k -> this.get(before.getFloat(k));
    }
}
