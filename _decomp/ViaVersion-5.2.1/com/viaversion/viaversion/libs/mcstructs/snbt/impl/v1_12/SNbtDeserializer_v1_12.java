// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_12;

import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import java.util.regex.Pattern;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.ISNbtDeserializer;

public class SNbtDeserializer_v1_12 implements ISNbtDeserializer<CompoundTag>
{
    private static final Pattern BYTE_PATTERN;
    private static final Pattern SHORT_PATTERN;
    private static final Pattern INT_PATTERN;
    private static final Pattern LONG_PATTERN;
    private static final Pattern FLOAT_PATTERN;
    private static final Pattern DOUBLE_PATTERN;
    private static final Pattern SHORT_DOUBLE_PATTERN;
    
    @Override
    public CompoundTag deserialize(final String s) throws SNbtDeserializeException {
        final StringReader_v1_12 reader = this.makeReader(s);
        final CompoundTag compoundTag = this.readCompound(reader);
        reader.skipWhitespaces();
        if (reader.canRead()) {
            throw this.makeException(reader, "Trailing data found");
        }
        return compoundTag;
    }
    
    @Override
    public Tag deserializeValue(final String s) throws SNbtDeserializeException {
        return this.readValue(this.makeReader(s));
    }
    
    protected CompoundTag readCompound(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        reader.jumpTo('{');
        final CompoundTag compound = new CompoundTag();
        reader.skipWhitespaces();
        while (reader.canRead() && reader.peek() != '}') {
            final String key = reader.readString();
            if (key == null) {
                throw this.makeException(reader, "Expected key");
            }
            if (key.isEmpty()) {
                throw this.makeException(reader, "Expected non-empty key");
            }
            reader.jumpTo(':');
            compound.put(key, this.readValue(reader));
            if (!this.hasNextValue(reader)) {
                break;
            }
            if (!reader.canRead()) {
                throw this.makeException(reader, "Expected key");
            }
        }
        reader.jumpTo('}');
        return compound;
    }
    
    protected Tag readListOrArray(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        if (reader.canRead(2) && !this.isQuote(reader.charAt(1)) && reader.charAt(2) == ';') {
            return this.readArray(reader);
        }
        return this.readList(reader);
    }
    
    protected ListTag<Tag> readList(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        reader.jumpTo('[');
        reader.skipWhitespaces();
        if (!reader.canRead()) {
            throw this.makeException(reader, "Expected value");
        }
        final ListTag<Tag> list = new ListTag<Tag>();
        while (reader.peek() != ']') {
            final Tag tag = this.readValue(reader);
            list.add(tag);
            if (!this.hasNextValue(reader)) {
                break;
            }
            if (!reader.canRead()) {
                throw this.makeException(reader, "Expected value");
            }
        }
        reader.jumpTo(']');
        return list;
    }
    
    protected <T extends NumberTag> ListTag<T> readPrimitiveList(final StringReader_v1_12 reader, final Class<T> primitiveType, final Class<? extends Tag> arrayType) throws SNbtDeserializeException {
        final ListTag<T> list = new ListTag<T>();
        while (reader.peek() != ']') {
            final Tag tag = this.readValue(reader);
            if (!primitiveType.isAssignableFrom(tag.getClass())) {
                throw new SNbtDeserializeException("Unable to insert " + tag.getClass().getSimpleName() + " into " + arrayType.getSimpleName());
            }
            list.add((T)tag);
            if (!this.hasNextValue(reader)) {
                break;
            }
            if (!reader.canRead()) {
                throw this.makeException(reader, "Expected value");
            }
        }
        reader.jumpTo(']');
        return list;
    }
    
