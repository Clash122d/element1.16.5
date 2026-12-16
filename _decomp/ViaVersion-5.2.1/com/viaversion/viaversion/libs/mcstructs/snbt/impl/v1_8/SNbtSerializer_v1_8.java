// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_8;

import java.util.Iterator;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.nbt.tag.IntArrayTag;
import java.util.Map;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.ISNbtSerializer;

public class SNbtSerializer_v1_8 implements ISNbtSerializer
{
    @Override
    public String serialize(final Tag tag) throws SNbtSerializeException {
        if (tag instanceof ByteTag) {
            final ByteTag byteTag = (ByteTag)tag;
            return byteTag.getValue() + "b";
        }
        if (tag instanceof ShortTag) {
            final ShortTag shortTag = (ShortTag)tag;
            return shortTag.getValue() + "s";
        }
        if (tag instanceof IntTag) {
            final IntTag intTag = (IntTag)tag;
            return String.valueOf(intTag.getValue());
        }
        if (tag instanceof LongTag) {
            final LongTag longTag = (LongTag)tag;
            return longTag.getValue() + "L";
        }
        if (tag instanceof FloatTag) {
            final FloatTag floatTag = (FloatTag)tag;
            return floatTag.getValue() + "f";
        }
        if (tag instanceof DoubleTag) {
            final DoubleTag doubleTag = (DoubleTag)tag;
            return doubleTag.getValue() + "d";
        }
        if (tag instanceof ByteArrayTag) {
            final ByteArrayTag byteArrayTag = (ByteArrayTag)tag;
            return "[" + byteArrayTag.getValue().length + " bytes]";
        }
        if (tag instanceof StringTag) {
            final StringTag stringTag = (StringTag)tag;
            return "\"" + stringTag.getValue().replace("\"", "\\\"") + "\"";
        }
        if (tag instanceof ListTag) {
            final ListTag<?> listTag = (ListTag<?>)tag;
            final StringBuilder out = new StringBuilder("[");
            for (int i = 0; i < listTag.size(); ++i) {
                if (i != 0) {
                    out.append(",");
                }
                out.append(i).append(":").append(this.serialize((Tag)listTag.get(i)));
            }
            return out.append("]").toString();
        }
        if (tag instanceof CompoundTag) {
            final CompoundTag compoundTag = (CompoundTag)tag;
            final StringBuilder out = new StringBuilder("{");
            for (final Map.Entry<String, Tag> entry : compoundTag.getValue().entrySet()) {
                if (out.length() != 1) {
                    out.append(",");
                }
                out.append(entry.getKey()).append(":").append(this.serialize(entry.getValue()));
            }
            return out.append("}").toString();
        }
        if (tag instanceof IntArrayTag) {
            final IntArrayTag intArrayTag = (IntArrayTag)tag;
            final StringBuilder out = new StringBuilder("[");
            for (final int j : intArrayTag.getValue()) {
                out.append(j).append(",");
            }
            return out.append("]").toString();
        }
        throw new SNbtSerializeException(tag);
    }
}
