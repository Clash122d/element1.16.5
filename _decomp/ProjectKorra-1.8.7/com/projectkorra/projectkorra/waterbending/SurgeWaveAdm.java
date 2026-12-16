// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class SurgeWaveAdm extends SurgeWave implements AdminAbility
{
    public SurgeWaveAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "SurgeAdm";
    }
}
