// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import java.util.HashMap;
import java.util.Objects;
import com.viaversion.viaversion.util.Key;
import java.util.Map;

public class EntityNameMappings1_13
{
    private static final Map<String, String> entityNames;
    
    private static void reg(final String past, final String future) {
        EntityNameMappings1_13.entityNames.put(Key.namespaced(past), Key.namespaced(future));
    }
    
    public static String rewrite(final String entName) {
        String entityName = EntityNameMappings1_13.entityNames.get(entName);
        if (entityName != null) {
            return entityName;
        }
        entityName = EntityNameMappings1_13.entityNames.get(Key.namespaced(entName));
        return Objects.requireNonNullElse(entityName, entName);
    }
    
    static {
        entityNames = new HashMap<String, String>();
        reg("commandblock_minecart", "command_block_minecart");
        reg("ender_crystal", "end_crystal");
        reg("evocation_fangs", "evoker_fangs");
        reg("evocation_illager", "evoker");
        reg("eye_of_ender_signal", "eye_of_ender");
        reg("fireworks_rocket", "firework_rocket");
        reg("illusion_illager", "illusioner");
        reg("snowman", "snow_golem");
        reg("villager_golem", "iron_golem");
        reg("vindication_illager", "vindicator");
        reg("xp_bottle", "experience_bottle");
        reg("xp_orb", "experience_orb");
    }
}
