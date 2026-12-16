// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class CombustionAdm extends Combustion implements AdminAbility
{
    public CombustionAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "CombustionAdm";
    }
}
