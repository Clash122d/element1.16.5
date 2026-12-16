// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.ability.ElementalAbility;

public abstract class EnergyAbility extends ElementalAbility
{
    protected long cooldown;
    protected ConfigurationSection config;
    
    public EnergyAbility(final Player player) {
        super(player);
        this.config = Energy.plugin.getConfig().getConfigurationSection("Energy." + this.getName());
    }
    
    public Element getElement() {
        return EnergyElement.ENERGY;
    }
}
