// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class OctopusFormAdm extends OctopusForm implements AdminAbility
{
    public OctopusFormAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "OctopusFormAdm";
    }
}