    protected Tag readArray(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        reader.jumpTo('[');
        final char c = reader.read();
        reader.read();
        reader.skipWhitespaces();
        if (!reader.canRead()) {
            throw this.makeException(reader, "Expected value");
        }
        if (c == 'B') {
            final ListTag<ByteTag> tags = this.readPrimitiveList(reader, ByteTag.class, ByteArrayTag.class);
            final byte[] array = new byte[tags.size()];
            for (int i = 0; i < tags.size(); ++i) {
                array[i] = tags.get(i).asByte();
            }
            return new ByteArrayTag(array);
        }
        if (c == 'L') {
            final ListTag<LongTag> tags2 = this.readPrimitiveList(reader, LongTag.class, LongArrayTag.class);
            final long[] array2 = new long[tags2.size()];
            for (int i = 0; i < tags2.size(); ++i) {
                array2[i] = tags2.get(i).asLong();
            }
            return new LongArrayTag(array2);
        }
        if (c == 'I') {
            final ListTag<IntTag> tags3 = this.readPrimitiveList(reader, IntTag.class, IntArrayTag.class);
            final int[] array3 = new int[tags3.size()];
            for (int i = 0; i < tags3.size(); ++i) {
                array3[i] = tags3.get(i).asInt();
            }
            return new IntArrayTag(array3);
        }
        throw new SNbtDeserializeException("Invalid array type '" + c + "' found");
    }
    
    protected Tag readValue(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        reader.skipWhitespaces();
        if (!reader.canRead()) {
            throw this.makeException(reader, "Expected value");
        }
        final char c = reader.peek();
        if (c == '{') {
            return this.readCompound(reader);
        }
        if (c == '[') {
            return this.readListOrArray(reader);
        }
        return this.readPrimitive(reader);
    }
    
    protected Tag readPrimitive(final StringReader_v1_12 reader) throws SNbtDeserializeException {
        reader.skipWhitespaces();
        if (this.isQuote(reader.peek())) {
            return new StringTag(reader.readQuotedString());
        }
        final String value = reader.readUnquotedString();
        if (value.isEmpty()) {
            throw this.makeException(reader, "Expected value");
        }
        return this.readPrimitive(value);
    }
    
    protected Tag readPrimitive(final String value) {
        try {
            if (SNbtDeserializer_v1_12.FLOAT_PATTERN.matcher(value).matches()) {
                return new FloatTag(Float.parseFloat(value.substring(0, value.length() - 1)));
            }
            if (SNbtDeserializer_v1_12.BYTE_PATTERN.matcher(value).matches()) {
                return new ByteTag(Byte.parseByte(value.substring(0, value.length() - 1)));
            }
            if (SNbtDeserializer_v1_12.LONG_PATTERN.matcher(value).matches()) {
                return new LongTag(Long.parseLong(value.substring(0, value.length() - 1)));
            }
            if (SNbtDeserializer_v1_12.SHORT_PATTERN.matcher(value).matches()) {
                return new ShortTag(Short.parseShort(value.substring(0, value.length() - 1)));
            }
            if (SNbtDeserializer_v1_12.INT_PATTERN.matcher(value).matches()) {
                return new IntTag(Integer.parseInt(value));
            }
            if (SNbtDeserializer_v1_12.DOUBLE_PATTERN.matcher(value).matches()) {
                return new DoubleTag(Double.parseDouble(value.substring(0, value.length() - 1)));
            }
            if (SNbtDeserializer_v1_12.SHORT_DOUBLE_PATTERN.matcher(value).matches()) {
                return new DoubleTag(Double.parseDouble(value));
            }
            if (value.equalsIgnoreCase("false")) {
                return new ByteTag((byte)0);
            }
            if (value.equalsIgnoreCase("true")) {
                return new ByteTag((byte)1);
            }
        }
        catch (final NumberFormatException ex) {}
        return new StringTag(value);
    }
    
    protected boolean hasNextValue(final StringReader_v1_12 reader) {
        reader.skipWhitespaces();
        if (reader.canRead() && reader.peek() == ',') {
            reader.skip();
            reader.skipWhitespaces();
            return true;
        }
        return false;
    }
    
    protected SNbtDeserializeException makeException(final StringReader_v1_12 reader, final String message) {
        return new SNbtDeserializeException(message, reader.getString(), reader.getIndex());
    }
    
    protected StringReader_v1_12 makeReader(final String string) {
        return new StringReader_v1_12(string);
    }
    
    protected boolean isQuote(final char c) {
        return c == '\"';
    }
    
    static {
        BYTE_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)b", 2);
        SHORT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)s", 2);
        INT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)");
        LONG_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)l", 2);
        FLOAT_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?f", 2);
        DOUBLE_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?d", 2);
        SHORT_DOUBLE_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?", 2);
    }
}
