// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.stringified;

import java.util.Iterator;
import java.util.Map;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;

final class TagStringWriter
{
    private final StringBuilder out;
    private boolean needsSeparator;
    
    public TagStringWriter(final StringBuilder out) {
        this.out = out;
    }
    
    public TagStringWriter writeTag(final Tag tag) {
        if (tag instanceof CompoundTag) {
            return this.writeCompound((CompoundTag)tag);
        }
        if (tag instanceof ListTag) {
            return this.writeList((ListTag<?>)tag);
        }
        if (tag instanceof ByteArrayTag) {
            return this.writeByteArray((ByteArrayTag)tag);
        }
        if (tag instanceof IntArrayTag) {
            return this.writeIntArray((IntArrayTag)tag);
        }
        if (tag instanceof LongArrayTag) {
            return this.writeLongArray((LongArrayTag)tag);
        }
        if (tag instanceof StringTag) {
            return this.value(((StringTag)tag).getValue(), '\0');
        }
        if (tag instanceof ByteTag) {
            return this.value(Byte.toString(((NumberTag)tag).asByte()), 'b');
        }
        if (tag instanceof ShortTag) {
            return this.value(Short.toString(((NumberTag)tag).asShort()), 's');
        }
        if (tag instanceof IntTag) {
            return this.value(Integer.toString(((NumberTag)tag).asInt()), 'i');
        }
        if (tag instanceof LongTag) {
            return this.value(Long.toString(((NumberTag)tag).asLong()), Character.toUpperCase('l'));
        }
        if (tag instanceof FloatTag) {
            return this.value(Float.toString(((NumberTag)tag).asFloat()), 'f');
        }
        if (tag instanceof DoubleTag) {
            return this.value(Double.toString(((NumberTag)tag).asDouble()), 'd');
        }
        throw new IllegalArgumentException("Unknown tag type: " + tag.getClass().getSimpleName());
    }
    
    private TagStringWriter writeCompound(final CompoundTag tag) {
        this.beginCompound();
        for (final Map.Entry<String, Tag> entry : tag.entrySet()) {
            this.key(entry.getKey());
            this.writeTag(entry.getValue());
        }
        this.endCompound();
        return this;
    }
    
    private TagStringWriter writeList(final ListTag<?> tag) {
        this.beginList();
        for (final Tag el : tag) {
            this.printAndResetSeparator();
            this.writeTag(el);
        }
        this.endList();
        return this;
    }
    
    private TagStringWriter writeByteArray(final ByteArrayTag tag) {
        this.beginArray('b');
        final byte[] value = tag.getValue();
        for (int i = 0, length = value.length; i < length; ++i) {
            this.printAndResetSeparator();
            this.value(Byte.toString(value[i]), 'b');
        }
        this.endArray();
        return this;
    }
    
    private TagStringWriter writeIntArray(final IntArrayTag tag) {
        this.beginArray('i');
        final int[] value = tag.getValue();
        for (int i = 0, length = value.length; i < length; ++i) {
            this.printAndResetSeparator();
            this.value(Integer.toString(value[i]), 'i');
        }
        this.endArray();
        return this;
    }
    
    private TagStringWriter writeLongArray(final LongArrayTag tag) {
        this.beginArray('l');
        final long[] value = tag.getValue();
        for (int i = 0, length = value.length; i < length; ++i) {
            this.printAndResetSeparator();
            this.value(Long.toString(value[i]), 'l');
        }
        this.endArray();
        return this;
    }
    
    public TagStringWriter beginCompound() {
        this.printAndResetSeparator();
        this.out.append('{');
        return this;
    }
    
    public TagStringWriter endCompound() {
        this.out.append('}');
        this.needsSeparator = true;
        return this;
    }
    
    public TagStringWriter key(final String key) {
        this.printAndResetSeparator();
        this.writeMaybeQuoted(key, false);
        this.out.append(':');
        return this;
    }
    
    public TagStringWriter value(final String value, final char valueType) {
        if (valueType == '\0') {
            this.writeMaybeQuoted(value, true);
        }
        else {
            this.out.append(value);
            if (valueType != 'i') {
                this.out.append(valueType);
            }
        }
        this.needsSeparator = true;
        return this;
    }
    
    public TagStringWriter beginList() {
        this.printAndResetSeparator();
        this.out.append('[');
        return this;
    }
    
    public TagStringWriter endList() {
        this.out.append(']');
        this.needsSeparator = true;
        return this;
    }
    
    private TagStringWriter beginArray(final char type) {
        this.beginList().out.append(type).append(';');
        return this;
    }
    
    private TagStringWriter endArray() {
        return this.endList();
    }
    
    private void writeMaybeQuoted(final String content, boolean requireQuotes) {
        if (!requireQuotes) {
            for (int i = 0; i < content.length(); ++i) {
                if (!Tokens.id(content.charAt(i))) {
                    requireQuotes = true;
                    break;
                }
            }
        }
        if (requireQuotes) {
            this.out.append('\"');
            this.out.append(escape(content, '\"'));
            this.out.append('\"');
        }
        else {
            this.out.append(content);
        }
    }
    
    private static String escape(final String content, final char quoteChar) {
        final StringBuilder output = new StringBuilder(content.length());
        for (int i = 0; i < content.length(); ++i) {
            final char c = content.charAt(i);
            if (c == quoteChar || c == '\\') {
                output.append('\\');
            }
            output.append(c);
        }
        return output.toString();
    }
    
    private void printAndResetSeparator() {
        if (this.needsSeparator) {
            this.out.append(',');
            this.needsSeparator = false;
        }
    }
}
