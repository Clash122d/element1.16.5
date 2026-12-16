// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.io;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.LongArrayTag;
import java.io.IOException;
import com.viaversion.nbt.limiter.TagLimiter;
import java.io.DataInput;
import org.jetbrains.annotations.Nullable;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;

public final class TagRegistry
{
    public static final int END = 0;
    private static final int HIGHEST_ID = 12;
    private static final RegisteredTagType[] TAGS;
    private static final Object2IntMap<Class<? extends Tag>> TAG_TO_ID;
    
    public static <T extends Tag> void register(final int id, final Class<T> tag, final TagSupplier<T> supplier) {
        if (id < 0 || id > 12) {
            throw new IllegalArgumentException("Tag ID must be between 0 and 12");
        }
        if (TagRegistry.TAGS[id] != null) {
            throw new IllegalArgumentException("Tag ID \"" + id + "\" is already in use.");
        }
        if (TagRegistry.TAG_TO_ID.containsKey(tag)) {
            throw new IllegalArgumentException("Tag \"" + tag.getSimpleName() + "\" is already registered.");
        }
        TagRegistry.TAGS[id] = new RegisteredTagType((Class)tag, (TagSupplier)supplier);
        TagRegistry.TAG_TO_ID.put(tag, id);
    }
    
    @Nullable
    public static Class<? extends Tag> getClassFor(final int id) {
        return (id >= 0 && id < TagRegistry.TAGS.length) ? TagRegistry.TAGS[id].type : null;
    }
    
    public static int getIdFor(final Class<? extends Tag> clazz) {
        return TagRegistry.TAG_TO_ID.getInt(clazz);
    }
    
    public static Tag read(final int id, final DataInput in, final TagLimiter tagLimiter, final int nestingLevel) throws IOException {
        final TagSupplier<?> supplier = (id > 0 && id < TagRegistry.TAGS.length) ? TagRegistry.TAGS[id].supplier : null;
        if (supplier == null) {
            throw new IllegalArgumentException("Could not find tag with ID \"" + id + "\".");
        }
        return (Tag)supplier.create(in, tagLimiter, nestingLevel);
    }
    
    static {
        TAGS = new RegisteredTagType[13];
        (TAG_TO_ID = new Object2IntOpenHashMap<Class<? extends Tag>>()).defaultReturnValue(-1);
        register(1, ByteTag.class, (in, tagLimiter, nestingLevel) -> ByteTag.read(in, tagLimiter));
        register(2, ShortTag.class, (in, tagLimiter, nestingLevel) -> ShortTag.read(in, tagLimiter));
        register(3, IntTag.class, (in, tagLimiter, nestingLevel) -> IntTag.read(in, tagLimiter));
        register(4, LongTag.class, (in, tagLimiter, nestingLevel) -> LongTag.read(in, tagLimiter));
        register(5, FloatTag.class, (in, tagLimiter, nestingLevel) -> FloatTag.read(in, tagLimiter));
        register(6, DoubleTag.class, (in, tagLimiter, nestingLevel) -> DoubleTag.read(in, tagLimiter));
        register(7, ByteArrayTag.class, (in, tagLimiter, nestingLevel) -> ByteArrayTag.read(in, tagLimiter));
        register(8, StringTag.class, (in, tagLimiter, nestingLevel) -> StringTag.read(in, tagLimiter));
        register(9, ListTag.class, ListTag::read);
        register(10, CompoundTag.class, CompoundTag::read);
        register(11, IntArrayTag.class, (in, tagLimiter, nestingLevel) -> IntArrayTag.read(in, tagLimiter));
        register(12, LongArrayTag.class, (in, tagLimiter, nestingLevel) -> LongArrayTag.read(in, tagLimiter));
    }
    
    private static final class RegisteredTagType
    {
        private final Class<? extends Tag> type;
        private final TagSupplier<? extends Tag> supplier;
        
        private <T extends Tag> RegisteredTagType(final Class<T> type, final TagSupplier<T> supplier) {
            this.type = type;
            this.supplier = supplier;
        }
    }
    
    @FunctionalInterface
    public interface TagSupplier<T extends Tag>
    {
        T create(final DataInput p0, final TagLimiter p1, final int p2) throws IOException;
    }
}
