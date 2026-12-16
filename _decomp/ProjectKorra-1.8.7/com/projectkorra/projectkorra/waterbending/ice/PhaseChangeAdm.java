// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.ice;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class PhaseChangeAdm extends PhaseChange implements AdminAbility
{
    public PhaseChangeAdm(final Player player, final PhaseChangeType type) {
        super(player, type);
    }
    
    @Override
    public String getName() {
        return "PhaseChangeAdm";
    }
}
