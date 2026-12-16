// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.Iterator;
import org.bukkit.entity.FallingBlock;
import java.util.Arrays;
import org.bukkit.entity.Item;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class MagnetShield extends MetalAbility implements AddonAbility
{
    private static final Material[] METAL;
    
    public MagnetShield(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this) || !this.bPlayer.canMetalbend()) {
            return;
        }
        if (hasAbility(player, (Class)MagnetShield.class)) {
            ((MagnetShield)getAbility(player, (Class)MagnetShield.class)).remove();
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 4.0)) {
            if (e instanceof final Item i) {
                if (!Arrays.asList(MagnetShield.METAL).contains(i.getItemStack().getType())) {
                    continue;
                }
                final Vector direction = GeneralMethods.getDirection(this.player.getLocation(), i.getLocation()).multiply(0.1);
                i.setVelocity(direction);
            }
            else {
                if (!(e instanceof FallingBlock)) {
                    continue;
                }
                final FallingBlock fb = (FallingBlock)e;
                if (!Arrays.asList(MagnetShield.METAL).contains(fb.getMaterial())) {
                    continue;
                }
                final Vector direction = GeneralMethods.getDirection(this.player.getLocation(), fb.getLocation()).multiply(0.1);
                fb.setVelocity(direction);
                fb.setDropItem(false);
            }
        }
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MagnetShield";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.MagnetShield.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.MagnetShield.Enabled");
    }
    
    static {
        METAL = new Material[] { Material.IRON_INGOT, Material.IRON_HELMET, Material.IRON_CHESTPLATE, Material.IRON_LEGGINGS, Material.IRON_BOOTS, Material.IRON_BLOCK, Material.IRON_AXE, Material.IRON_PICKAXE, Material.IRON_SWORD, Material.IRON_HOE, Material.IRON_SHOVEL, Material.IRON_DOOR };
    }
}
