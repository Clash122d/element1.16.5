// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion;

import com.viaversion.nbt.conversion.converter.LongArrayTagConverter;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.conversion.converter.IntArrayTagConverter;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.conversion.converter.CompoundTagConverter;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.conversion.converter.ListTagConverter;
import java.util.List;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.conversion.converter.StringTagConverter;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.conversion.converter.ByteArrayTagConverter;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.conversion.converter.DoubleTagConverter;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.conversion.converter.FloatTagConverter;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.conversion.converter.LongTagConverter;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.conversion.converter.IntTagConverter;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.conversion.converter.ShortTagConverter;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.conversion.converter.ByteTagConverter;
import com.viaversion.nbt.tag.ByteTag;
import java.util.HashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import org.jetbrains.annotations.Nullable;
import com.viaversion.nbt.io.TagRegistry;
import java.util.Map;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;

public final class ConverterRegistry
{
    private static final Int2ObjectMap<TagConverter<? extends Tag, ?>> TAG_TO_CONVERTER;
    private static final Map<Class<?>, TagConverter<? extends Tag, ?>> TYPE_TO_CONVERTER;
    
    public static <T extends Tag, V> void register(final Class<T> tag, final Class<? extends V> type, final TagConverter<T, V> converter) {
        final int tagId = TagRegistry.getIdFor(tag);
        if (tagId == -1) {
            throw new IllegalArgumentException("Tag " + tag.getName() + " is not a registered tag.");
        }
        if (ConverterRegistry.TAG_TO_CONVERTER.containsKey(tagId)) {
            throw new IllegalArgumentException("Type conversion to tag " + tag.getName() + " is already registered.");
        }
        if (ConverterRegistry.TYPE_TO_CONVERTER.containsKey(type)) {
            throw new IllegalArgumentException("Tag conversion to type " + type.getName() + " is already registered.");
        }
        ConverterRegistry.TAG_TO_CONVERTER.put(tagId, converter);
        ConverterRegistry.TYPE_TO_CONVERTER.put(type, converter);
    }
    
    public static <T extends Tag, V> void unregister(final Class<T> tag, final Class<V> type) {
        ConverterRegistry.TAG_TO_CONVERTER.remove(TagRegistry.getIdFor(tag));
        ConverterRegistry.TYPE_TO_CONVERTER.remove(type);
    }
    
    @Nullable
    public static <T extends Tag, V> V convertToValue(@Nullable final T tag) throws ConversionException {
        if (tag == null || tag.getValue() == null) {
            return null;
        }
        final TagConverter<T, ? extends V> converter = (TagConverter<T, ? extends V>)ConverterRegistry.TAG_TO_CONVERTER.get(tag.getTagId());
        if (converter == null) {
            throw new ConversionException("Tag type " + tag.getClass().getName() + " has no converter.");
        }
        return (V)converter.convert(tag);
    }
    
    @Nullable
    public static <V, T extends Tag> T convertToTag(@Nullable final V value) throws ConversionException {
        if (value == null) {
            return null;
        }
        final Class<?> valueClass = value.getClass();
        TagConverter<T, ? super V> converter = (TagConverter<T, ? super V>)ConverterRegistry.TYPE_TO_CONVERTER.get(valueClass);
        if (converter == null) {
            for (final Class<?> interfaceClass : valueClass.getInterfaces()) {
                converter = (TagConverter)ConverterRegistry.TYPE_TO_CONVERTER.get(interfaceClass);
                if (converter != null) {
                    break;
                }
            }
            if (converter == null) {
                throw new ConversionException("Value type " + valueClass.getName() + " has no converter.");
            }
        }
        return converter.convert(value);
    }
    
    static {
        TAG_TO_CONVERTER = new Int2ObjectOpenHashMap<TagConverter<? extends Tag, ?>>();
        TYPE_TO_CONVERTER = new HashMap<Class<?>, TagConverter<? extends Tag, ?>>();
        register(ByteTag.class, Byte.class, (TagConverter<ByteTag, Object>)new ByteTagConverter());
        register(ShortTag.class, Short.class, (TagConverter<ShortTag, Object>)new ShortTagConverter());
        register(IntTag.class, Integer.class, (TagConverter<IntTag, Object>)new IntTagConverter());
        register(LongTag.class, Long.class, (TagConverter<LongTag, Object>)new LongTagConverter());
        register(FloatTag.class, Float.class, (TagConverter<FloatTag, Object>)new FloatTagConverter());
        register(DoubleTag.class, Double.class, (TagConverter<DoubleTag, Object>)new DoubleTagConverter());
        register(ByteArrayTag.class, byte[].class, (TagConverter<ByteArrayTag, Object>)new ByteArrayTagConverter());
        register(StringTag.class, String.class, (TagConverter<StringTag, Object>)new StringTagConverter());
        register(ListTag.class, List.class, (TagConverter<ListTag, Object>)new ListTagConverter());
        register(CompoundTag.class, Map.class, (TagConverter<CompoundTag, Object>)new CompoundTagConverter());
        register(IntArrayTag.class, int[].class, (TagConverter<IntArrayTag, Object>)new IntArrayTagConverter());
        register(LongArrayTag.class, long[].class, (TagConverter<LongArrayTag, Object>)new LongArrayTagConverter());
    }
}
