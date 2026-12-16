// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Reference2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ReferenceFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ObjectFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.Double2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2DoubleFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.Char2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2CharFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.Long2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2LongFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2IntFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.Short2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ShortFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2FloatFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.Byte2BooleanFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.Float2ByteFunction;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Function;

@FunctionalInterface
public interface Boolean2FloatFunction extends Function<Boolean, Float>
{
    default float put(final boolean key, final float value) {
        throw new UnsupportedOperationException();
    }
    
    float get(final boolean p0);
    
    default float getOrDefault(final boolean key, final float defaultValue) {
        final float v;
        return ((v = this.get(key)) != this.defaultReturnValue() || this.containsKey(key)) ? v : defaultValue;
    }
    
    default float remove(final boolean key) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default Float put(final Boolean key, final Float value) {
        final boolean k = key;
        final boolean containsKey = this.containsKey(k);
        final float v = this.put(k, (float)value);
        return containsKey ? Float.valueOf(v) : null;
    }
    
    @Deprecated
    default Float get(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        final float v;
        return ((v = this.get(k)) != this.defaultReturnValue() || this.containsKey(k)) ? Float.valueOf(v) : null;
    }
    
    @Deprecated
    default Float getOrDefault(final Object key, final Float defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        final boolean k = (boolean)key;
        final float v = this.get(k);
        return (v != this.defaultReturnValue() || this.containsKey(k)) ? Float.valueOf(v) : defaultValue;
    }
    
    @Deprecated
    default Float remove(final Object key) {
        if (key == null) {
            return null;
        }
        final boolean k = (boolean)key;
        return this.containsKey(k) ? Float.valueOf(this.remove(k)) : null;
    }
    
    default boolean containsKey(final boolean key) {
        return true;
    }
    
    @Deprecated
    default boolean containsKey(final Object key) {
        return key != null && this.containsKey((boolean)key);
    }
    
    default void defaultReturnValue(final float rv) {
        throw new UnsupportedOperationException();
    }
    
    default float defaultReturnValue() {
        return 0.0f;
    }
    
    @Deprecated
    default <T> java.util.function.Function<T, Float> compose(final java.util.function.Function<? super T, ? extends Boolean> before) {
        return super.compose((java.util.function.Function<? super T, ?>)before);
    }
    
    @Deprecated
    default <T> java.util.function.Function<Boolean, T> andThen(final java.util.function.Function<? super Float, ? extends T> after) {
        return super.andThen((java.util.function.Function<? super Object, ? extends T>)after);
    }
    
    default Boolean2ByteFunction andThenByte(final Float2ByteFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Byte2FloatFunction composeByte(final Byte2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2ShortFunction andThenShort(final Float2ShortFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Short2FloatFunction composeShort(final Short2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2IntFunction andThenInt(final Float2IntFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Int2FloatFunction composeInt(final Int2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2LongFunction andThenLong(final Float2LongFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Long2FloatFunction composeLong(final Long2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2CharFunction andThenChar(final Float2CharFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Char2FloatFunction composeChar(final Char2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2FloatFunction andThenFloat(final Float2FloatFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Float2FloatFunction composeFloat(final Float2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default Boolean2DoubleFunction andThenDouble(final Float2DoubleFunction after) {
        return k -> after.get(this.get(k));
    }
    
    default Double2FloatFunction composeDouble(final Double2BooleanFunction before) {
        return k -> this.get(before.get(k));
    }
    
    default <T> Boolean2ObjectFunction<T> andThenObject(final Float2ObjectFunction<? extends T> after) {
        return (Boolean2ObjectFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Object2FloatFunction<T> composeObject(final Object2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
    
    default <T> Boolean2ReferenceFunction<T> andThenReference(final Float2ReferenceFunction<? extends T> after) {
        return (Boolean2ReferenceFunction<T>)(k -> after.get(this.get(k)));
    }
    
    default <T> Reference2FloatFunction<T> composeReference(final Reference2BooleanFunction<? super T> before) {
        return k -> this.get(before.getBoolean(k));
    }
}
