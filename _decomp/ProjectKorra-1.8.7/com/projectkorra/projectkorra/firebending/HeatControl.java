// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import java.util.HashMap;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import java.util.ArrayList;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.player.PlayerUtils;
import java.util.List;
import java.util.Set;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.util.Vector;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.waterbending.WaterManipulation;
import com.projectkorra.projectkorra.waterbending.combo.IceWave;
import com.projectkorra.projectkorra.waterbending.WaterSpoutWave;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChange;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArmsSpear;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.waterbending.SurgeWave;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.Map;
import com.projectkorra.projectkorra.ability.FireAbility;

public class HeatControl extends FireAbility
{
    private static final Map<Material, Material> COOKABLE_MAP;
    private static final Map<Block, TempBlock> MELTED_BLOCKS;
    private final HeatControlType heatControlType;
    private long cookTime;
    private long cookInterval;
    private long extinguishCooldown;
    private double extinguishRadius;
    private double meltRange;
    private double meltRadius;
    private Location meltLocation;
    private int solidifyRadius;
    private long solidifyDelay;
    private long solidifyLastBlockTime;
    private long solidifyRevertTime;
    private double solidifyMaxRadius;
    private double solidifyRange;
    private boolean solidifyRevert;
    private boolean solidifying;
    private Location solidifyLocation;
    private Random randy;
    
