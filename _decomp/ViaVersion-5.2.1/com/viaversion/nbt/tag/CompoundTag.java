// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.io.DataOutput;
import java.util.Iterator;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import com.viaversion.nbt.io.TagRegistry;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;
import java.util.LinkedHashMap;
import java.util.Map;

public final class CompoundTag implements Tag, Iterable<Map.Entry<String, Tag>>
{
    public static final int ID = 10;
    private Map<String, Tag> value;
    
    public CompoundTag() {
        this(new LinkedHashMap<String, Tag>());
    }
    
    public CompoundTag(final Map<String, Tag> value) {
        this.value = new LinkedHashMap<String, Tag>(value);
    }
    
    public CompoundTag(final LinkedHashMap<String, Tag> value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public static CompoundTag read(final DataInput in, final TagLimiter tagLimiter, final int nestingLevel) throws IOException {
        tagLimiter.checkLevel(nestingLevel);
        final int newNestingLevel = nestingLevel + 1;
        final CompoundTag compoundTag = new CompoundTag();
        while (true) {
            tagLimiter.countByte();
            final int id = in.readByte();
            if (id == 0) {
                break;
            }
            final String name = in.readUTF();
            tagLimiter.countBytes(2 * name.length());
            Tag tag;
            try {
                tag = TagRegistry.read(id, in, tagLimiter, newNestingLevel);
            }
            catch (final IllegalArgumentException e) {
                throw new IOException("Failed to create tag.", e);
            }
            compoundTag.value.put(name, tag);
        }
        return compoundTag;
    }
    
    @Override
    public Map<String, Tag> getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return this.value.toString();
    }
    
    public void setValue(final Map<String, Tag> value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = new LinkedHashMap<String, Tag>(value);
    }
    
    public void setValue(final LinkedHashMap<String, Tag> value) {
        if (value == null) {
            throw new NullPointerException("value cannot be null");
        }
        this.value = value;
    }
    
    public boolean isEmpty() {
        return this.value.isEmpty();
    }
    
    public boolean contains(final String tagName) {
        return this.value.containsKey(tagName);
    }
    
    @Nullable
    public Tag get(final String tagName) {
        return this.value.get(tagName);
    }
    
    @Nullable
    public <T extends Tag> T getUnchecked(final String tagName) {
        return (T)this.value.get(tagName);
    }
    
