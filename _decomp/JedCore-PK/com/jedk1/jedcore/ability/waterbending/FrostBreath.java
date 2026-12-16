// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Iterator;
import org.bukkit.util.Vector;
import java.awt.Color;
import java.util.Random;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Biome;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class FrostBreath extends IceAbility implements AddonAbility
{
    private long time;
    private long cooldown;
    private long duration;
    private int particles;
    private int freezeDuration;
    private int snowDuration;
    private int range;
    private boolean snowEnabled;
    private boolean damageEnabled;
    private double playerDamage;
    private double mobDamage;
    private boolean slowEnabled;
    private long slowDuration;
    private boolean restrictBiomes;
    private int radius;
    private int redParticlesChance;
    private static final Set<Material> INVALID_BLOCKS;
    private static final Set<Biome> INVALID_BIOMES;
    
    public FrostBreath(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canIcebend()) {
            return;
        }
        this.setFields();
        final Location temp = player.getLocation();
        final Biome biome = temp.getWorld().getBiome(temp.getBlockX(), temp.getBlockZ());
        if (this.restrictBiomes && !this.isValidBiome(biome)) {
            return;
        }
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public void setFields() {
        final String name = this.getName();
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Water." + name + ".Cooldown");
        this.duration = config.getLong("Abilities.Water." + name + ".Duration");
        this.particles = config.getInt("Abilities.Water." + name + ".Particles");
        this.freezeDuration = config.getInt("Abilities.Water." + name + ".FrostDuration");
        this.snowDuration = config.getInt("Abilities.Water." + name + ".SnowDuration");
        this.range = config.getInt("Abilities.Water." + name + ".Range");
        this.snowEnabled = config.getBoolean("Abilities.Water." + name + ".Snow");
        this.damageEnabled = config.getBoolean("Abilities.Water." + name + ".Damage.Enabled");
        this.playerDamage = config.getDouble("Abilities.Water." + name + ".Damage.Player");
        this.mobDamage = config.getDouble("Abilities.Water." + name + ".Damage.Mob");
        this.slowEnabled = config.getBoolean("Abilities.Water." + name + ".Slow.Enabled");
        this.slowDuration = config.getLong("Abilities.Water." + name + ".Slow.Duration");
        this.restrictBiomes = config.getBoolean("Abilities.Water." + name + ".RestrictBiomes");
        this.radius = config.getInt("Abilities.Water." + name + ".Radius");
        this.redParticlesChance = config.getInt("Abilities.Water." + name + ".RedParticlesChance");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking() || this.player.isDead()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.duration) {
            this.createBeam();
            return;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.remove();
    }
    
    private boolean isLocationSafe(final Location loc) {
        final Block block = loc.getBlock();
        return this.isTransparent(block) && !GeneralMethods.isRegionProtectedFromBuild((Ability)this, loc);
    }
    
    public boolean isValidBiome(final Biome biome) {
        return !FrostBreath.INVALID_BIOMES.contains(biome);
    }
    
    private void createBeam() {
        Location loc = this.player.getEyeLocation();
        final Vector dir = this.player.getLocation().getDirection();
        final double step = 1.0;
        double size = 0.0;
        double offset = 0.0;
        double damageregion = 1.5;
        for (double i = 0.0; i < this.range; ++i) {
            loc = loc.add(dir.clone().multiply(1.0));
            size += 0.005;
            offset += 0.3;
            damageregion += 0.01;
            if (!this.isLocationSafe(loc)) {
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, damageregion)) {
                if (entity instanceof final LivingEntity livingEntity) {
                    if (entity == this.player) {
                        continue;
                    }
                    for (final Location l2 : this.createCage(entity.getLocation())) {
                        final Block block = l2.getBlock();
                        if (!block.getType().isSolid() || block.getType() == Material.AIR) {
                            if (TempBlockManager.isTempBlock(block)) {
                                continue;
                            }
                            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, l2)) {
                                continue;
                            }
                            final TempBlock tempBlock = TempBlockManager.getTempBlock(block);
                            if (tempBlock != null) {
                                tempBlock.revertBlock();
                            }
                            RegenTempBlock.addTempRegen(block, Material.ICE, (byte)0, this.freezeDuration);
                            if (tempBlock == null) {
                                continue;
                            }
                            Torrent.getFrozenBlocks().put(tempBlock, this.player);
                        }
                    }
                    if (this.slowEnabled) {
                        livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, (int)this.slowDuration / 50, 5));
                    }
                    if (!this.damageEnabled) {
                        continue;
                    }
                    if (livingEntity instanceof Player) {
                        DamageHandler.damageEntity(entity, this.playerDamage, (Ability)this);
                    }
                    else {
                        DamageHandler.damageEntity(entity, this.mobDamage, (Ability)this);
                    }
                }
            }
            if (this.snowEnabled) {
                this.freezeGround(loc);
            }
            ParticleEffect.SNOW_SHOVEL.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
            ParticleEffect.SPELL_MOB.display(220.0f, 220.0f, 220.0f, 0.003f, 0, this.getOffsetLocation(loc, offset), 257.0);
            ParticleEffect.SPELL_MOB.display(150.0f, 150.0f, 255.0f, 0.0035f, 0, this.getOffsetLocation(loc, offset), 257.0);
            if (new Random().nextInt(100) < this.redParticlesChance) {
                for (int k = 0; k < this.particles; ++k) {
                    GeneralMethods.displayColoredParticle(loc.clone(), Color.RED, 0.3f, 0.3f, 0.3f);
                }
            }
        }
    }
    
    private Location getOffsetLocation(final Location loc, final double offset) {
        return loc.clone().add((double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset));
    }
    
    private void freezeGround(final Location loc) {
        for (final Location l : GeneralMethods.getCircle(loc, this.radius, 2, false, true, 0)) {
            final Block block = l.getBlock();
            if (isWater(l.getBlock())) {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, l)) {
                    continue;
                }
                final TempBlock temp = TempBlockManager.createTempBlock(block, Material.ICE, false, this.freezeDuration, true);
                Torrent.getFrozenBlocks().put(temp, this.player);
            }
            else {
                if (!this.isTransparent(l.getBlock()) || !l.clone().add(0.0, -1.0, 0.0).getBlock().getType().isSolid()) {
                    continue;
                }
                if (FrostBreath.INVALID_BLOCKS.contains(l.clone().add(0.0, -1.0, 0.0).getBlock().getType())) {
                    continue;
                }
                if (TempBlockManager.isTempBlock(block)) {
                    continue;
                }
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, l)) {
                    continue;
                }
                RegenTempBlock.addTempRegen(block, Material.SNOW, (byte)0, this.snowDuration, null, false);
            }
        }
    }
    
    private List<Location> createCage(final Location centerBlock) {
        final List<Location> selectedBlocks = new ArrayList<Location>();
        final int bX = centerBlock.getBlockX();
        final int bY = centerBlock.getBlockY();
        final int bZ = centerBlock.getBlockZ();
        for (int x = bX - 1; x <= bX + 1; ++x) {
            for (int y = bY - 1; y <= bY + 1; ++y) {
                final Location l = new Location(centerBlock.getWorld(), (double)x, (double)y, (double)bZ);
                selectedBlocks.add(l);
            }
        }
        for (int y2 = bY - 1; y2 <= bY + 2; ++y2) {
            final Location i = new Location(centerBlock.getWorld(), (double)bX, (double)y2, (double)bZ);
            selectedBlocks.add(i);
        }
        for (int z = bZ - 1; z <= bZ + 1; ++z) {
            for (int y = bY - 1; y <= bY + 1; ++y) {
                final Location l = new Location(centerBlock.getWorld(), (double)bX, (double)y, (double)z);
                selectedBlocks.add(l);
            }
        }
        for (int x = bX - 1; x <= bX + 1; ++x) {
            for (int z2 = bZ - 1; z2 <= bZ + 1; ++z2) {
                final Location l = new Location(centerBlock.getWorld(), (double)x, (double)bY, (double)z2);
                selectedBlocks.add(l);
            }
        }
        return selectedBlocks;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "FrostBreath";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Water." + this.getName() + ".Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water." + this.getName() + ".Enabled");
    }
    
    static {
        INVALID_BLOCKS = new HashSet<Material>(Arrays.asList(Material.ICE, Material.LAVA, Material.AIR));
        INVALID_BIOMES = new HashSet<Biome>(Arrays.asList(Biome.DESERT, Biome.DESERT_HILLS, Biome.NETHER_WASTES, Biome.BADLANDS, Biome.BADLANDS_PLATEAU, Biome.SAVANNA, Biome.SAVANNA_PLATEAU));
    }
}
