// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.inventory.Inventory;
import com.jedk1.jedcore.util.ItemsUtils;
import java.util.ListIterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.block.Biome;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.Location;
import java.util.List;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Drain extends WaterAbility implements AddonAbility
{
    private final Random rand;
    private final List<Location> locations;
    private long regenDelay;
    private long duration;
    private long cooldown;
    private double absorbSpeed;
    private int radius;
    private int chance;
    private int absorbRate;
    private int holdRange;
    private boolean blastsEnabled;
    private int maxBlasts;
    private boolean keepSrc;
    private boolean useRain;
    private boolean usePlants;
    private double blastRange;
    private double blastDamage;
    private double blastSpeed;
    private boolean drainTemps;
    private long time;
    private int absorbed;
    private int charge;
    private boolean noFill;
    private int blasts;
    private boolean hasCharge;
    private static final Set<Material> FILLABLES;
    private static final Set<Biome> INVALID_BIOMES;
    private static final Set<Material> PLANTS;
    
    public Drain(final Player player) {
        super(player);
        this.locations = new ArrayList<Location>();
        this.absorbed = 0;
        this.charge = 7;
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)Drain.class)) {
            return;
        }
        this.setFields();
        this.usePlants = this.bPlayer.canPlantbend();
        this.time = System.currentTimeMillis() + this.duration;
        if (!this.canFill()) {
            if (!this.blastsEnabled) {
                return;
            }
            this.noFill = true;
        }
        this.start();
    }
    
    public static void fireBlast(final Player player) {
        final Drain drain = (Drain)getAbility(player, (Class)Drain.class);
        if (drain != null) {
            drain.fireBlast();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.regenDelay = config.getLong("Abilities.Water.Drain.RegenDelay");
        this.duration = config.getLong("Abilities.Water.Drain.Duration");
        this.cooldown = config.getLong("Abilities.Water.Drain.Cooldown");
        this.absorbSpeed = config.getDouble("Abilities.Water.Drain.AbsorbSpeed");
        this.radius = config.getInt("Abilities.Water.Drain.Radius");
        this.chance = config.getInt("Abilities.Water.Drain.AbsorbChance");
        this.absorbRate = config.getInt("Abilities.Water.Drain.AbsorbRate");
        this.holdRange = config.getInt("Abilities.Water.Drain.HoldRange");
        this.blastsEnabled = config.getBoolean("Abilities.Water.Drain.BlastsEnabled");
        this.maxBlasts = config.getInt("Abilities.Water.Drain.MaxBlasts");
        this.keepSrc = config.getBoolean("Abilities.Water.Drain.KeepSource");
        this.blastRange = config.getDouble("Abilities.Water.Drain.BlastRange");
        this.blastDamage = config.getDouble("Abilities.Water.Drain.BlastDamage");
        this.blastSpeed = config.getDouble("Abilities.Water.Drain.BlastSpeed");
        this.useRain = config.getBoolean("Abilities.Water.Drain.AllowRainSource");
        this.drainTemps = config.getBoolean("Abilities.Water.Drain.DrainTempBlocks");
    }
    
    public boolean isValidBiome(final Biome biome) {
        return !Drain.INVALID_BIOMES.contains(biome);
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.noFill) {
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (!this.canFill()) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (System.currentTimeMillis() > this.time) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (this.absorbed >= this.absorbRate) {
                this.fill();
                this.absorbed = 0;
            }
            this.checkForValidSource();
        }
        else {
            if (this.blasts >= this.maxBlasts) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (this.player.isSneaking()) {
                if (this.charge >= 2) {
                    this.checkForValidSource();
                }
                if (this.absorbed >= this.absorbRate) {
                    this.hasCharge = true;
                    this.absorbed = 0;
                    if (this.charge >= 3) {
                        this.charge -= 2;
                    }
                }
            }
            else if (!this.hasCharge || !this.keepSrc) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (this.hasCharge) {
                this.displayWaterSource();
            }
        }
        this.dragWater();
    }
    
    private void fireBlast() {
        if (this.charge <= 1) {
            this.hasCharge = false;
            this.charge = 7;
            ++this.blasts;
            new DrainBlast(this.player, this.blastRange, this.blastDamage, this.blastSpeed, this.holdRange);
        }
    }
    
    private void displayWaterSource() {
        final Location location = this.player.getEyeLocation().add(this.player.getLocation().getDirection().multiply(this.holdRange));
        if (!GeneralMethods.isSolid(location.getBlock()) || this.isTransparent(location.getBlock())) {
            final Block block = location.getBlock();
            RegenTempBlock.addTempRegenLiquid(block, Material.WATER, this.charge, 100L);
        }
    }
    
    private boolean canFill() {
        for (final ItemStack items : this.player.getInventory()) {
            if (items != null && Drain.FILLABLES.contains(items.getType())) {
                return true;
            }
        }
        return false;
    }
    
    private void fill() {
        final Inventory inventory = (Inventory)this.player.getInventory();
        for (final ItemStack item : inventory.getContents()) {
            if (item != null && Drain.FILLABLES.contains(item.getType())) {
                ItemsUtils.removeInventoryItems(this.player, item, 1);
                final ItemStack filled = this.getFilled(item);
                final HashMap<Integer, ItemStack> cantFit = inventory.addItem(new ItemStack[] { filled });
                for (final int id : cantFit.keySet()) {
                    this.player.getWorld().dropItem(this.player.getEyeLocation(), (ItemStack)cantFit.get(id));
                }
            }
        }
    }
    
    private ItemStack getFilled(final ItemStack is) {
        ItemStack filled = null;
        if (is.getType() == Material.GLASS_BOTTLE) {
            filled = new ItemStack(Material.POTION, 1);
        }
        else if (is.getType() == Material.BUCKET) {
            filled = new ItemStack(Material.WATER_BUCKET, 1);
        }
        return filled;
    }
    
    private void checkForValidSource() {
        final List<Location> locs = GeneralMethods.getCircle(this.player.getLocation(), this.radius, this.radius, false, true, 0);
        for (int i = 0; i < locs.size(); ++i) {
            final Block block = locs.get(this.rand.nextInt(locs.size() - 1)).getBlock();
            if (block != null && block.getY() > 2 && block.getY() < 255 && this.rand.nextInt(this.chance) == 0) {
                final Location temp = this.player.getLocation();
                final Biome biome = temp.getWorld().getBiome(temp.getBlockX(), temp.getBlockZ());
                if (this.useRain && this.player.getWorld().hasStorm() && this.isValidBiome(biome) && this.player.getLocation().getY() >= this.player.getWorld().getHighestBlockAt(this.player.getLocation()).getLocation().getY() && block.getLocation().getY() >= this.player.getWorld().getHighestBlockAt(this.player.getLocation()).getLocation().getY()) {
                    this.locations.add(block.getLocation().clone().add(0.5, 0.5, 0.5));
                    return;
                }
                if (this.usePlants && this.isSmallPlant(block) && !this.isObstructed(block.getLocation(), this.player.getLocation().add(0.0, 1.0, 0.0))) {
                    this.drainPlant(block);
                }
                else if (isWater(block) && block.getData() == 0 && (this.drainTemps || !TempBlockManager.isTempBlock(block))) {
                    this.drainWater(block);
                }
            }
        }
    }
    
    private boolean isObstructed(final Location location1, final Location location2) {
        final Vector loc1 = location1.toVector();
        final Vector loc2 = location2.toVector();
        final Vector direction = loc2.subtract(loc1);
        direction.normalize();
        for (double max = location1.distance(location2), i = 0.0; i <= max; ++i) {
            final Location loc3 = location1.clone().add(direction.clone().multiply(i));
            if (!this.isTransparent(loc3.getBlock())) {
                return true;
            }
        }
        return false;
    }
    
    private void drainPlant(Block block) {
        if (this.isSmallPlant(block)) {
            if (this.isSmallPlant(block.getRelative(BlockFace.DOWN))) {
                if (block.getType().equals((Object)Material.SUNFLOWER)) {
                    block = block.getRelative(BlockFace.DOWN);
                    this.locations.add(block.getLocation().clone().add(0.5, 0.5, 0.5));
                    RegenTempBlock.addTempRegen(block, Material.DEAD_BUSH, (byte)0, this.regenDelay);
                    return;
                }
                block = block.getRelative(BlockFace.DOWN);
            }
            this.locations.add(block.getLocation().clone().add(0.5, 0.5, 0.5));
            RegenTempBlock.addTempRegen(block, Material.DEAD_BUSH, (byte)0, this.regenDelay);
        }
    }
    
    private void drainWater(final Block block) {
        if (this.isTransparent(block.getRelative(BlockFace.UP)) && !isWater(block.getRelative(BlockFace.UP))) {
            this.locations.add(block.getLocation().clone().add(0.5, 0.5, 0.5));
            RegenTempBlock.addTempRegenLiquid(block, Material.WATER, 1, this.regenDelay);
        }
    }
    
    private void dragWater() {
        final List<Integer> toRemove = new ArrayList<Integer>();
        if (!this.locations.isEmpty()) {
            for (Location l : this.locations) {
                Location playerLoc = this.player.getLocation().add(0.0, 1.0, 0.0);
                if (this.noFill) {
                    playerLoc = this.player.getEyeLocation().add(this.player.getLocation().getDirection().multiply(this.holdRange)).subtract(0.0, 0.8, 0.0);
                }
                final Vector dir = GeneralMethods.getDirection(l, playerLoc);
                l = l.add(dir.multiply(this.absorbSpeed));
                ParticleEffect.WATER_SPLASH.display(new Vector(0, 0, 0), 0.0f, l, 256.0);
                GeneralMethods.displayColoredParticle(l, "0099FF");
                if (l.distance(playerLoc) < 1.0) {
                    toRemove.add(this.locations.indexOf(l));
                    ++this.absorbed;
                }
            }
        }
        if (!toRemove.isEmpty()) {
            for (final int i : toRemove) {
                if (i < this.locations.size()) {
                    this.locations.remove(i);
                }
            }
            toRemove.clear();
        }
    }
    
    private boolean isSmallPlant(final Block block) {
        final Material type = block.getType();
        return Drain.PLANTS.contains(type);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Drain";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.Drain.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.Drain.Enabled");
    }
    
    static {
        FILLABLES = new HashSet<Material>(Arrays.asList(Material.GLASS_BOTTLE, Material.BUCKET));
        INVALID_BIOMES = new HashSet<Biome>(Arrays.asList(Biome.DESERT, Biome.DESERT_HILLS, Biome.NETHER_WASTES, Biome.BADLANDS, Biome.BADLANDS_PLATEAU, Biome.SAVANNA, Biome.SAVANNA_PLATEAU));
        PLANTS = new HashSet<Material>(Arrays.asList(Material.SUNFLOWER, Material.TALL_GRASS, Material.GRASS, Material.POPPY, Material.DANDELION, Material.SWEET_BERRY_BUSH, Material.OAK_SAPLING, Material.SPRUCE_SAPLING, Material.BIRCH_SAPLING, Material.JUNGLE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING));
    }
}