    public HeatControl(final Player player, final HeatControlType heatControlType) {
        super(player);
        this.heatControlType = heatControlType;
        this.setFields();
        if (this.heatControlType == HeatControlType.COOK) {
            if (!isCookable(player.getInventory().getItemInMainHand().getType())) {
                this.remove();
                new HeatControl(player, HeatControlType.SOLIDIFY);
                return;
            }
            this.start();
        }
        else if (this.heatControlType == HeatControlType.EXTINGUISH) {
            if (this.bPlayer.isOnCooldown(this.getName() + "Extinguish")) {
                this.remove();
                return;
            }
            this.start();
        }
        else if (this.heatControlType == HeatControlType.MELT) {
            this.meltLocation = GeneralMethods.getTargetedLocation(player, this.meltRange, new Material[0]);
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.meltLocation, this.meltRadius)) {
                if (ElementalAbility.isMeltable(block)) {
                    melt(player, block);
                }
            }
        }
        else if (this.heatControlType == HeatControlType.SOLIDIFY) {
            if (!this.bPlayer.canBend(this)) {
                return;
            }
            if (getLavaBlock(player, this.solidifyRange) == null) {
                this.remove();
                new HeatControl(player, HeatControlType.EXTINGUISH);
                return;
            }
            this.solidifyLastBlockTime = System.currentTimeMillis();
            this.start();
        }
    }
    
    public static boolean isCookable(final Material material) {
        return HeatControl.COOKABLE_MAP.containsKey(material);
    }
    
    public static boolean canBurn(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return true;
        }
        if (bPlayer.getBoundAbilityName().equals("HeatControl") || CoreAbility.hasAbility(player, FireJet.class)) {
            player.setFireTicks(-1);
            return false;
        }
        if (player.getFireTicks() > 80 && bPlayer.canBendPassive(CoreAbility.getAbility(HeatControl.class))) {
            player.setFireTicks(80);
        }
        return true;
    }
    
    public static void melt(final Player player, final Block block) {
        if (GeneralMethods.isRegionProtectedFromBuild(player, "HeatControl", block.getLocation())) {
            return;
        }
        if (!SurgeWave.canThaw(block)) {
            SurgeWave.thaw(block);
            return;
        }
        if (!Torrent.canThaw(block)) {
            Torrent.thaw(block);
            return;
        }
        if (WaterArmsSpear.canThaw(block)) {
            WaterArmsSpear.thaw(block);
            return;
        }
        if (TempBlockManager.isTempBlock(block)) {
            final TempBlock tb = TempBlockManager.getTempBlock(block);
            if (PhaseChange.isFrozenTempBlock(tb)) {
                PhaseChange.thaw(tb);
            }
        }
        WaterSpoutWave.thaw(block);
        IceWave.thaw(block);
        if (ElementalAbility.isMeltable(block) && !TempBlockManager.isTempBlock(block) && WaterManipulation.canPhysicsChange(block)) {
            if (block.getType() == Material.SNOW) {
                block.setType(Material.AIR);
                return;
            }
            final TempBlock tb = TempBlockManager.createTempBlock(block, Material.WATER);
            HeatControl.MELTED_BLOCKS.put(block, tb);
            new BukkitRunnable() {
                public void run() {
                    final TempBlock tempBlock = HeatControl.MELTED_BLOCKS.get(block);
                    if (tempBlock == null) {
                        HeatControl.MELTED_BLOCKS.remove(block);
                        return;
                    }
                    tempBlock.revertBlock();
                    HeatControl.MELTED_BLOCKS.remove(block);
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, 6000L);
        }
    }
    
    public static Block getLavaBlock(final Player player, final double range) {
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(player, location)) {
                if (ElementalAbility.isLava(block)) {
                    if (TempBlockManager.isTempBlock(block)) {
                        final TempBlock tb = TempBlockManager.getTempBlock(block);
                        final byte full = 0;
                        if (tb.getState().getRawData() != 0 && !ElementalAbility.isLava(tb.getState().getType())) {
                            continue;
                        }
                    }
                    return block;
                }
            }
        }
        return null;
    }
    
    public static boolean isMeltedBlock(final Block block) {
        return HeatControl.MELTED_BLOCKS.get(block) != null;
    }
    
    public void setFields() {
        if (this.heatControlType == HeatControlType.COOK) {
            this.cookTime = System.currentTimeMillis();
            this.cookInterval = CoreAbility.getConfig().getLong("Abilities.Fire.HeatControl.Cook.Interval");
        }
        else if (this.heatControlType == HeatControlType.EXTINGUISH) {
            this.extinguishCooldown = CoreAbility.getConfig().getLong("Abilities.Fire.HeatControl.Extinguish.Cooldown");
            this.extinguishRadius = (double)CoreAbility.getConfig().getLong("Abilities.Fire.HeatControl.Extinguish.Radius");
            this.extinguishRadius = this.getDayFactor(this.extinguishRadius);
        }
        else if (this.heatControlType == HeatControlType.MELT) {
            this.meltRange = CoreAbility.getConfig().getDouble("Abilities.Fire.HeatControl.Melt.Range");
            this.meltRadius = CoreAbility.getConfig().getDouble("Abilities.Fire.HeatControl.Melt.Radius");
            this.meltRange = this.getDayFactor(this.meltRange);
            this.meltRadius = this.getDayFactor(this.meltRadius);
        }
        else if (this.heatControlType == HeatControlType.SOLIDIFY) {
            this.solidifyRadius = 1;
            this.solidifyDelay = 50L;
            this.solidifyLastBlockTime = 0L;
            this.solidifyMaxRadius = CoreAbility.getConfig().getDouble("Abilities.Fire.HeatControl.Solidify.MaxRadius");
            this.solidifyRange = CoreAbility.getConfig().getDouble("Abilities.Fire.HeatControl.Solidify.Range");
            this.solidifyRevert = CoreAbility.getConfig().getBoolean("Abilities.Fire.HeatControl.Solidify.Revert");
            this.solidifyRevertTime = CoreAbility.getConfig().getLong("Abilities.Fire.HeatControl.Solidify.RevertTime");
            this.randy = ThreadLocalRandom.current();
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        if (this.heatControlType == HeatControlType.COOK) {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (!isCookable(this.player.getInventory().getItemInMainHand().getType())) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() - this.cookTime > this.cookInterval) {
                this.cook();
                this.cookTime = System.currentTimeMillis();
                return;
            }
            this.displayCookParticles();
        }
        else if (this.heatControlType == HeatControlType.EXTINGUISH) {
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown(this.getName() + "Extinguish", this.extinguishCooldown);
                this.remove();
                return;
            }
            final Set<Material> blocks = new HashSet<Material>();
            Collections.addAll(blocks, ElementalAbility.getTransparentMaterials());
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), this.extinguishRadius)) {
                final Material material = block.getType();
                if (material == Material.FIRE && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                    block.setType(Material.AIR);
                    block.getWorld().playEffect(block.getLocation(), Effect.EXTINGUISH, 0);
                }
            }
        }
        else if (this.heatControlType == HeatControlType.SOLIDIFY) {
            if (this.solidifyRadius >= this.solidifyMaxRadius) {
                this.remove();
                return;
            }
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (!this.solidifying) {
                this.solidifying = true;
            }
            final Location targetLocation = GeneralMethods.getTargetedLocation(this.player, this.solidifyRange, new Material[0]);
            this.resetLocation(targetLocation);
            final List<Location> area = GeneralMethods.getCircle(this.solidifyLocation, this.solidifyRadius, 3, true, true, 0);
            this.solidify(area);
        }
    }
    
    private void cook() {
        final ItemStack mainHandItem = this.player.getInventory().getItemInMainHand();
        final ItemStack cooked = this.getCooked(mainHandItem);
        PlayerUtils.safeGive(this.player, cooked);
        mainHandItem.subtract();
    }
    
    private ItemStack getCooked(final ItemStack is) {
        return new ItemStack((Material)HeatControl.COOKABLE_MAP.getOrDefault(is.getType(), Material.AIR));
    }
    
    public void displayCookParticles() {
        ParticleEffect.FLAME.display(this.player.getLocation().clone().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.0f, 3);
        ParticleEffect.SMOKE.display(this.player.getLocation().clone().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.0f, 2);
    }
    
    public void solidify(final List<Location> area) {
        if (System.currentTimeMillis() < this.solidifyLastBlockTime + this.solidifyDelay) {
            return;
        }
        final List<Block> lava = new ArrayList<Block>();
        for (final Location l : area) {
            if (ElementalAbility.isLava(l.getBlock())) {
                lava.add(l.getBlock());
            }
        }
        this.solidifyLastBlockTime = System.currentTimeMillis();
        if (lava.size() == 0) {
            ++this.solidifyRadius;
            return;
        }
        final Block b = lava.get(this.randy.nextInt(lava.size()));
        final Material tempRevertMaterial = Material.MAGMA_BLOCK;
        TempBlock tempBlock;
        if (TempBlockManager.isTempBlock(b)) {
            tempBlock = TempBlockManager.getTempBlock(b);
            tempBlock.setType(tempRevertMaterial);
        }
        else {
            tempBlock = TempBlockManager.createTempBlock(b, tempRevertMaterial);
        }
        if (LavaFlow.isLavaFlowBlock(tempBlock.getBlock())) {
            new BukkitRunnable() {
                public void run() {
                    ParticleEffect.SMOKE.display(tempBlock.getBlock().getLocation().clone().add(0.5, 1.0, 0.5), 0.1f, 0.1f, 0.1f, 0.01f, 3);
                    if (HeatControl.this.randy.nextInt(3) == 0) {
                        tempBlock.getBlock().getWorld().playSound(tempBlock.getBlock().getLocation(), Sound.BLOCK_FIRE_EXTINGUISH, 0.5f, 1.0f);
                    }
                    LavaFlow.removeBlock(tempBlock.getBlock());
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, 20L);
            return;
        }
        new BukkitRunnable() {
            public void run() {
                final boolean bool = Math.random() > 0.5;
                if (HeatControl.this.solidifyRevert) {}
                tempBlock.revertBlock();
                if (bool) {
                    tempBlock.getBlock().setType(Material.STONE);
                }
                else {
                    tempBlock.getBlock().setType(Material.COBBLESTONE);
                }
                ParticleEffect.SMOKE.display(tempBlock.getBlock().getLocation().clone().add(0.5, 1.0, 0.5), 0.1f, 0.1f, 0.1f, 0.01f, 3);
                if (HeatControl.this.randy.nextInt(3) == 0) {
                    tempBlock.getBlock().getWorld().playSound(tempBlock.getBlock().getLocation(), Sound.BLOCK_FIRE_EXTINGUISH, 0.5f, 1.0f);
                }
            }
        }.runTaskLater((Plugin)ProjectKorra.plugin, 20L);
    }
    
    public void resetLocation(final Location loc) {
        if (this.solidifyLocation == null) {
            this.solidifyLocation = loc;
            return;
        }
        if (!loc.equals((Object)this.solidifyLocation)) {
            this.solidifyRadius = 1;
            this.solidifyLocation = loc;
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return this.heatControlType != null && this.heatControlType.equals(HeatControlType.COOK);
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "HeatControl";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    static {
        COOKABLE_MAP = Map.of(Material.BEEF, Material.COOKED_BEEF, Material.COD, Material.COOKED_COD, Material.SALMON, Material.COOKED_SALMON, Material.CHICKEN, Material.COOKED_CHICKEN, Material.PORKCHOP, Material.COOKED_PORKCHOP, Material.POTATO, Material.BAKED_POTATO, Material.MUTTON, Material.COOKED_MUTTON, Material.RABBIT, Material.COOKED_RABBIT);
        MELTED_BLOCKS = new HashMap<Block, TempBlock>();
    }
    
    public enum HeatControlType
    {
        COOK, 
        EXTINGUISH, 
        MELT, 
        SOLIDIFY;
    }
}
