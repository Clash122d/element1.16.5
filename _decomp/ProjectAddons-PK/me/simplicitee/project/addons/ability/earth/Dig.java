// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Dig extends EarthAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Duration")
    private long duration;
    @Attribute("RevertTime")
    private long revertTime;
    @Attribute("Speed")
    private double speed;
    
    public Dig(final Player player) {
        super(player);
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Dig.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Dig.Duration");
        this.revertTime = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Dig.RevertTime");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Dig.Speed");
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead() || !this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        final Block b = this.player.getTargetBlock(getTransparentMaterialSet(), 6);
        if (!this.isEarthbendable(b)) {
            this.player.setVelocity(this.player.getEyeLocation().getDirection().normalize().multiply(0.9));
            this.remove();
            return;
        }
        for (final Block block : GeneralMethods.getBlocksAroundPoint(this.player.getEyeLocation(), 3.0)) {
            if (this.isEarthbendable(block)) {
                ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(block.getType(), (byte)0), 0.25f, 0.25f, 0.25f, 1.0f, 5, block.getLocation().add(0.5, 0.5, 0.5), (List)new ArrayList(Bukkit.getOnlinePlayers()));
                TempBlockManager.createTempBlock(block, Material.AIR).setRevertTime(this.revertTime);
            }
        }
        ParticleEffect.CRIT.display(this.player.getEyeLocation(), 0.6f, 0.6f, 0.6f, 1.0f, 7);
        this.player.setGliding(true);
        this.player.setVelocity(this.player.getEyeLocation().getDirection().normalize().multiply(this.speed));
        if (this.player.hasPotionEffect(PotionEffectType.NIGHT_VISION)) {
            final PotionEffect potionEffect = this.player.getPotionEffect(PotionEffectType.NIGHT_VISION);
            this.player.removePotionEffect(PotionEffectType.NIGHT_VISION);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, potionEffect.getDuration() + 1, potionEffect.getAmplifier()));
        }
        else {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 10, 1));
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        this.player.setGliding(false);
        super.remove();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Dig";
    }
    
    public Location getLocation() {
        return this.player.getEyeLocation();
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Dig.Enabled");
    }
    
    public String getDescription() {
        return "Swim through the earth, digging a path with your earthbending. Inspired by toph's learning from the badgermoles! You must also be looking at an earthbendable block for the ability to work!";
    }
    
    public String getInstructions() {
        return "Sneak while on an earthbendable block";
    }
}
