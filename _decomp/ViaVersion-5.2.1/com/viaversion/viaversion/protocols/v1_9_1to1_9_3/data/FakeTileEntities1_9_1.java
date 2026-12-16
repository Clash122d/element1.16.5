// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_9_1to1_9_3.data;

import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;

public class FakeTileEntities1_9_1
{
    private static final Int2ObjectMap<CompoundTag> tileEntities;
    
    private static void register(final String name, final int... ids) {
        for (final int id : ids) {
            final CompoundTag comp = new CompoundTag();
            comp.put("id", new StringTag(name));
            FakeTileEntities1_9_1.tileEntities.put(id, comp);
        }
    }
    
    public static boolean isTileEntity(final int block) {
        return FakeTileEntities1_9_1.tileEntities.containsKey(block);
    }
    
    public static CompoundTag createTileEntity(final int x, final int y, final int z, final int block) {
        final CompoundTag originalTag = FakeTileEntities1_9_1.tileEntities.get(block);
        if (originalTag != null) {
            final CompoundTag tag = originalTag.copy();
            tag.put("x", new IntTag(x));
            tag.put("y", new IntTag(y));
            tag.put("z", new IntTag(z));
            return tag;
        }
        return null;
    }
    
    static {
        tileEntities = new Int2ObjectOpenHashMap<CompoundTag>();
        register("Furnace", 61, 62);
        register("Chest", 54, 146);
        register("EnderChest", 130);
        register("RecordPlayer", 84);
        register("Trap", 23);
        register("Dropper", 158);
        register("Sign", 63, 68);
        register("MobSpawner", 52);
        register("Music", 25);
        register("Piston", 33, 34, 29, 36);
        register("Cauldron", 117);
        register("EnchantTable", 116);
        register("Airportal", 119, 120);
        register("Beacon", 138);
        register("Skull", 144);
        register("DLDetector", 178, 151);
        register("Hopper", 154);
        register("Comparator", 149, 150);
        register("FlowerPot", 140);
        register("Banner", 176, 177);
        register("EndGateway", 209);
        register("Control", 137);
    }
}
