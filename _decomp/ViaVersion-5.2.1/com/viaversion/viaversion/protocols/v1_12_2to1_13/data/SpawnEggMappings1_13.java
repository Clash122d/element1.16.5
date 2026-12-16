// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import com.google.common.collect.HashBiMap;
import java.util.Optional;
import com.viaversion.viaversion.util.Key;
import com.google.common.collect.BiMap;

public class SpawnEggMappings1_13
{
    private static final BiMap<String, Integer> spawnEggs;
    
    private static void registerSpawnEgg(final String name) {
        SpawnEggMappings1_13.spawnEggs.put((Object)Key.namespaced(name), (Object)SpawnEggMappings1_13.spawnEggs.size());
    }
    
    public static int getSpawnEggId(final String entityIdentifier) {
        if (!SpawnEggMappings1_13.spawnEggs.containsKey((Object)entityIdentifier)) {
            return -1;
        }
        return 0x17F0000 | ((int)SpawnEggMappings1_13.spawnEggs.get((Object)entityIdentifier) & 0xFFFF);
    }
    
    public static Optional<String> getEntityId(final int spawnEggId) {
        if (spawnEggId >> 16 != 383) {
            return Optional.empty();
        }
        return Optional.ofNullable(SpawnEggMappings1_13.spawnEggs.inverse().get((Object)(spawnEggId & 0xFFFF)));
    }
    
    static {
        spawnEggs = (BiMap)HashBiMap.create();
        registerSpawnEgg("bat");
        registerSpawnEgg("blaze");
        registerSpawnEgg("cave_spider");
        registerSpawnEgg("chicken");
        registerSpawnEgg("cow");
        registerSpawnEgg("creeper");
        registerSpawnEgg("donkey");
        registerSpawnEgg("elder_guardian");
        registerSpawnEgg("enderman");
        registerSpawnEgg("endermite");
        registerSpawnEgg("evocation_illager");
        registerSpawnEgg("ghast");
        registerSpawnEgg("guardian");
        registerSpawnEgg("horse");
        registerSpawnEgg("husk");
        registerSpawnEgg("llama");
        registerSpawnEgg("magma_cube");
        registerSpawnEgg("mooshroom");
        registerSpawnEgg("mule");
        registerSpawnEgg("ocelot");
        registerSpawnEgg("parrot");
        registerSpawnEgg("pig");
        registerSpawnEgg("polar_bear");
        registerSpawnEgg("rabbit");
        registerSpawnEgg("sheep");
        registerSpawnEgg("shulker");
        registerSpawnEgg("silverfish");
        registerSpawnEgg("skeleton");
        registerSpawnEgg("skeleton_horse");
        registerSpawnEgg("slime");
        registerSpawnEgg("spider");
        registerSpawnEgg("squid");
        registerSpawnEgg("stray");
        registerSpawnEgg("vex");
        registerSpawnEgg("villager");
        registerSpawnEgg("vindication_illager");
        registerSpawnEgg("witch");
        registerSpawnEgg("wither_skeleton");
        registerSpawnEgg("wolf");
        registerSpawnEgg("zombie");
        registerSpawnEgg("zombie_horse");
        registerSpawnEgg("zombie_pigman");
        registerSpawnEgg("zombie_villager");
    }
}
