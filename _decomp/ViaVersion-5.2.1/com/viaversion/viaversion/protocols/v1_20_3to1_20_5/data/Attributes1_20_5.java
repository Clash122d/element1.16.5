// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.KeyMappings;

public final class Attributes1_20_5
{
    private static final KeyMappings ATTRIBUTES;
    
    public static String idToKey(final int id) {
        return Attributes1_20_5.ATTRIBUTES.idToKey(id);
    }
    
    public static int keyToId(String attribute) {
        if (Key.stripMinecraftNamespace(attribute).equals("horse.jump_strength")) {
            attribute = "generic.jump_strength";
        }
        return Attributes1_20_5.ATTRIBUTES.keyToId(attribute);
    }
    
    static {
        ATTRIBUTES = new KeyMappings(new String[] { "generic.armor", "generic.armor_toughness", "generic.attack_damage", "generic.attack_knockback", "generic.attack_speed", "player.block_break_speed", "player.block_interaction_range", "player.entity_interaction_range", "generic.fall_damage_multiplier", "generic.flying_speed", "generic.follow_range", "generic.gravity", "generic.jump_strength", "generic.knockback_resistance", "generic.luck", "generic.max_absorption", "generic.max_health", "generic.movement_speed", "generic.safe_fall_distance", "generic.scale", "zombie.spawn_reinforcements", "generic.step_height" });
    }
}
