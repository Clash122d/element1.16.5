// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import org.bukkit.Location;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.Element;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class LandLaunch extends EarthAbility implements AddonAbility, PassiveAbility
{
    @Attribute("Power")
    private final int amp;
    
    public LandLaunch(final Player player) {
        super(player);
        this.amp = ProjectAddons.instance.getConfig().getInt("Passives.Earth.LandLaunch.Power");
    }
    
    public long getProgressDelay() {
        return 100L;
    }
    
    public void progress() {
        if (this.bPlayer.isElementToggled(Element.EARTH) && this.player.isOnGround() && this.isEarthbendable(this.player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            if (this.bPlayer.hasElement(Element.AIR) || !this.bPlayer.canBendPassive((CoreAbility)this)) {
                return;
            }
            PrioritizedEffectApplier.apply(this.player, PotionEffectType.JUMP, 5, this.amp, 100);
        }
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
        return "LandLaunch";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public boolean isInstantiable() {
        return true;
    }
    
    public boolean isProgressable() {
        return true;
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
        return ProjectAddons.instance.getConfig().getBoolean("Passives.Earth.LandLaunch.Enabled");
    }
    
    public String getInstructions() {
        return "Jump while on earth";
    }
    
    public String getDescription() {
        return "Skilled earthbenders can boost their jumps by bending the earth right below their feet!";
    }
}
