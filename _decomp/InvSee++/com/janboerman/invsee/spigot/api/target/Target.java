// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.target;

import org.bukkit.entity.HumanEntity;
import java.util.UUID;

public interface Target
{
    default Target byUsername(final String username) {
        return new UsernameTarget(username);
    }
    
    default Target byUniqueId(final UUID uniqueId) {
        return new UniqueIdTarget(uniqueId);
    }
    
    default Target byPlayer(final HumanEntity player) {
        return new PlayerTarget(player);
    }
    
    default Target byGameProfile(final UUID uniqueId, final String userName) {
        return new GameProfileTarget(uniqueId, userName);
    }
}
