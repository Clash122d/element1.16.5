// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.Collections;
import com.sk89q.worldedit.util.nbt.NumberBinaryTag;
import java.util.Objects;
import javax.annotation.Nullable;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.BinaryTagType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.util.nbt.BinaryTagLike;
import java.util.List;
import com.sk89q.worldedit.util.nbt.ListBinaryTag;

@Deprecated
public final class ListTag extends Tag
{
    private final ListBinaryTag innerTag;
    
    public ListTag(final Class<? extends Tag> type, final List<? extends Tag> value) {
        this(ListBinaryTag.of((BinaryTagType<? extends BinaryTag>)AdventureNBTConverter.getAdventureType(type), (List<BinaryTag>)value.stream().map((Function<? super Object, ?>)BinaryTagLike::asBinaryTag).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
    }
    
    public ListTag(final ListBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public ListBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    public Class<? extends Tag> getType() {
        return AdventureNBTConverter.getJNBTType(this.innerTag.elementType());
    }
    
    @Override
    public List<Tag> getValue() {
        return this.innerTag.stream().map((Function<? super BinaryTag, ?>)AdventureNBTConverter::fromAdventure).collect((Collector<? super Object, ?, List<Tag>>)Collectors.toList());
    }
    
    public ListTag setValue(final List<Tag> list) {
        return new ListTag(this.getType(), list);
    }
    
    private <T> T accessIfExists(final int index, final Supplier<T> defaultValue, final IntFunction<T> accessor) {
        if (index >= this.innerTag.size()) {
            return defaultValue.get();
        }
        return accessor.apply(index);
    }
    
    @Nullable
    public Tag getIfExists(final int index) {
        return this.accessIfExists(index, () -> null, i -> AdventureNBTConverter.fromAdventure(this.innerTag.get(i)));
    }
    
    public byte[] getByteArray(final int index) {
        final Supplier<byte[]> defaultValue = () -> new byte[0];
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getByteArray);
    }
    
    public byte getByte(final int index) {
        final Supplier<Byte> defaultValue = () -> (Byte)0;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getByte);
    }
    
    public double getDouble(final int index) {
        final Supplier<Double> defaultValue = () -> 0.0;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getDouble);
    }
    
    public double asDouble(final int index) {
        return this.accessIfExists(index, () -> 0.0, i -> {
            final BinaryTag tag = this.innerTag.get(i);
            if (tag instanceof final NumberBinaryTag numberBinaryTag) {
                return numberBinaryTag.doubleValue();
            }
            else {
                return 0.0;
            }
        });
    }
    
    public float getFloat(final int index) {
        final Supplier<Float> defaultValue = () -> 0.0f;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getFloat);
    }
    
    public int[] getIntArray(final int index) {
        final Supplier<int[]> defaultValue = () -> new int[0];
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getIntArray);
    }
    
    public int getInt(final int index) {
        final Supplier<Integer> defaultValue = () -> 0;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getInt);
    }
    
    public int asInt(final int index) {
        return this.accessIfExists(index, () -> 0, i -> {
            final BinaryTag tag = this.innerTag.get(i);
            if (tag instanceof final NumberBinaryTag numberBinaryTag) {
                return numberBinaryTag.intValue();
            }
            else {
                return 0;
            }
        });
    }
    
    public List<Tag> getList(final int index) {
        return this.getListTag(index).getValue();
    }
    
    public ListTag getListTag(final int index) {
        final Supplier<ListBinaryTag> defaultValue = ListBinaryTag::empty;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return new ListTag(this.accessIfExists(index, defaultValue, innerTag::getList));
    }
    
    public <T extends Tag> List<T> getList(final int index, final Class<T> listType) {
        final ListTag listTag = this.getListTag(index);
        if (listTag.getType().equals(listType)) {
            return (List<T>)listTag.getValue();
        }
        return Collections.emptyList();
    }
    
    public long getLong(final int index) {
        final Supplier<Long> defaultValue = () -> 0L;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getLong);
    }
    
    public long asLong(final int index) {
        return this.accessIfExists(index, () -> 0L, i -> {
            final BinaryTag tag = this.innerTag.get(i);
            if (tag instanceof final NumberBinaryTag numberBinaryTag) {
                return numberBinaryTag.longValue();
            }
            else {
                return 0L;
            }
        });
    }
    
    public short getShort(final int index) {
        final Supplier<Short> defaultValue = () -> (Short)0;
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getShort);
    }
    
    public String getString(final int index) {
        final Supplier<String> defaultValue = () -> "";
        final ListBinaryTag innerTag = this.innerTag;
        Objects.requireNonNull(innerTag);
        return this.accessIfExists(index, defaultValue, innerTag::getString);
    }
    
    @Override
    public int getTypeCode() {
        return 9;
    }
}
