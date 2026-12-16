// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.SubAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public abstract class SoundAbility extends AirAbility implements SubAbility
{
    public SoundAbility(final Player player) {
        super(player);
    }
    
    public Class<? extends Ability> getParentAbility() {
        return (Class<? extends Ability>)AirAbility.class;
    }
    
    public Element getElement() {
        return ProjectAddons.instance.getSoundElement();
    }
}
