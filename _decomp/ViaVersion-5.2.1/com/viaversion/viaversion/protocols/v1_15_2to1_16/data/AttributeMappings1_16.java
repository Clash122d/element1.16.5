// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_15_2to1_16.data;

import com.google.common.collect.HashBiMap;
import com.google.common.collect.BiMap;

public final class AttributeMappings1_16
{
    private static final BiMap<String, String> ATTRIBUTE_MAPPINGS;
    
    public static BiMap<String, String> attributeIdentifierMappings() {
        return AttributeMappings1_16.ATTRIBUTE_MAPPINGS;
    }
    
    static {
        (ATTRIBUTE_MAPPINGS = (BiMap)HashBiMap.create()).put((Object)"generic.maxHealth", (Object)"minecraft:generic.max_health");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"zombie.spawnReinforcements", (Object)"minecraft:zombie.spawn_reinforcements");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"horse.jumpStrength", (Object)"minecraft:horse.jump_strength");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.followRange", (Object)"minecraft:generic.follow_range");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.knockbackResistance", (Object)"minecraft:generic.knockback_resistance");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.movementSpeed", (Object)"minecraft:generic.movement_speed");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.flyingSpeed", (Object)"minecraft:generic.flying_speed");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.attackDamage", (Object)"minecraft:generic.attack_damage");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.attackKnockback", (Object)"minecraft:generic.attack_knockback");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.attackSpeed", (Object)"minecraft:generic.attack_speed");
        AttributeMappings1_16.ATTRIBUTE_MAPPINGS.put((Object)"generic.armorToughness", (Object)"minecraft:generic.armor_toughness");
    }
}
