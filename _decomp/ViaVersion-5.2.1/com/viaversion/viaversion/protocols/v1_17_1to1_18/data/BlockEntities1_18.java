// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17_1to1_18.data;

import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;

public final class BlockEntities1_18
{
    private static final Object2IntMap<String> BLOCK_ENTITY_IDS;
    
    public static Object2IntMap<String> blockEntityIds() {
        return BlockEntities1_18.BLOCK_ENTITY_IDS;
    }
    
    private static String[] blockEntities() {
        return new String[] { "furnace", "chest", "trapped_chest", "ender_chest", "jukebox", "dispenser", "dropper", "sign", "mob_spawner", "piston", "brewing_stand", "enchanting_table", "end_portal", "beacon", "skull", "daylight_detector", "hopper", "comparator", "banner", "structure_block", "end_gateway", "command_block", "shulker_box", "bed", "conduit", "barrel", "smoker", "blast_furnace", "lectern", "bell", "jigsaw", "campfire", "beehive", "sculk_sensor" };
    }
    
    static {
        (BLOCK_ENTITY_IDS = new Object2IntOpenHashMap<String>()).defaultReturnValue(-1);
        final String[] blockEntities = blockEntities();
        for (int id = 0; id < blockEntities.length; ++id) {
            BlockEntities1_18.BLOCK_ENTITY_IDS.put(blockEntities[id], id);
        }
    }
}
