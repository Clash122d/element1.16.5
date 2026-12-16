// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AdminAbility;

public class WaterSpoutAdm extends WaterSpout implements AdminAbility
{
    public WaterSpoutAdm(final Player player) {
        super(player);
    }
    
    @Override
    public String getName() {
        return "WaterSpoutAdm";
    }
    
    static {
        PrioritizedEffectApplier.registerIgnoreEffect(PotionEffectType.SPEED, WaterSpoutAdm.class);
    }
}
