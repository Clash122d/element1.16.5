// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.lava;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class LavaFlowAdm extends LavaFlow implements AdminAbility
{
    public LavaFlowAdm(final Player player, final AbilityType type) {
        super(player, type);
    }
    
    @Override
    public String getName() {
        return "LavaFlowAdm";
    }
}
