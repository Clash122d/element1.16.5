// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.api;

import me.xnuminousx.spirits.elements.SpiritElement;
import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.ElementalAbility;

public abstract class LightAbility extends ElementalAbility
{
    public LightAbility(final Player player) {
        super(player);
    }
    
    public Element getElement() {
        return SpiritElement.LIGHT_SPIRIT;
    }
}
