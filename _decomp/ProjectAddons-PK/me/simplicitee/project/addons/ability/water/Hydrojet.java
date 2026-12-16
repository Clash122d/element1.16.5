// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import org.bukkit.Location;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Hydrojet extends WaterAbility implements AddonAbility, PassiveAbility
{
    @Attribute("Speed")
    private final int amp;
    
    public Hydrojet(final Player player) {
        super(player);
        this.amp = ProjectAddons.instance.getConfig().getInt("Passives.Water.Hydrojet.Speed");
    }
    
    public void progress() {
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public String getName() {
        return "Hydrojet";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public boolean isInstantiable() {
        return true;
    }
    
    public boolean isProgressable() {
        return false;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Passives.Water.Hydrojet.Enabled");
    }
    
    public String getInstructions() {
        return "Go swimming";
    }
    
    public String getDescription() {
        return "Skilled waterbenders can boost their swimming speed by bending the water currents around them!";
    }
}
