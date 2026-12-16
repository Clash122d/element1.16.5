// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class TornadoAdm extends Tornado implements AdminAbility
{
    public TornadoAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "TornadoAdm";
    }
}
