// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class FireShotsAdm extends FireShots implements AdminAbility
{
    public FireShotsAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "FireShotsAdm";
    }
}
