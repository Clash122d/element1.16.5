// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_12;

import java.util.Iterator;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.nbt.tag.LongArrayTag;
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
import java.util.regex.Pattern;
import com.viaversion.viaversion.libs.mcstructs.snbt.ISNbtSerializer;

public class SNbtSerializer_v1_12 implements ISNbtSerializer
{
    private static final Pattern ESCAPE_PATTERN;
    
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
            final StringBuilder out = new StringBuilder("[B;");
            for (int i = 0; i < byteArrayTag.length(); ++i) {
                if (i != 0) {
                    out.append(",");
                }
                out.append(byteArrayTag.get(i)).append("B");
            }
            return out.append("]").toString();
        }
        if (tag instanceof StringTag) {
            final StringTag stringTag = (StringTag)tag;
            return this.escape(stringTag.getValue());
        }
        if (tag instanceof ListTag) {
            final ListTag<?> listTag = (ListTag<?>)tag;
            final StringBuilder out = new StringBuilder("[");
            for (int i = 0; i < listTag.size(); ++i) {
                if (i != 0) {
                    out.append(",");
                }
                out.append(this.serialize((Tag)listTag.get(i)));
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
                out.append(this.checkEscape(entry.getKey())).append(":").append(this.serialize(entry.getValue()));
            }
            return out.append("}").toString();
        }
        if (tag instanceof IntArrayTag) {
            final IntArrayTag intArrayTag = (IntArrayTag)tag;
            final StringBuilder out = new StringBuilder("[I;");
            for (int i = 0; i < intArrayTag.length(); ++i) {
                if (i != 0) {
                    out.append(",");
                }
                out.append(intArrayTag.get(i));
            }
            return out.append("]").toString();
        }
        if (tag instanceof LongArrayTag) {
            final LongArrayTag longArrayTag = (LongArrayTag)tag;
            final StringBuilder out = new StringBuilder("[L;");
            for (int i = 0; i < longArrayTag.length(); ++i) {
                if (i != 0) {
                    out.append(",");
                }
                out.append(longArrayTag.get(i)).append("L");
            }
            return out.append("]").toString();
        }
        throw new SNbtSerializeException(tag);
    }
    
    protected String checkEscape(final String s) {
        if (SNbtSerializer_v1_12.ESCAPE_PATTERN.matcher(s).matches()) {
            return s;
        }
        return this.escape(s);
    }
    
    protected String escape(final String s) {
        final StringBuilder out = new StringBuilder("\"");
        final char[] charArray;
        final char[] chars = charArray = s.toCharArray();
        for (final char c : charArray) {
            if (c == '\\' || c == '\"') {
                out.append("\\");
            }
            out.append(c);
        }
        return out.append("\"").toString();
    }
    
    static {
        ESCAPE_PATTERN = Pattern.compile("[A-Za-z0-9._+-]+");
    }
}