    @Nullable
    public StringTag getStringTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof StringTag) ? ((StringTag)tag) : null;
    }
    
    @Nullable
    public CompoundTag getCompoundTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof CompoundTag) ? ((CompoundTag)tag) : null;
    }
    
    @Nullable
    public ListTag<?> getListTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof ListTag) ? ((ListTag)tag) : null;
    }
    
    @Nullable
    public <T extends Tag> ListTag<T> getListTag(final String tagName, final Class<T> type) {
        final Tag tag = this.value.get(tagName);
        if (!(tag instanceof ListTag)) {
            return null;
        }
        final Class<? extends Tag> elementType = ((ListTag)tag).getElementType();
        return (elementType == type || elementType == null) ? ((ListTag)tag) : null;
    }
    
    @Nullable
    public ListTag<? extends NumberTag> getNumberListTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        if (!(tag instanceof ListTag)) {
            return null;
        }
        final Class<? extends Tag> elementType = ((ListTag)tag).getElementType();
        return (elementType == null || NumberTag.class.isAssignableFrom(elementType)) ? ((ListTag)tag) : null;
    }
    
    @Nullable
    public IntTag getIntTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof IntTag) ? ((IntTag)tag) : null;
    }
    
    @Nullable
    public LongTag getLongTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof LongTag) ? ((LongTag)tag) : null;
    }
    
    @Nullable
    public ShortTag getShortTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof ShortTag) ? ((ShortTag)tag) : null;
    }
    
    @Nullable
    public ByteTag getByteTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof ByteTag) ? ((ByteTag)tag) : null;
    }
    
    @Nullable
    public FloatTag getFloatTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof FloatTag) ? ((FloatTag)tag) : null;
    }
    
    @Nullable
    public DoubleTag getDoubleTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof DoubleTag) ? ((DoubleTag)tag) : null;
    }
    
    @Nullable
    public NumberTag getNumberTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag) : null;
    }
    
    @Nullable
    public ByteArrayTag getByteArrayTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof ByteArrayTag) ? ((ByteArrayTag)tag) : null;
    }
    
    @Nullable
    public IntArrayTag getIntArrayTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof IntArrayTag) ? ((IntArrayTag)tag) : null;
    }
    
    @Nullable
    public LongArrayTag getLongArrayTag(final String tagName) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof LongArrayTag) ? ((LongArrayTag)tag) : null;
    }
    
    @Nullable
    public String getString(final String tagName) {
        return this.getString(tagName, null);
    }
    
    @Nullable
    public String getString(final String tagName, @Nullable final String def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof StringTag) ? ((StringTag)tag).getValue() : def;
    }
    
    public int getInt(final String tagName) {
        return this.getInt(tagName, 0);
    }
    
    public int getInt(final String tagName, final int def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asInt() : def;
    }
    
    public long getLong(final String tagName) {
        return this.getLong(tagName, 0L);
    }
    
    public long getLong(final String tagName, final long def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asLong() : def;
    }
    
    public short getShort(final String tagName) {
        return this.getShort(tagName, (short)0);
    }
    
    public short getShort(final String tagName, final short def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asShort() : def;
    }
    
    public byte getByte(final String tagName) {
        return this.getByte(tagName, (byte)0);
    }
    
    public byte getByte(final String tagName, final byte def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asByte() : def;
    }
    
    public float getFloat(final String tagName) {
        return this.getFloat(tagName, 0.0f);
    }
    
    public float getFloat(final String tagName, final float def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asFloat() : def;
    }
    
    public double getDouble(final String tagName) {
        return this.getDouble(tagName, 0.0);
    }
    
    public double getDouble(final String tagName, final double def) {
        final Tag tag = this.value.get(tagName);
        return (tag instanceof NumberTag) ? ((NumberTag)tag).asDouble() : def;
    }
    
    public boolean getBoolean(final String tagName) {
        return this.getBoolean(tagName, false);
    }
    
    public boolean getBoolean(final String tagName, final boolean def) {
        final Tag tag = this.value.get(tagName);
        if (tag instanceof NumberTag) {
            return ((NumberTag)tag).asBoolean();
        }
        return def;
    }
    
    @Nullable
    public Tag put(final String tagName, final Tag tag) {
        if (tag == this) {
            throw new IllegalArgumentException("Cannot add a tag to itself");
        }
        return this.value.put(tagName, tag);
    }
    
    public void putString(final String tagName, final String value) {
        this.value.put(tagName, new StringTag(value));
    }
    
    public void putByte(final String tagName, final byte value) {
        this.value.put(tagName, new ByteTag(value));
    }
    
    public void putInt(final String tagName, final int value) {
        this.value.put(tagName, new IntTag(value));
    }
    
    public void putShort(final String tagName, final short value) {
        this.value.put(tagName, new ShortTag(value));
    }
    
    public void putLong(final String tagName, final long value) {
        this.value.put(tagName, new LongTag(value));
    }
    
    public void putFloat(final String tagName, final float value) {
        this.value.put(tagName, new FloatTag(value));
    }
    
    public void putDouble(final String tagName, final double value) {
        this.value.put(tagName, new DoubleTag(value));
    }
    
    public void putBoolean(final String tagName, final boolean value) {
        this.value.put(tagName, new ByteTag((byte)(value ? 1 : 0)));
    }
    
    public void putAll(final CompoundTag compoundTag) {
        this.value.putAll(compoundTag.value);
    }
    
    @Nullable
    public Tag remove(final String tagName) {
        return this.value.remove(tagName);
    }
    
    @Nullable
    public <T extends Tag> T removeUnchecked(final String tagName) {
        return (T)this.value.remove(tagName);
    }
    
    public Set<String> keySet() {
        return this.value.keySet();
    }
    
    public Collection<Tag> values() {
        return this.value.values();
    }
    
    public Set<Map.Entry<String, Tag>> entrySet() {
        return this.value.entrySet();
    }
    
    public int size() {
        return this.value.size();
    }
    
    public void clear() {
        this.value.clear();
    }
    
    @Override
    public Iterator<Map.Entry<String, Tag>> iterator() {
        return this.value.entrySet().iterator();
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        for (final Map.Entry<String, Tag> entry : this.value.entrySet()) {
            final Tag tag = entry.getValue();
            out.writeByte(tag.getTagId());
            out.writeUTF(entry.getKey());
            tag.write(out);
        }
        out.writeByte(0);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompoundTag tags = (CompoundTag)o;
        return this.value.equals(tags.value);
    }
    
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
    
    @Override
    public CompoundTag copy() {
        final LinkedHashMap<String, Tag> newMap = new LinkedHashMap<String, Tag>();
        for (final Map.Entry<String, Tag> entry : this.value.entrySet()) {
            newMap.put(entry.getKey(), entry.getValue().copy());
        }
        return new CompoundTag(newMap);
    }
    
    @Override
    public int getTagId() {
        return 10;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
}
