// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.UUID;
import com.sk89q.worldedit.world.storage.InvalidFormatException;
import java.util.Map;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.util.nbt.BinaryTagTypes;

@Deprecated
public final class NBTUtils
{
    private NBTUtils() {
    }
    
    public static String getTypeName(final Class<? extends Tag> clazz) {
        if (clazz.equals(ByteArrayTag.class)) {
            return "TAG_Byte_Array";
        }
        if (clazz.equals(ByteTag.class)) {
            return "TAG_Byte";
        }
        if (clazz.equals(CompoundTag.class)) {
            return "TAG_Compound";
        }
        if (clazz.equals(DoubleTag.class)) {
            return "TAG_Double";
        }
        if (clazz.equals(EndTag.class)) {
            return "TAG_End";
        }
        if (clazz.equals(FloatTag.class)) {
            return "TAG_Float";
        }
        if (clazz.equals(IntTag.class)) {
            return "TAG_Int";
        }
        if (clazz.equals(ListTag.class)) {
            return "TAG_List";
        }
        if (clazz.equals(LongTag.class)) {
            return "TAG_Long";
        }
        if (clazz.equals(ShortTag.class)) {
            return "TAG_Short";
        }
        if (clazz.equals(StringTag.class)) {
            return "TAG_String";
        }
        if (clazz.equals(IntArrayTag.class)) {
            return "TAG_Int_Array";
        }
        if (clazz.equals(LongArrayTag.class)) {
            return "TAG_Long_Array";
        }
        throw new IllegalArgumentException("Invalid tag class (" + clazz.getName() + ").");
    }
    
    public static int getTypeCode(final Class<? extends Tag> clazz) {
        if (LazyCompoundTag.class.isAssignableFrom(clazz)) {
            return BinaryTagTypes.COMPOUND.id();
        }
        return AdventureNBTConverter.getAdventureType(clazz).id();
    }
    
    public static Class<? extends Tag> getTypeClass(final int type) {
        switch (type) {
            case 0: {
                return EndTag.class;
            }
            case 1: {
                return ByteTag.class;
            }
            case 2: {
                return ShortTag.class;
            }
            case 3: {
                return IntTag.class;
            }
            case 4: {
                return LongTag.class;
            }
            case 5: {
                return FloatTag.class;
            }
            case 6: {
                return DoubleTag.class;
            }
            case 7: {
                return ByteArrayTag.class;
            }
            case 8: {
                return StringTag.class;
            }
            case 9: {
                return ListTag.class;
            }
            case 10: {
                return CompoundTag.class;
            }
            case 11: {
                return IntArrayTag.class;
            }
            case 12: {
                return LongArrayTag.class;
            }
            default: {
                throw new IllegalArgumentException("Invalid tag type : " + type);
            }
        }
    }
    
    public static Vector3 toVector(final ListTag listTag) {
        Preconditions.checkNotNull((Object)listTag);
        return Vector3.at(listTag.asDouble(0), listTag.asDouble(1), listTag.asDouble(2));
    }
    
    public static <T extends Tag> T getChildTag(final Map<String, Tag> items, final String key, final Class<T> expected) throws InvalidFormatException {
        if (!items.containsKey(key)) {
            throw new InvalidFormatException("Missing a \"" + key + "\" tag");
        }
        final Tag tag = items.get(key);
        if (!expected.isInstance(tag)) {
            throw new InvalidFormatException(key + " tag is not of tag type " + expected.getName());
        }
        return expected.cast(tag);
    }
    
    public static void addUUIDToMap(final Map<String, Tag> map, final UUID uuid) {
        final int[] uuidArray = { (int)(uuid.getMostSignificantBits() >> 32), (int)uuid.getMostSignificantBits(), (int)(uuid.getLeastSignificantBits() >> 32), (int)uuid.getLeastSignificantBits() };
        map.put("UUID", new IntArrayTag(uuidArray));
        map.put("UUIDMost", new LongTag(uuid.getMostSignificantBits()));
        map.put("UUIDLeast", new LongTag(uuid.getLeastSignificantBits()));
        map.put("WorldUUIDMost", new LongTag(uuid.getMostSignificantBits()));
        map.put("WorldUUIDLeast", new LongTag(uuid.getLeastSignificantBits()));
        map.put("PersistentIDMSB", new LongTag(uuid.getMostSignificantBits()));
        map.put("PersistentIDLSB", new LongTag(uuid.getLeastSignificantBits()));
    }
}
