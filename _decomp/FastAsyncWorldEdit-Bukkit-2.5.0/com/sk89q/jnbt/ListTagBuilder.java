// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.ListBinaryTag;

@Deprecated
public class ListTagBuilder
{
    private final ListBinaryTag.Builder<BinaryTag> builder;
    
    ListTagBuilder(final Class<? extends Tag> type) {
        Preconditions.checkNotNull((Object)type);
        this.builder = (ListBinaryTag.Builder<BinaryTag>)((type != EndTag.class) ? ListBinaryTag.builder(AdventureNBTConverter.getAdventureType(type)) : ListBinaryTag.builder());
    }
    
    public ListTagBuilder add(final Tag value) {
        Preconditions.checkNotNull((Object)value);
        this.builder.add(value.asBinaryTag());
        return this;
    }
    
    public ListTagBuilder addAll(final Collection<? extends Tag> value) {
        Preconditions.checkNotNull((Object)value);
        for (final Tag v : value) {
            this.add(v);
        }
        return this;
    }
    
    public ListTag build() {
        return new ListTag(this.builder.build());
    }
    
    public static ListTagBuilder create(final Class<? extends Tag> type) {
        return new ListTagBuilder(type);
    }
    
    public static ListTagBuilder createWith(final Tag... entries) {
        Preconditions.checkNotNull((Object)entries);
        if (entries.length == 0) {
            throw new IllegalArgumentException("This method needs an array of at least one entry");
        }
        final Class<? extends Tag> type = entries[0].getClass();
        for (int i = 1; i < entries.length; ++i) {
            if (!type.isInstance(entries[i])) {
                throw new IllegalArgumentException("An array of different tag types was provided");
            }
        }
        final ListTagBuilder builder = new ListTagBuilder(type);
        builder.addAll(Arrays.asList(entries));
        return builder;
    }
}
