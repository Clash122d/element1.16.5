// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11.data;

import com.google.common.collect.HashBiMap;
import com.viaversion.viaversion.util.Key;
import com.google.common.collect.BiMap;

public class BlockEntityMappings1_11
{
    private static final BiMap<String, String> OLD_TO_NEW_NAMES;
    
    private static void rewrite(final String oldName, final String newName) {
        BlockEntityMappings1_11.OLD_TO_NEW_NAMES.put((Object)oldName, (Object)Key.namespaced(newName));
    }
    
    public static BiMap<String, String> inverse() {
        return (BiMap<String, String>)BlockEntityMappings1_11.OLD_TO_NEW_NAMES.inverse();
    }
    
    public static String toNewIdentifier(final String oldId) {
        final String newName = (String)BlockEntityMappings1_11.OLD_TO_NEW_NAMES.get((Object)oldId);
        if (newName != null) {
            return newName;
        }
        return oldId;
    }
    
    static {
        OLD_TO_NEW_NAMES = (BiMap)HashBiMap.create();
        rewrite("Furnace", "furnace");
        rewrite("Chest", "chest");
        rewrite("EnderChest", "ender_chest");
        rewrite("RecordPlayer", "jukebox");
        rewrite("Trap", "dispenser");
        rewrite("Dropper", "dropper");
        rewrite("Sign", "sign");
        rewrite("MobSpawner", "mob_spawner");
        rewrite("Music", "noteblock");
        rewrite("Piston", "piston");
        rewrite("Cauldron", "brewing_stand");
        rewrite("EnchantTable", "enchanting_table");
        rewrite("Airportal", "end_portal");
        rewrite("Beacon", "beacon");
        rewrite("Skull", "skull");
        rewrite("DLDetector", "daylight_detector");
        rewrite("Hopper", "hopper");
        rewrite("Comparator", "comparator");
        rewrite("FlowerPot", "flower_pot");
        rewrite("Banner", "banner");
        rewrite("Structure", "structure_block");
        rewrite("EndGateway", "end_gateway");
        rewrite("Control", "command_block");
    }
}
