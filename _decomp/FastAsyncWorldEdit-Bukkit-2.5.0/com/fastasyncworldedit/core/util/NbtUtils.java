// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.HashMap;
import java.util.Map;
import com.sk89q.worldedit.util.nbt.ShortBinaryTag;
import com.sk89q.worldedit.util.nbt.ByteBinaryTag;
import com.sk89q.worldedit.util.nbt.IntBinaryTag;
import com.sk89q.worldedit.util.nbt.BinaryTagTypes;
import com.sk89q.worldedit.world.storage.InvalidFormatException;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.BinaryTagType;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;

public class NbtUtils
{
    public static <T extends BinaryTag> T getChildTag(final CompoundBinaryTag tag, final String key, final BinaryTagType<T> expected) throws InvalidFormatException {
        final BinaryTag childTag = tag.get(key);
        if (childTag == null) {
            throw new InvalidFormatException("Missing a \"" + key + "\" tag");
        }
        if (childTag.type().id() != expected.id()) {
            throw new InvalidFormatException(key + " tag is not of tag type " + expected);
        }
        final T childTagCast = (T)childTag;
        return childTagCast;
    }
    
    public static int getInt(final CompoundBinaryTag tag, final String key) throws InvalidFormatException {
        final BinaryTag childTag = tag.get(key);
        if (childTag == null) {
            throw new InvalidFormatException("Missing a \"" + key + "\" tag");
        }
        final BinaryTagType<?> type = childTag.type();
        if (type == BinaryTagTypes.INT) {
            return ((IntBinaryTag)childTag).intValue();
        }
        if (type == BinaryTagTypes.BYTE) {
            return ((ByteBinaryTag)childTag).intValue();
        }
        if (type == BinaryTagTypes.SHORT) {
            return ((ShortBinaryTag)childTag).intValue();
        }
        throw new InvalidFormatException(key + " tag is not of int, short or byte tag type.");
    }
    
    public static Map<String, BinaryTag> getCompoundBinaryTagValues(final CompoundBinaryTag tag) {
        final Map<String, BinaryTag> value = new HashMap<String, BinaryTag>();
        tag.forEach(e -> value.put(e.getKey(), e.getValue()));
        return value;
    }
}
