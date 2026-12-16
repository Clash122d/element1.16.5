// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;

public abstract class SpiritualAbility extends AirAbility implements SubAbility
{
    public SpiritualAbility(final Player player) {
        super(player);
    }
    
    @Override
    public Class<? extends Ability> getParentAbility() {
        return AirAbility.class;
    }
    
    @Override
    public Element getElement() {
        return Element.SPIRITUAL;
    }
}
