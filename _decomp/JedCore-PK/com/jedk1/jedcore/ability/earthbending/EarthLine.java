// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.util.Vector;
import org.bukkit.Effect;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.entity.Entity;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.LivingEntity;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialData;
import org.bukkit.block.Block;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthLine extends EarthAbility implements AddonAbility
{
    private Location location;
    private Location endLocation;
    private Block sourceblock;
    private MaterialData sourceType;
    private boolean progressing;
    private boolean hit;
    private int goOnAfterHit;
    private long cooldown;
    private double range;
    private double prepareRange;
    private int affectingRadius;
    private double damage;
    
    public EarthLine(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.location = null;
        this.endLocation = null;
        this.sourceblock = null;
        this.sourceType = null;
        this.progressing = false;
        this.goOnAfterHit = 1;
        this.setFields();
        if (this.prepare()) {
            this.bPlayer.addCooldown((Ability)this);
            this.start();
        }
    }
    
    private static Location getTargetLocation(final Player player) {
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        final double range = config.getInt("Abilities.Earth.EarthLine.Range");
        final Entity target = GeneralMethods.getTargetedEntity(player, range, player.getNearbyEntities(range, range, range));
        Location location;
        if (target == null) {
            location = VersionUtil.getTargetedLocation(player, range, new Material[0]);
        }
        else {
            location = ((LivingEntity)target).getEyeLocation();
        }
        return location;
    }
    
    public static boolean shootLine(final Player player) {
        if (hasAbility(player, (Class)EarthLine.class)) {
            final EarthLine el = (EarthLine)getAbility(player, (Class)EarthLine.class);
            if (!el.progressing) {
                el.shootLine(getTargetLocation(player));
                return true;
            }
        }
        return false;
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.EarthLine.Cooldown");
        this.range = config.getInt("Abilities.Earth.EarthLine.Range");
        this.prepareRange = config.getInt("Abilities.Earth.EarthLine.PrepareRange");
        this.affectingRadius = config.getInt("Abilities.Earth.EarthLine.AffectingRadius");
        this.damage = config.getDouble("Abilities.Earth.EarthLine.Damage");
    }
    
    public boolean prepare() {
        if (hasAbility(this.player, (Class)EarthLine.class)) {
            final EarthLine el = (EarthLine)getAbility(this.player, (Class)EarthLine.class);
            if (!el.progressing) {
                el.remove();
            }
        }
        final Block block = BlockSource.getEarthSourceBlock(this.player, 3.0, ClickType.SHIFT_DOWN);
        if (block != null) {
            this.sourceblock = block;
            this.focusBlock();
            return true;
        }
        return false;
    }
    
    private void focusBlock() {
        if (this.sourceblock.getType() == Material.SAND) {
            if (VersionUtil.isPassiveSand(this.sourceblock)) {
                VersionUtil.revertSand(this.sourceblock);
                this.sourceType = new MaterialData(this.sourceblock);
            }
            else {
                this.sourceType = new MaterialData(Material.SANDSTONE);
            }
            this.sourceblock.setType(Material.SANDSTONE);
        }
        else if (this.sourceblock.getType() == Material.STONE) {
            this.sourceType = new MaterialData(this.sourceblock);
            this.sourceblock.setType(Material.COBBLESTONE);
        }
        else {
            this.sourceType = new MaterialData(this.sourceblock);
            this.sourceblock.setType(Material.STONE);
        }
        this.location = this.sourceblock.getLocation();
    }
    
    private void breakSourceBlock() {
        this.sourceType.updateBlock(this.sourceblock);
        RegenTempBlock.addTempRegen(this.sourceblock, Material.AIR, (byte)0, 5000L);
    }
    
    public void remove() {
        this.sourceType.updateBlock(this.sourceblock);
        super.remove();
    }
    
    public void shootLine(final Location endLocation) {
        this.endLocation = endLocation;
        this.progressing = true;
        this.breakSourceBlock();
        this.sourceblock.getWorld().playEffect(this.sourceblock.getLocation(), Effect.GHAST_SHOOT, 0, 10);
    }
    
    public void progress() {
        if (!this.progressing) {
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.sourceblock == null || GeneralMethods.isRegionProtectedFromBuild(this.player, "EarthBlast", this.location)) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.sourceblock.getWorld()) {
            this.remove();
            return;
        }
        if (this.sourceblock.getLocation().distance(this.player.getLocation()) > this.prepareRange) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.endLocation = getTargetLocation(this.player);
        }
        final double x1 = this.endLocation.getX();
        final double z1 = this.endLocation.getZ();
        final double x2 = this.sourceblock.getX();
        final double z2 = this.sourceblock.getZ();
        final Vector looking = new Vector(x1 - x2, 0.0, z1 - z2);
        final Vector push = new Vector(x1 - x2, 0.35, z1 - z2);
        if (this.location.distance(this.sourceblock.getLocation()) >= this.range) {
            this.remove();
            return;
        }
        final Material cloneType = this.location.getBlock().getType();
        final Location locationYUP = this.location.clone().add(0.0, 0.1, 0.0);
        playEarthbendingSound(this.location);
        RegenTempBlock.addTempRegen(this.location.getBlock(), Material.AIR, (byte)0, 700L);
        new TempFallingBlock(locationYUP, cloneType, (byte)0, push, (Ability)this);
        this.location.add(looking.normalize());
        if (this.location.clone().add(0.0, 1.0, 0.0).getBlock().getType() != Material.AIR && !this.isTransparent(this.location.clone().add(0.0, 1.0, 0.0).getBlock())) {
            this.location.add(0.0, 1.0, 0.0);
            if (!isEarthbendable(this.player, this.location.getBlock()) || (this.location.clone().add(0.0, 1.0, 0.0).getBlock().getType() != Material.AIR && !this.isTransparent(this.location.clone().add(0.0, 1.0, 0.0).getBlock()))) {
                this.remove();
                return;
            }
        }
        else if ((this.location.clone().getBlock().getType() == Material.AIR || this.isTransparent(this.location.clone().add(0.0, 1.0, 0.0).getBlock())) && this.location.clone().add(0.0, -1.0, 0.0).getBlock().getType() != Material.AIR) {
            this.location.add(0.0, -1.0, 0.0);
            if (!isEarthbendable(this.player, this.location.clone().getBlock()) || this.location.clone().add(0.0, -1.0, 0.0).getBlock().getType() == Material.AIR) {
                this.remove();
                return;
            }
        }
        if (this.hit) {
            if (this.goOnAfterHit == 0) {
                this.remove();
                return;
            }
            --this.goOnAfterHit;
        }
        else {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, (double)this.affectingRadius)) {
                if (GeneralMethods.isRegionProtectedFromBuild(this.player, "EarthLine", this.location)) {
                    return;
                }
                if (!(entity instanceof LivingEntity)) {
                    continue;
                }
                if (entity.getEntityId() == this.player.getEntityId()) {
                    continue;
                }
                entity.setVelocity(push.normalize().multiply(2));
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                this.hit = true;
            }
        }
        if (!isEarthbendable(this.player, this.location.getBlock()) && !this.isTransparent(this.location.getBlock())) {
            this.remove();
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "EarthLine";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthLine.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthLine.Enabled");
    }
}
