// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.lava;

import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.GeneralMethods;
import java.awt.Color;
import java.util.Random;
import java.util.Iterator;
import java.util.List;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaFlow extends LavaAbility
{
    private static final Map<Block, TempBlock> TEMP_LAVA_BLOCKS;
    private static final Map<Block, TempBlock> TEMP_LAND_BLOCKS;
    private static final Map<Block, TempBlock> TEMP_AIR_BLOCKS;
    private boolean removing;
    private boolean makeLava;
    private boolean clickIsFinished;
    private boolean shiftIsFinished;
    private boolean allowNaturalFlow;
    private int redParticlesChance;
    private int shiftCounter;
    private int upwardFlow;
    private int downwardFlow;
    private long time;
    private long clickLavaDelay;
    private long clickLandDelay;
    private long clickLavaCooldown;
    private long clickLandCooldown;
    private long shiftCooldown;
    private long clickLavaCleanupDelay;
    private long clickLandCleanupDelay;
    private double particleDensity;
    private double particleOffset;
    private double currentRadius;
    private double shiftPlatformRadius;
    private double shiftMaxRadius;
    private double shiftFlowSpeed;
    private double shiftRemoveSpeed;
    private double shiftRemoveDelay;
    private double clickRange;
    private double clickLavaRadius;
    private double clickLandRadius;
    private double lavaCreateSpeed;
    private double landCreateSpeed;
    private AbilityType type;
    private Location origin;
    private ArrayList<TempBlock> affectedBlocks;
    private ArrayList<BukkitRunnable> tasks;
    private Material revertMaterial;
    private World world;
    
    public LavaFlow(final Player player, final AbilityType type) {
        super(player);
        if (!this.bPlayer.canLavabend()) {
            return;
        }
        this.world = player.getWorld();
        this.time = System.currentTimeMillis();
        this.type = type;
        this.shiftCounter = 0;
        this.currentRadius = 0.0;
        this.particleOffset = 3.0;
        this.removing = false;
        this.makeLava = true;
        this.clickIsFinished = false;
        this.affectedBlocks = new ArrayList<TempBlock>();
        this.tasks = new ArrayList<BukkitRunnable>();
        final String name = this.getName();
        this.revertMaterial = Material.getMaterial(CoreAbility.getConfig().getString("Abilities.Earth." + name + ".RevertMaterial"));
        this.shiftCooldown = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ShiftCooldown");
        this.shiftPlatformRadius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ShiftPlatformRadius");
        this.shiftMaxRadius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ShiftRadius");
        this.shiftFlowSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ShiftFlowSpeed");
        this.shiftRemoveSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ShiftRemoveSpeed");
        this.shiftRemoveDelay = (double)CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ShiftCleanupDelay");
        this.particleDensity = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ParticleDensity");
        this.clickRange = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ClickRange");
        this.clickLavaRadius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ClickRadius");
        this.clickLandRadius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ClickRadius");
        this.clickLavaDelay = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLavaStartDelay");
        this.clickLandDelay = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLandStartDelay");
        this.clickLavaCooldown = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLavaCooldown");
        this.clickLandCooldown = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLandCooldown");
        this.clickLavaCleanupDelay = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLavaCleanupDelay");
        this.clickLandCleanupDelay = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".ClickLandCleanupDelay");
        this.lavaCreateSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ClickLavaCreateSpeed");
        this.landCreateSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".ClickLandCreateSpeed");
        this.upwardFlow = CoreAbility.getConfig().getInt("Abilities.Earth." + name + ".UpwardFlow");
        this.downwardFlow = CoreAbility.getConfig().getInt("Abilities.Earth." + name + ".DownwardFlow");
        this.allowNaturalFlow = CoreAbility.getConfig().getBoolean("Abilities.Earth." + name + ".AllowNaturalFlow");
        this.redParticlesChance = CoreAbility.getConfig().getInt("Abilities.Earth." + name + ".RedParticlesChance");
        if (this.bPlayer.isAvatarState()) {
            this.shiftCooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth." + name + ".ShiftCooldown");
            this.clickLavaCooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth." + name + ".ClickLavaCooldown");
            this.clickLandCooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth." + name + ".ClickLandCooldown");
            this.shiftPlatformRadius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth." + name + ".ShiftPlatformRadius");
            this.clickLavaRadius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth." + name + ".ClickRadius");
            this.shiftMaxRadius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth." + name + ".ShiftRadius");
        }
        if (type == AbilityType.SHIFT) {
            final List<LavaFlow> shiftFlows = getLavaFlow(player, AbilityType.SHIFT);
            if (!shiftFlows.isEmpty() && !player.isSneaking()) {
                for (final LavaFlow lavaFlow2 : shiftFlows) {
                    final LavaFlow lavaFlow = lavaFlow2;
                    ++lavaFlow2.shiftCounter;
                }
            }
            if (this.bPlayer.isOnCooldown(this)) {
                this.removeSlowly();
                return;
            }
            this.start();
        }
        else if (type == AbilityType.CLICK) {
            final Block sourceBlock = BlockSource.getEarthOrLavaSourceBlock(player, this.clickRange, ClickType.LEFT_CLICK);
            if (sourceBlock == null) {
                this.removeSlowly();
                return;
            }
            final long cooldown = this.makeLava ? this.clickLavaCooldown : this.clickLandCooldown;
            this.origin = sourceBlock.getLocation();
            this.makeLava = !ElementalAbility.isLava(sourceBlock);
            if (this.bPlayer.isOnCooldown(this)) {
                this.removeSlowly();
                return;
            }
            this.bPlayer.addCooldown(this, cooldown);
            this.start();
        }
    }
    
    public static boolean isLavaFlowBlock(final Block block) {
        return isLavaFlowBlock(LavaFlow.TEMP_AIR_BLOCKS, block) || isLavaFlowBlock(LavaFlow.TEMP_LAND_BLOCKS, block) || isLavaFlowBlock(LavaFlow.TEMP_LAVA_BLOCKS, block);
    }
    
    private static boolean isLavaFlowBlock(final Map<Block, TempBlock> map, final Block block) {
        return map.containsKey(block);
    }
    
    public static boolean removeBlock(final Block block) {
        return removeBlock(LavaFlow.TEMP_AIR_BLOCKS, block) || removeBlock(LavaFlow.TEMP_LAND_BLOCKS, block) || removeBlock(LavaFlow.TEMP_LAVA_BLOCKS, block);
    }
    
    private static boolean removeBlock(final Map<Block, TempBlock> map, final Block block) {
        if (map.containsKey(block)) {
            final TempBlock tb = map.get(block);
            map.remove(block);
            for (final LavaFlow lavaflow : CoreAbility.getAbilitiesSuper(LavaFlow.class, LavaFlowAdm.class)) {
                lavaflow.getAffectedBlocks().remove(tb);
            }
            tb.revertBlock();
            return true;
        }
        return false;
    }
    
    public static List<Block> getAdjacentBlocks(final Location loc) {
        final List<Block> list = new ArrayList<Block>();
        final Block block = loc.getBlock();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -2; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        list.add(block.getLocation().add((double)x, (double)y, (double)z).getBlock());
                    }
                }
            }
        }
        return list;
    }
    
    public static double distanceSquaredXZ(final Location l1, final Location l2) {
        final Location temp1 = l1.clone();
        final Location temp2 = l2.clone();
        temp1.setY(0.0);
        temp2.setY(0.0);
        return temp1.distanceSquared(temp2);
    }
    
    public static List<LavaFlow> getLavaFlow(final Player player, final AbilityType type) {
        final List<LavaFlow> list = new ArrayList<LavaFlow>();
        for (final LavaFlow lf : CoreAbility.getAbilitiesSuper(LavaFlow.class, LavaFlowAdm.class)) {
            if (lf.player != null && lf.player == player && lf.type != null && lf.type == type) {
                list.add(lf);
            }
        }
        return list;
    }
    
    @Deprecated
    public static Material getRevertMaterial() {
        final LavaFlow lf = (LavaFlow)CoreAbility.getAbility("LavaFlow");
        final Material m = lf.revertMaterial;
        return m;
    }
    
    public static Map<Block, TempBlock> getTempLandBlocks() {
        return LavaFlow.TEMP_LAND_BLOCKS;
    }
    
    public static Map<Block, TempBlock> getTempLavaBlocks() {
        return LavaFlow.TEMP_LAVA_BLOCKS;
    }
    
    @Override
    public void progress() {
        if (this.shiftCounter > 0 && this.type == AbilityType.SHIFT) {
            this.removeSlowly();
            return;
        }
        if (this.removing) {
            return;
        }
        if (this.player.isDead() || !this.player.isOnline() || this.player.getWorld() != this.world) {
            this.removeSlowly();
            return;
        }
        final Random random = new Random();
        for (final TempBlock tempBlock : this.affectedBlocks) {
            if (tempBlock.isReverted()) {
                continue;
            }
            if (random.nextInt(100) >= this.redParticlesChance) {
                continue;
            }
            final Location particleLocation = tempBlock.getBlock().getLocation().add(0.5, 1.0, 0.5);
            GeneralMethods.displayColoredParticle(particleLocation, Color.RED);
        }
        if (this.type == AbilityType.SHIFT) {
            if (System.currentTimeMillis() - this.time > this.shiftRemoveDelay) {
                this.removeSlowly();
                return;
            }
            if (!this.player.isSneaking() && !this.removing) {
                if (!this.affectedBlocks.isEmpty()) {
                    this.removeOnDelay();
                    this.removing = true;
                    this.bPlayer.addCooldown(this, this.shiftCooldown);
                }
                else {
                    this.removeSlowly();
                }
                return;
            }
            if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
                this.removeSlowly();
                return;
            }
            if (this.origin == null) {
                this.origin = this.player.getLocation().clone().add(0.0, -1.0, 0.0);
                if (!this.isEarthbendable(this.origin.getBlock()) && this.origin.getBlock().getType() != Material.GLOWSTONE) {
                    this.removeSlowly();
                    return;
                }
            }
            for (double x = -this.currentRadius; x <= this.currentRadius + this.particleOffset; ++x) {
                for (double z = -this.currentRadius; z < this.currentRadius + this.particleOffset; ++z) {
                    final Location loc = this.origin.clone().add(x, 0.0, z);
                    final Block block = GeneralMethods.getTopBlock(loc, this.upwardFlow, this.downwardFlow);
                    if (block != null) {
                        final double dSquared = distanceSquaredXZ(block.getLocation(), this.origin);
                        if (dSquared > Math.pow(this.shiftPlatformRadius, 2.0)) {
                            if (dSquared < Math.pow(this.currentRadius, 2.0) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                                if ((dSquared < this.shiftPlatformRadius * 4.0 || !this.getAdjacentLavaBlocks(block.getLocation()).isEmpty()) && !ElementalAbility.isLava(block)) {
                                    if (ElementalAbility.isPlant(block) || ElementalAbility.isSnow(block)) {
                                        final Block lower = block.getRelative(BlockFace.DOWN);
                                        if (ElementalAbility.isPlant(lower) || ElementalAbility.isSnow(lower)) {
                                            final Block lower2 = lower.getRelative(BlockFace.DOWN);
                                            if (ElementalAbility.isEarth(lower2) || ElementalAbility.isSand(lower2) || ElementalAbility.isMetal(lower2)) {
                                                this.createLava(lower2);
                                            }
                                        }
                                        else if (ElementalAbility.isEarth(lower) || ElementalAbility.isSand(lower) || ElementalAbility.isMetal(lower)) {
                                            this.createLava(lower);
                                        }
                                    }
                                    else if (ElementalAbility.isEarth(block) || ElementalAbility.isSand(block) || ElementalAbility.isMetal(block)) {
                                        this.createLava(block);
                                    }
                                }
                            }
                            else if (Math.random() < this.particleDensity && dSquared < Math.pow(this.currentRadius + this.particleDensity, 2.0) && this.currentRadius + this.particleDensity < this.shiftMaxRadius && random.nextInt(3) == 0) {
                                ParticleEffect.LAVA.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 1);
                            }
                        }
                    }
                }
                if (!this.shiftIsFinished && random.nextInt(10) == 0) {
                    ParticleEffect.LAVA.display(this.player.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 1);
                }
                this.currentRadius += this.shiftFlowSpeed;
                if (this.currentRadius > this.shiftMaxRadius) {
                    this.currentRadius = this.shiftMaxRadius;
                    this.shiftIsFinished = true;
                }
            }
        }
        else if (this.type == AbilityType.CLICK) {
            final long curTime = System.currentTimeMillis() - this.time;
            final double delay = this.makeLava ? ((double)this.clickLavaDelay) : ((double)this.clickLandDelay);
            if (this.makeLava && curTime > this.clickLavaCleanupDelay) {
                this.makeLava = false;
                this.removeSlowly();
                return;
            }
            if (!this.makeLava && curTime > this.clickLandCleanupDelay) {
                this.removeSlowly();
                return;
            }
            if (!this.makeLava && curTime < delay) {
                return;
            }
            if (this.makeLava && curTime < delay) {
                for (double x2 = -this.clickLavaRadius; x2 <= this.clickLavaRadius; ++x2) {
                    for (double z2 = -this.clickLavaRadius; z2 <= this.clickLavaRadius; ++z2) {
                        final Location loc2 = this.origin.clone().add(x2, 0.0, z2);
                        final Block tempBlock2 = GeneralMethods.getTopBlock(loc2, this.upwardFlow, this.downwardFlow);
                        if (!ElementalAbility.isWater(tempBlock2) && tempBlock2 != null && !ElementalAbility.isLava(tempBlock2) && Math.random() < this.particleDensity && tempBlock2.getLocation().distanceSquared(this.origin) <= Math.pow(this.clickLavaRadius, 2.0) && random.nextInt(5) == 0) {
                            ParticleEffect.LAVA.display(loc2, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 1);
                        }
                    }
                }
                return;
            }
            if (!this.clickIsFinished) {
                this.clickIsFinished = true;
                for (double radius = this.makeLava ? this.clickLavaRadius : this.clickLandRadius, x3 = -radius; x3 <= radius; ++x3) {
                    for (double z3 = -radius; z3 <= radius; ++z3) {
                        final Location loc3 = this.origin.clone().add(x3, 0.0, z3);
                        final Block tempBlock3 = GeneralMethods.getTopBlock(loc3, this.upwardFlow, this.downwardFlow);
                        final double dSquared2 = distanceSquaredXZ(tempBlock3.getLocation(), this.origin);
                        if (dSquared2 < Math.pow(radius, 2.0) && !GeneralMethods.isRegionProtectedFromBuild(this, loc3)) {
                            if (this.makeLava && !ElementalAbility.isLava(tempBlock3)) {
                                this.clickIsFinished = false;
                                if (Math.random() < this.lavaCreateSpeed) {
                                    if (!ElementalAbility.isLava(tempBlock3) || ElementalAbility.isSnow(tempBlock3)) {
                                        if (ElementalAbility.isPlant(tempBlock3) || ElementalAbility.isSnow(tempBlock3)) {
                                            final Block lower3 = tempBlock3.getRelative(BlockFace.DOWN);
                                            if (ElementalAbility.isPlant(lower3) || ElementalAbility.isSnow(lower3)) {
                                                final Block lower4 = lower3.getRelative(BlockFace.DOWN);
                                                if (ElementalAbility.isEarth(lower4) || ElementalAbility.isSand(lower4) || ElementalAbility.isMetal(lower4)) {
                                                    this.createLava(lower4);
                                                }
                                            }
                                            else if (ElementalAbility.isEarth(lower3) || ElementalAbility.isSand(lower3) || ElementalAbility.isMetal(lower3)) {
                                                this.createLava(lower3);
                                            }
                                        }
                                        else if (ElementalAbility.isEarth(tempBlock3) || ElementalAbility.isSand(tempBlock3) || ElementalAbility.isMetal(tempBlock3)) {
                                            this.createLava(tempBlock3);
                                        }
                                    }
                                }
                                else if (random.nextInt(4) == 0) {
                                    final Block block2 = loc3.getBlock();
                                    final Block above = block2.getRelative(BlockFace.UP);
                                    if ((ElementalAbility.isEarth(block2) || ElementalAbility.isSand(block2) || ElementalAbility.isMetal(block2)) && !ElementalAbility.isWater(above)) {
                                        ParticleEffect.LAVA.display(loc3, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 1);
                                    }
                                }
                            }
                            else if (!this.makeLava && ElementalAbility.isLava(tempBlock3)) {
                                this.clickIsFinished = false;
                                if (Math.random() < this.landCreateSpeed) {
                                    this.removeLava(tempBlock3);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void createLava(final Block block) {
        if (ElementalAbility.isEarth(block) || ElementalAbility.isSand(block) || ElementalAbility.isMetal(block)) {
            if (ElementalAbility.isPlant(block.getRelative(BlockFace.UP)) || ElementalAbility.isSnow(block.getRelative(BlockFace.UP))) {
                final Block above = block.getRelative(BlockFace.UP);
                final Block above2 = above.getRelative(BlockFace.UP);
                if (!ElementalAbility.isPlant(above) && !ElementalAbility.isSnow(above)) {
                    return;
                }
                final TempBlock tb = TempBlockManager.createTempBlock(above, Material.AIR);
                LavaFlow.TEMP_AIR_BLOCKS.put(above, tb);
                this.affectedBlocks.add(tb);
                if (ElementalAbility.isPlant(above2) && above2.getType().equals((Object)Material.TALL_GRASS)) {
                    final TempBlock tb2 = TempBlockManager.createTempBlock(above2, Material.AIR);
                    LavaFlow.TEMP_AIR_BLOCKS.put(above2, tb2);
                    this.affectedBlocks.add(tb);
                }
            }
            final TempBlock tblock = TempBlockManager.createTempBlockWithLevel(block, Material.LAVA, 0);
            LavaFlow.TEMP_LAVA_BLOCKS.put(block, tblock);
            this.affectedBlocks.add(tblock);
            if (this.allowNaturalFlow) {
                TempBlockManager.removeBlock(block);
            }
        }
    }
    
    public void removeLava(final Block testBlock) {
        if (LavaFlow.TEMP_LAVA_BLOCKS.containsKey(testBlock)) {
            final TempBlock tb = LavaFlow.TEMP_LAVA_BLOCKS.get(testBlock);
            tb.revertBlock();
            LavaFlow.TEMP_LAVA_BLOCKS.remove(testBlock);
            this.affectedBlocks.remove(tb);
            return;
        }
        final TempBlock tblock = TempBlockManager.createTempBlock(testBlock, this.revertMaterial);
        this.affectedBlocks.add(tblock);
        LavaFlow.TEMP_LAND_BLOCKS.put(testBlock, tblock);
    }
    
    public void removeOnDelay() {
        final BukkitRunnable br = new BukkitRunnable() {
            public void run() {
                LavaFlow.this.removeSlowly();
            }
        };
        br.runTaskLater((Plugin)ProjectKorra.plugin, (long)(this.shiftRemoveDelay / 1000.0 * 20.0));
        this.tasks.add(br);
    }
    
    public void removeSlowly() {
        super.remove();
        for (int i = this.affectedBlocks.size() - 1; i > -1; --i) {
            final TempBlock tblock = this.affectedBlocks.get(i);
            final boolean isTempAir = LavaFlow.TEMP_AIR_BLOCKS.containsValue(tblock);
            new BukkitRunnable() {
                public void run() {
                    tblock.revertBlock();
                    if (LavaFlow.TEMP_LAVA_BLOCKS.containsValue(tblock)) {
                        LavaFlow.this.affectedBlocks.remove(tblock);
                        LavaFlow.TEMP_LAVA_BLOCKS.remove(tblock.getBlock());
                    }
                    if (LavaFlow.TEMP_LAND_BLOCKS.containsValue(tblock)) {
                        LavaFlow.this.affectedBlocks.remove(tblock);
                        LavaFlow.TEMP_LAND_BLOCKS.remove(tblock.getBlock());
                    }
                    if (LavaFlow.TEMP_AIR_BLOCKS.containsValue(tblock)) {
                        LavaFlow.this.affectedBlocks.remove(tblock);
                        LavaFlow.TEMP_AIR_BLOCKS.remove(tblock.getBlock());
                    }
                    if (isTempAir && tblock.getState().getType() == Material.TALL_GRASS) {
                        tblock.getBlock().getRelative(BlockFace.UP).setType(Material.TALL_GRASS);
                    }
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, (long)(i / this.shiftRemoveSpeed));
        }
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        for (int i = this.affectedBlocks.size() - 1; i > -1; --i) {
            final TempBlock tblock = this.affectedBlocks.get(i);
            tblock.revertBlock();
            if (LavaFlow.TEMP_LAVA_BLOCKS.containsValue(tblock)) {
                this.affectedBlocks.remove(tblock);
                LavaFlow.TEMP_LAVA_BLOCKS.remove(tblock.getBlock());
            }
            if (LavaFlow.TEMP_LAND_BLOCKS.containsValue(tblock)) {
                this.affectedBlocks.remove(tblock);
                LavaFlow.TEMP_LAND_BLOCKS.remove(tblock.getBlock());
            }
        }
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
    }
    
    public List<Block> getAdjacentLavaBlocks(final Location loc) {
        final List<Block> list = getAdjacentBlocks(loc);
        for (int i = 0; i < list.size(); ++i) {
            final Block block = list.get(i);
            if (!ElementalAbility.isLava(block)) {
                list.remove(i);
                --i;
            }
        }
        return list;
    }
    
    @Override
    public String getName() {
        return "LavaFlow";
    }
    
    @Override
    public Location getLocation() {
        if (this.origin != null) {
            return this.origin;
        }
        if (this.player != null) {
            return this.player.getLocation();
        }
        return null;
    }
    
    @Override
    public long getCooldown() {
        return (this.type == AbilityType.CLICK) ? this.clickLandCooldown : this.shiftCooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final TempBlock tblock : this.affectedBlocks) {
            locations.add(tblock.getLocation());
        }
        return locations;
    }
    
    @Generated
    public boolean isRemoving() {
        return this.removing;
    }
    
    @Generated
    public boolean isMakeLava() {
        return this.makeLava;
    }
    
    @Generated
    public boolean isClickIsFinished() {
        return this.clickIsFinished;
    }
    
    @Generated
    public boolean isShiftIsFinished() {
        return this.shiftIsFinished;
    }
    
    @Generated
    public boolean isAllowNaturalFlow() {
        return this.allowNaturalFlow;
    }
    
    @Generated
    public int getRedParticlesChance() {
        return this.redParticlesChance;
    }
    
    @Generated
    public int getShiftCounter() {
        return this.shiftCounter;
    }
    
    @Generated
    public int getUpwardFlow() {
        return this.upwardFlow;
    }
    
    @Generated
    public int getDownwardFlow() {
        return this.downwardFlow;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getClickLavaDelay() {
        return this.clickLavaDelay;
    }
    
    @Generated
    public long getClickLandDelay() {
        return this.clickLandDelay;
    }
    
    @Generated
    public long getClickLavaCooldown() {
        return this.clickLavaCooldown;
    }
    
    @Generated
    public long getClickLandCooldown() {
        return this.clickLandCooldown;
    }
    
    @Generated
    public long getShiftCooldown() {
        return this.shiftCooldown;
    }
    
    @Generated
    public long getClickLavaCleanupDelay() {
        return this.clickLavaCleanupDelay;
    }
    
    @Generated
    public long getClickLandCleanupDelay() {
        return this.clickLandCleanupDelay;
    }
    
    @Generated
    public double getParticleDensity() {
        return this.particleDensity;
    }
    
    @Generated
    public double getParticleOffset() {
        return this.particleOffset;
    }
    
    @Generated
    public double getCurrentRadius() {
        return this.currentRadius;
    }
    
    @Generated
    public double getShiftPlatformRadius() {
        return this.shiftPlatformRadius;
    }
    
    @Generated
    public double getShiftMaxRadius() {
        return this.shiftMaxRadius;
    }
    
    @Generated
    public double getShiftFlowSpeed() {
        return this.shiftFlowSpeed;
    }
    
    @Generated
    public double getShiftRemoveSpeed() {
        return this.shiftRemoveSpeed;
    }
    
    @Generated
    public double getShiftRemoveDelay() {
        return this.shiftRemoveDelay;
    }
    
    @Generated
    public double getClickRange() {
        return this.clickRange;
    }
    
    @Generated
    public double getClickLavaRadius() {
        return this.clickLavaRadius;
    }
    
    @Generated
    public double getClickLandRadius() {
        return this.clickLandRadius;
    }
    
    @Generated
    public double getLavaCreateSpeed() {
        return this.lavaCreateSpeed;
    }
    
    @Generated
    public double getLandCreateSpeed() {
        return this.landCreateSpeed;
    }
    
    @Generated
    public AbilityType getType() {
        return this.type;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public ArrayList<TempBlock> getAffectedBlocks() {
        return this.affectedBlocks;
    }
    
    @Generated
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public World getWorld() {
        return this.world;
    }
    
    @Generated
    public void setRemoving(final boolean removing) {
        this.removing = removing;
    }
    
    @Generated
    public void setMakeLava(final boolean makeLava) {
        this.makeLava = makeLava;
    }
    
    @Generated
    public void setClickIsFinished(final boolean clickIsFinished) {
        this.clickIsFinished = clickIsFinished;
    }
    
    @Generated
    public void setShiftIsFinished(final boolean shiftIsFinished) {
        this.shiftIsFinished = shiftIsFinished;
    }
    
    @Generated
    public void setAllowNaturalFlow(final boolean allowNaturalFlow) {
        this.allowNaturalFlow = allowNaturalFlow;
    }
    
    @Generated
    public void setRedParticlesChance(final int redParticlesChance) {
        this.redParticlesChance = redParticlesChance;
    }
    
    @Generated
    public void setShiftCounter(final int shiftCounter) {
        this.shiftCounter = shiftCounter;
    }
    
    @Generated
    public void setUpwardFlow(final int upwardFlow) {
        this.upwardFlow = upwardFlow;
    }
    
    @Generated
    public void setDownwardFlow(final int downwardFlow) {
        this.downwardFlow = downwardFlow;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setClickLavaDelay(final long clickLavaDelay) {
        this.clickLavaDelay = clickLavaDelay;
    }
    
    @Generated
    public void setClickLandDelay(final long clickLandDelay) {
        this.clickLandDelay = clickLandDelay;
    }
    
    @Generated
    public void setClickLavaCooldown(final long clickLavaCooldown) {
        this.clickLavaCooldown = clickLavaCooldown;
    }
    
    @Generated
    public void setClickLandCooldown(final long clickLandCooldown) {
        this.clickLandCooldown = clickLandCooldown;
    }
    
    @Generated
    public void setShiftCooldown(final long shiftCooldown) {
        this.shiftCooldown = shiftCooldown;
    }
    
    @Generated
    public void setClickLavaCleanupDelay(final long clickLavaCleanupDelay) {
        this.clickLavaCleanupDelay = clickLavaCleanupDelay;
    }
    
    @Generated
    public void setClickLandCleanupDelay(final long clickLandCleanupDelay) {
        this.clickLandCleanupDelay = clickLandCleanupDelay;
    }
    
    @Generated
    public void setParticleDensity(final double particleDensity) {
        this.particleDensity = particleDensity;
    }
    
    @Generated
    public void setParticleOffset(final double particleOffset) {
        this.particleOffset = particleOffset;
    }
    
    @Generated
    public void setCurrentRadius(final double currentRadius) {
        this.currentRadius = currentRadius;
    }
    
    @Generated
    public void setShiftPlatformRadius(final double shiftPlatformRadius) {
        this.shiftPlatformRadius = shiftPlatformRadius;
    }
    
    @Generated
    public void setShiftMaxRadius(final double shiftMaxRadius) {
        this.shiftMaxRadius = shiftMaxRadius;
    }
    
    @Generated
    public void setShiftFlowSpeed(final double shiftFlowSpeed) {
        this.shiftFlowSpeed = shiftFlowSpeed;
    }
    
    @Generated
    public void setShiftRemoveSpeed(final double shiftRemoveSpeed) {
        this.shiftRemoveSpeed = shiftRemoveSpeed;
    }
    
    @Generated
    public void setShiftRemoveDelay(final double shiftRemoveDelay) {
        this.shiftRemoveDelay = shiftRemoveDelay;
    }
    
    @Generated
    public void setClickRange(final double clickRange) {
        this.clickRange = clickRange;
    }
    
    @Generated
    public void setClickLavaRadius(final double clickLavaRadius) {
        this.clickLavaRadius = clickLavaRadius;
    }
    
    @Generated
    public void setClickLandRadius(final double clickLandRadius) {
        this.clickLandRadius = clickLandRadius;
    }
    
    @Generated
    public void setLavaCreateSpeed(final double lavaCreateSpeed) {
        this.lavaCreateSpeed = lavaCreateSpeed;
    }
    
    @Generated
    public void setLandCreateSpeed(final double landCreateSpeed) {
        this.landCreateSpeed = landCreateSpeed;
    }
    
    @Generated
    public void setType(final AbilityType type) {
        this.type = type;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setAffectedBlocks(final ArrayList<TempBlock> affectedBlocks) {
        this.affectedBlocks = affectedBlocks;
    }
    
    @Generated
    public void setTasks(final ArrayList<BukkitRunnable> tasks) {
        this.tasks = tasks;
    }
    
    @Generated
    public void setRevertMaterial(final Material revertMaterial) {
        this.revertMaterial = revertMaterial;
    }
    
    @Generated
    public void setWorld(final World world) {
        this.world = world;
    }
    
    static {
        TEMP_LAVA_BLOCKS = new ConcurrentHashMap<Block, TempBlock>();
        TEMP_LAND_BLOCKS = new ConcurrentHashMap<Block, TempBlock>();
        TEMP_AIR_BLOCKS = new ConcurrentHashMap<Block, TempBlock>();
    }
    
    public enum AbilityType
    {
        SHIFT, 
        CLICK;
    }
}
