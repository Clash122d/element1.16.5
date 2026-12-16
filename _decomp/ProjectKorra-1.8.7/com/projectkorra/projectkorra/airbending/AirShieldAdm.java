// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class AirShieldAdm extends AirShield implements AdminAbility
{
    public AirShieldAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "AirShieldAdm";
    }
}
