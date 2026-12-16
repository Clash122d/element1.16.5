// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_15_2to1_16.data;

import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import java.util.Arrays;
import com.viaversion.nbt.tag.CompoundTag;

public class DimensionRegistries1_16
{
    private static final CompoundTag DIMENSIONS_TAG;
    private static final String[] WORLD_NAMES;
    
    public static CompoundTag getDimensionsTag() {
        return DimensionRegistries1_16.DIMENSIONS_TAG.copy();
    }
    
    public static String[] getWorldNames() {
        return Arrays.copyOf(DimensionRegistries1_16.WORLD_NAMES, DimensionRegistries1_16.WORLD_NAMES.length);
    }
    
    private static CompoundTag createOverworldEntry() {
        final CompoundTag tag = new CompoundTag();
        tag.put("name", new StringTag("minecraft:overworld"));
        tag.put("has_ceiling", new ByteTag((byte)0));
        addSharedOverwaldEntries(tag);
        return tag;
    }
    
    private static CompoundTag createOverworldCavesEntry() {
        final CompoundTag tag = new CompoundTag();
        tag.put("name", new StringTag("minecraft:overworld_caves"));
        tag.put("has_ceiling", new ByteTag((byte)1));
        addSharedOverwaldEntries(tag);
        return tag;
    }
    
    private static void addSharedOverwaldEntries(final CompoundTag tag) {
        tag.put("piglin_safe", new ByteTag((byte)0));
        tag.put("natural", new ByteTag((byte)1));
        tag.put("ambient_light", new FloatTag(0.0f));
        tag.put("infiniburn", new StringTag("minecraft:infiniburn_overworld"));
        tag.put("respawn_anchor_works", new ByteTag((byte)0));
        tag.put("has_skylight", new ByteTag((byte)1));
        tag.put("bed_works", new ByteTag((byte)1));
        tag.put("has_raids", new ByteTag((byte)1));
        tag.put("logical_height", new IntTag(256));
        tag.put("shrunk", new ByteTag((byte)0));
        tag.put("ultrawarm", new ByteTag((byte)0));
    }
    
    private static CompoundTag createNetherEntry() {
        final CompoundTag tag = new CompoundTag();
        tag.put("piglin_safe", new ByteTag((byte)1));
        tag.put("natural", new ByteTag((byte)0));
        tag.put("ambient_light", new FloatTag(0.1f));
        tag.put("infiniburn", new StringTag("minecraft:infiniburn_nether"));
        tag.put("respawn_anchor_works", new ByteTag((byte)1));
        tag.put("has_skylight", new ByteTag((byte)0));
        tag.put("bed_works", new ByteTag((byte)0));
        tag.put("fixed_time", new LongTag(18000L));
        tag.put("has_raids", new ByteTag((byte)0));
        tag.put("name", new StringTag("minecraft:the_nether"));
        tag.put("logical_height", new IntTag(128));
        tag.put("shrunk", new ByteTag((byte)1));
        tag.put("ultrawarm", new ByteTag((byte)1));
        tag.put("has_ceiling", new ByteTag((byte)1));
        return tag;
    }
    
    private static CompoundTag createEndEntry() {
        final CompoundTag tag = new CompoundTag();
        tag.put("piglin_safe", new ByteTag((byte)0));
        tag.put("natural", new ByteTag((byte)0));
        tag.put("ambient_light", new FloatTag(0.0f));
        tag.put("infiniburn", new StringTag("minecraft:infiniburn_end"));
        tag.put("respawn_anchor_works", new ByteTag((byte)0));
        tag.put("has_skylight", new ByteTag((byte)0));
        tag.put("bed_works", new ByteTag((byte)0));
        tag.put("fixed_time", new LongTag(6000L));
        tag.put("has_raids", new ByteTag((byte)1));
        tag.put("name", new StringTag("minecraft:the_end"));
        tag.put("logical_height", new IntTag(256));
        tag.put("shrunk", new ByteTag((byte)0));
        tag.put("ultrawarm", new ByteTag((byte)0));
        tag.put("has_ceiling", new ByteTag((byte)0));
        return tag;
    }
    
    static {
        DIMENSIONS_TAG = new CompoundTag();
        WORLD_NAMES = new String[] { "minecraft:overworld", "minecraft:the_nether", "minecraft:the_end" };
        final ListTag<CompoundTag> list = new ListTag<CompoundTag>(CompoundTag.class);
        list.add(createOverworldEntry());
        list.add(createOverworldCavesEntry());
        list.add(createNetherEntry());
        list.add(createEndEntry());
        DimensionRegistries1_16.DIMENSIONS_TAG.put("dimension", list);
    }
}
