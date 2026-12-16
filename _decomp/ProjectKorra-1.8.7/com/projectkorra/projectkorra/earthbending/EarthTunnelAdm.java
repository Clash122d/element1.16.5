// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class EarthTunnelAdm extends EarthTunnel implements AdminAbility
{
    public EarthTunnelAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "EarthTunnelAdm";
    }
}
