// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.chi;

import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.Location;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Camouflage extends ChiAbility implements PassiveAbility
{
    private final Set<Material> plants;
    
    public Camouflage(final Player player) {
        super(player);
        this.plants = Set.of(Material.TALL_GRASS, Material.LARGE_FERN, Material.PEONY, Material.ROSE_BUSH, Material.SUNFLOWER, Material.LILAC);
    }
    
    public void progress() {
        if (!this.player.isSneaking()) {
            return;
        }
        if (this.plants.contains(this.player.getLocation().getBlock().getType()) && this.plants.contains(this.player.getEyeLocation().getBlock().getType())) {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 60, 10, true, false));
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public String getName() {
        return "Camouflage";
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Passives.Chi.Camouflage.Enabled");
    }
    
    public String getDescription() {
        return "Sneak while in tall grass to camouflage yourself!";
    }
}
