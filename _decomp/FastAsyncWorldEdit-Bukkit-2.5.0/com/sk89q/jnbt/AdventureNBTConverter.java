// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import com.sk89q.worldedit.util.nbt.BinaryTagTypes;
import com.google.common.collect.ImmutableBiMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import java.util.Objects;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import java.util.function.Function;
import java.util.Map;
import com.sk89q.worldedit.util.nbt.BinaryTagType;
import com.google.common.collect.BiMap;

@Deprecated(forRemoval = true)
public class AdventureNBTConverter
{
    private static final BiMap<Class<? extends Tag>, BinaryTagType<?>> TAG_TYPES;
    private static final Map<BinaryTagType<?>, Function<BinaryTag, Tag>> CONVERSION;
    
    public static BinaryTagType<?> getAdventureType(final Class<? extends Tag> type) {
        return Objects.requireNonNull(AdventureNBTConverter.TAG_TYPES.get((Object)type), () -> "Missing entry for " + type);
    }
    
    public static Class<? extends Tag> getJNBTType(final BinaryTagType<?> type) {
        return Objects.requireNonNull(AdventureNBTConverter.TAG_TYPES.inverse().get((Object)type), () -> "Missing entry for " + type);
    }
    
    private AdventureNBTConverter() {
    }
    
    public static Tag fromAdventure(final BinaryTag other) {
        if (other == null) {
            return null;
        }
        final Function<BinaryTag, Tag> conversion = AdventureNBTConverter.CONVERSION.get(other.type());
        if (conversion == null) {
            throw new IllegalArgumentException("Can't convert other of type " + other.getClass().getCanonicalName());
        }
        return conversion.apply(other);
    }
    
    static {
        TAG_TYPES = (BiMap)new ImmutableBiMap.Builder().put((Object)ByteArrayTag.class, (Object)BinaryTagTypes.BYTE_ARRAY).put((Object)ByteTag.class, (Object)BinaryTagTypes.BYTE).put((Object)CompoundTag.class, (Object)BinaryTagTypes.COMPOUND).put((Object)DoubleTag.class, (Object)BinaryTagTypes.DOUBLE).put((Object)EndTag.class, (Object)BinaryTagTypes.END).put((Object)FloatTag.class, (Object)BinaryTagTypes.FLOAT).put((Object)IntArrayTag.class, (Object)BinaryTagTypes.INT_ARRAY).put((Object)IntTag.class, (Object)BinaryTagTypes.INT).put((Object)ListTag.class, (Object)BinaryTagTypes.LIST).put((Object)LongArrayTag.class, (Object)BinaryTagTypes.LONG_ARRAY).put((Object)LongTag.class, (Object)BinaryTagTypes.LONG).put((Object)ShortTag.class, (Object)BinaryTagTypes.SHORT).put((Object)StringTag.class, (Object)BinaryTagTypes.STRING).build();
        final ImmutableMap.Builder<BinaryTagType<?>, Function<BinaryTag, Tag>> conversion = (ImmutableMap.Builder<BinaryTagType<?>, Function<BinaryTag, Tag>>)ImmutableMap.builder();
        for (final Map.Entry<Class<? extends Tag>, BinaryTagType<?>> tag : AdventureNBTConverter.TAG_TYPES.entrySet()) {
            final Constructor[] constructors2;
            final Constructor<?>[] constructors = constructors2 = tag.getKey().getConstructors();
            for (final Constructor<?> c : constructors2) {
                if (c.getParameterCount() == 1 && BinaryTag.class.isAssignableFrom(c.getParameterTypes()[0])) {
                    conversion.put((Object)tag.getValue(), binaryTag -> {
                        try {
                            return (Tag)c.newInstance(binaryTag);
                        }
                        catch (final InstantiationException | IllegalAccessException e) {
                            throw new IllegalStateException(e);
                        }
                        catch (final InvocationTargetException e2) {
                            throw (RuntimeException)e2.getCause();
                        }
                    });
                    break;
                }
            }
        }
        CONVERSION = (Map)conversion.build();
    }
}
