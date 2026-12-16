// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import java.util.Random;
import java.util.Map;
import java.util.logging.Logger;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.Set;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.minecraft.server.v1_16_R3.IBlockFragilePlantElement;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.EffectUtils;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Sound;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.CanBendQuery;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AdminAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class ExplosiveGrowthAdm extends PlantAbility implements AddonAbility, AdminAbility
{
    private Location originLocation;
    private final long cooldown;
    private final int duration;
    private final int prepare;
    private final double radius;
    private final long startTime;
    private EffectType effectType;
    
    public ExplosiveGrowthAdm(final Player player) {
        super(player);
        this.originLocation = null;
        this.startTime = System.currentTimeMillis();
        this.effectType = null;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.ExplosiveGrowthAdm.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Water.ExplosiveGrowthAdm.Duration");
        this.prepare = ProjectAddons.instance.getConfig().getInt("Abilities.Water.ExplosiveGrowthAdm.Prepare");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.ExplosiveGrowthAdm.Radius");
        if (!this.bPlayer.canBend((CoreAbility)this, CanBendQuery.builder().ignoreBinds(true).ignoreBloodBent(true).ignoreChiBlocked(true).ignoreParalyze(true).ignoreMetalClips(true).build())) {
            return;
        }
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBend((CoreAbility)this, CanBendQuery.builder().ignoreBinds(true).ignoreCooldowns(true).ignoreBloodBent(true).ignoreChiBlocked(true).ignoreParalyze(true).ignoreMetalClips(true).build())) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.startTime > this.duration) {
            this.remove();
            return;
        }
        if (this.effectType == null) {
            final boolean prepareComplete = this.isPrepareComplete();
            if (prepareComplete) {
                this.player.getWorld().spawnParticle(Particle.VILLAGER_HAPPY, this.player.getLocation(), 5, 1.0, 1.0, 1.0, 1.0);
            }
            if (!this.player.isSneaking()) {
                if (prepareComplete) {
                    this.originLocation = this.player.getLocation();
                    this.effectType = new InstantGrowthEffectType(this);
                    this.originLocation.getWorld().playSound(this.originLocation, Sound.ENTITY_ILLUSIONER_PREPARE_MIRROR, 1.0f, 0.5f);
                    return;
                }
                this.remove();
            }
            return;
        }
        if (!this.effectType.progress()) {
            this.remove();
        }
    }
    
    public void onClick() {
        if (this.effectType != null) {
            return;
        }
        if (this.isPrepareComplete()) {
            this.originLocation = this.player.getLocation();
            this.effectType = new GrassGrowthEffectType(this);
            this.originLocation.getWorld().playSound(this.originLocation, Sound.ENTITY_ILLUSIONER_MIRROR_MOVE, 1.0f, 0.5f);
        }
    }
    
    private boolean isPrepareComplete() {
        return System.currentTimeMillis() - this.startTime > this.prepare;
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
        return "ExplosiveGrowthAdm";
    }
    
    public Location getLocation() {
        return this.originLocation;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    @Generated
    public Location getOriginLocation() {
        return this.originLocation;
    }
    
    @Generated
    public int getDuration() {
        return this.duration;
    }
    
    @Generated
    public int getPrepare() {
        return this.prepare;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public EffectType getEffectType() {
        return this.effectType;
    }
    
    @Generated
    public void setOriginLocation(final Location originLocation) {
        this.originLocation = originLocation;
    }
    
    @Generated
    public void setEffectType(final EffectType effectType) {
        this.effectType = effectType;
    }
    
    private abstract static class EffectType
    {
        protected final ExplosiveGrowthAdm ability;
        private double radius;
        
        public boolean progress() {
            if (this.radius >= this.ability.getRadius()) {
                return false;
            }
            EffectUtils.spawnCircle(this.ability.getOriginLocation(), this.radius, Particle.VILLAGER_HAPPY);
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.ability.getOriginLocation(), this.radius)) {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this.ability, block.getLocation())) {
                    continue;
                }
                this.onBlock(block);
            }
            this.radius += 0.4;
            return true;
        }
        
        public abstract void onBlock(final Block block);
        
        protected void applyGrowth(final Location location) {
            final CraftWorld craftWorld = (CraftWorld)location.getWorld();
            final WorldServer worldServer = craftWorld.getHandle();
            final BlockPosition blockposition = new BlockPosition(location.getX(), location.getY(), location.getZ());
            final IBlockData iblockdata = worldServer.getType(blockposition);
            final net.minecraft.server.v1_16_R3.Block block = iblockdata.getBlock();
            if (block instanceof final IBlockFragilePlantElement iblockfragileplantelement) {
                if (iblockfragileplantelement.a((IBlockAccess)worldServer, blockposition, iblockdata, false) && iblockfragileplantelement.a((World)worldServer, worldServer.random, blockposition, iblockdata)) {
                    iblockfragileplantelement.a(worldServer, worldServer.random, blockposition, iblockdata);
                }
            }
        }
        
        @Generated
        public EffectType(final ExplosiveGrowthAdm ability) {
            this.radius = 0.0;
            this.ability = ability;
        }
    }
    
    private static class InstantGrowthEffectType extends EffectType
    {
        private static final Set<Material> PLANTS;
        
        public InstantGrowthEffectType(final ExplosiveGrowthAdm ability) {
            super(ability);
        }
        
        @Override
        public void onBlock(final Block block) {
            if (InstantGrowthEffectType.PLANTS.contains(block.getType())) {
                for (int i = 0; i < 10; ++i) {
                    this.applyGrowth(block.getLocation());
                }
            }
        }
        
        static {
            PLANTS = new HashSet<Material>(Arrays.asList(Material.WHEAT, Material.PUMPKIN_STEM, Material.MELON_STEM, Material.CARROTS, Material.POTATOES, Material.BEETROOTS, Material.BROWN_MUSHROOM, Material.RED_MUSHROOM, Material.OAK_SAPLING, Material.BIRCH_SAPLING, Material.SPRUCE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING, Material.JUNGLE_SAPLING, Material.SWEET_BERRY_BUSH));
        }
    }
    
    private static class GrassGrowthEffectType extends EffectType
    {
        @Generated
        private static final Logger log;
        private static final Map<Material, Material> REPLACE_BLOCKS;
        private static final Random random;
        
        public GrassGrowthEffectType(final ExplosiveGrowthAdm ability) {
            super(ability);
        }
        
        @Override
        public void onBlock(final Block block) {
            final Material type = block.getType();
            GrassGrowthEffectType.log.info("Type of block " + String.valueOf(type));
            if (type == Material.GRASS_BLOCK) {
                if (GrassGrowthEffectType.random.nextInt(100) < 5) {
                    GrassGrowthEffectType.log.info("Applying grass growth");
                    this.applyGrowth(block.getLocation());
                }
                return;
            }
            final Material newMaterial = GrassGrowthEffectType.REPLACE_BLOCKS.get(type);
            if (newMaterial != null) {
                block.setType(newMaterial);
                this.applyGrowth(block.getLocation());
            }
        }
        
        static {
            log = Logger.getLogger(GrassGrowthEffectType.class.getName());
            REPLACE_BLOCKS = Map.of(Material.DIRT, Material.GRASS_BLOCK);
            random = new Random();
        }
    }
}
