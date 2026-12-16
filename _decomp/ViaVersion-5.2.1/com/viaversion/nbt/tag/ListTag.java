// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import com.viaversion.nbt.stringified.SNBT;
import java.util.Objects;
import java.io.DataOutput;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.io.IOException;
import com.viaversion.nbt.io.TagRegistry;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;
import java.util.ArrayList;
import java.util.List;

public final class ListTag<T extends Tag> implements Tag, Iterable<T>
{
    public static final int ID = 9;
    private Class<T> type;
    private List<T> value;
    
    @Deprecated
    public ListTag() {
        this.value = new ArrayList<T>();
    }
    
    public ListTag(final Class<T> type) {
        this.type = type;
        this.value = new ArrayList<T>();
    }
    
    public ListTag(final List<T> value) {
        this.setValue(value);
    }
    
    public static ListTag<?> read(final DataInput in, final TagLimiter tagLimiter, final int nestingLevel) throws IOException {
        tagLimiter.checkLevel(nestingLevel);
        tagLimiter.countBytes(5);
        final int id = in.readByte();
        Class<? extends Tag> type = null;
        if (id != 0) {
            type = TagRegistry.getClassFor(id);
            if (type == null) {
                throw new IOException("Unknown tag ID in ListTag: " + id);
            }
        }
        return read(in, id, (Class<?>)type, tagLimiter, nestingLevel);
    }
    
    private static <T extends Tag> ListTag<T> read(final DataInput in, final int id, final Class<T> type, final TagLimiter tagLimiter, final int nestingLevel) throws IOException {
        final ListTag<T> listTag = new ListTag<T>(type);
        final int count = in.readInt();
        final int newNestingLevel = nestingLevel + 1;
        for (int index = 0; index < count; ++index) {
            T tag;
            try {
                tag = (T)TagRegistry.read(id, in, tagLimiter, newNestingLevel);
            }
            catch (final IllegalArgumentException e) {
                throw new IOException("Failed to create tag.", e);
            }
            listTag.add(tag);
        }
        return listTag;
    }
    
    @Override
    public List<T> getValue() {
        return this.value;
    }
    
    @Override
    public String asRawString() {
        return this.value.toString();
    }
    
    public void setValue(final List<T> value) {
        this.value = new ArrayList<T>((Collection<? extends T>)value);
        if (!value.isEmpty()) {
            if (this.type == null) {
                this.type = (Class<T>)value.get(0).getClass();
            }
            for (final T t : value) {
                this.checkType(t);
            }
        }
    }
    
    @Nullable
    public Class<? extends Tag> getElementType() {
        return this.type;
    }
    
    public boolean add(final T tag) throws IllegalArgumentException {
        this.checkAddedTag(tag);
        return this.value.add(tag);
    }
    
    private void checkAddedTag(final T tag) {
        if (this.type == null) {
            this.type = (Class<T>)tag.getClass();
        }
        else {
            this.checkType(tag);
        }
    }
    
    private void checkType(final Tag tag) {
        if (tag.getClass() != this.type) {
            throw new IllegalArgumentException("Tag type " + tag.getClass().getSimpleName() + " differs from list type " + this.type.getSimpleName());
        }
    }
    
    public boolean remove(final T tag) {
        return this.value.remove(tag);
    }
    
    public T get(final int index) {
        return this.value.get(index);
    }
    
    public T set(final int index, final T tag) {
        this.checkAddedTag(tag);
        return this.value.set(index, tag);
    }
    
    public T remove(final int index) {
        return this.value.remove(index);
    }
    
    public int size() {
        return this.value.size();
    }
    
    public boolean isEmpty() {
        return this.value.isEmpty();
    }
    
    public Stream<T> stream() {
        return this.value.stream();
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.value.iterator();
    }
    
    @Override
    public void write(final DataOutput out) throws IOException {
        if (this.value.isEmpty()) {
            out.writeByte(0);
        }
        else {
            final int id = TagRegistry.getIdFor(this.type);
            if (id == -1) {
                throw new IOException("ListTag contains unregistered tag class.");
            }
            out.writeByte(id);
        }
        out.writeInt(this.value.size());
        for (final Tag tag : this.value) {
            tag.write(out);
        }
    }
    
    @Override
    public ListTag<T> copy() {
        final ListTag<T> copy = new ListTag<T>(this.type);
        copy.value = new ArrayList<T>(this.value.size());
        for (final T value : this.value) {
            copy.add((T)value.copy());
        }
        return copy;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ListTag<?> tags = (ListTag<?>)o;
        return Objects.equals(this.type, tags.type) && this.value.equals(tags.value);
    }
    
    @Override
    public int hashCode() {
        int result = (this.type != null) ? this.type.hashCode() : 0;
        result = 31 * result + this.value.hashCode();
        return result;
    }
    
    @Override
    public int getTagId() {
        return 9;
    }
    
    @Override
    public String toString() {
        return SNBT.serialize(this);
    }
}
