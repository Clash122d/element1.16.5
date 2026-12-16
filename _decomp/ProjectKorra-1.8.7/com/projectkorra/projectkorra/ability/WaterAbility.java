// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArms;
import com.projectkorra.projectkorra.waterbending.SurgeWave;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Sound;
import org.bukkit.Effect;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.rpg.RPGMethods;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.waterbending.SurgeWall;
import com.projectkorra.projectkorra.firebending.HeatControl;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChange;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.block.BlockFace;

public abstract class WaterAbility extends ElementalAbility
{
    private static final BlockFace[] FACES;
    
    public WaterAbility(final Player player) {
        super(player);
    }
    
    public static boolean isBendableWaterTempBlock(final Block block) {
        final TempBlock tempBlock = TempBlockManager.getTempBlock(block);
        return tempBlock != null && isBendableWaterTempBlock(tempBlock);
    }
    
    public static boolean isBendableWaterTempBlock(final TempBlock tempBlock) {
        return tempBlock != null && (PhaseChange.isFrozenTempBlock(tempBlock) || HeatControl.isMeltedBlock(tempBlock.getBlock()) || SurgeWall.isSourceBlock(tempBlock));
    }
    
    public static boolean isWaterbendableBlock(final Block block) {
        return ElementalAbility.isWater(block) || ElementalAbility.isIce(block) || ElementalAbility.isPlant(block) || isSnow(block);
    }
    
    public static Block getIceSourceBlock(final Player player, final double range) {
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(player, "IceBlast", location)) {
                if (isIcebendable(player, block, false)) {
                    if (!TempBlockManager.isTempBlock(block) || isBendableWaterTempBlock(block)) {
                        return block;
                    }
                }
            }
        }
        return null;
    }
    
    public static double getNightFactor(final double value, final World world) {
        if (!ElementalAbility.isNight(world)) {
            return value;
        }
        if (GeneralMethods.hasRPG()) {
            if (ElementalAbility.isLunarEclipse(world)) {
                return RPGMethods.getFactor("LunarEclipse") * value;
            }
            if (ElementalAbility.isFullMoon(world)) {
                return RPGMethods.getFactor("FullMoon") * value;
            }
            return CoreAbility.getConfig().getDouble("Properties.Water.NightFactor") * value;
        }
        else {
            if (ElementalAbility.isFullMoon(world)) {
                return CoreAbility.getConfig().getDouble("Properties.Water.FullMoonFactor") * value;
            }
            return CoreAbility.getConfig().getDouble("Properties.Water.NightFactor") * value;
        }
    }
    
    public static double getNightFactor(final World world) {
        return getNightFactor(1.0, world);
    }
    
    public static Block getPlantSourceBlock(final Player player, final double range, final boolean onlyLeaves) {
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(player, "PlantDisc", location)) {
                if (isPlantbendable(player, block, onlyLeaves)) {
                    if (!TempBlockManager.isTempBlock(block) || isBendableWaterTempBlock(block)) {
                        return block;
                    }
                }
            }
        }
        return null;
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range, final boolean plantbending) {
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return null;
        }
        final Block testBlock = player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), (range > 3.0) ? 3 : ((int)range));
        if (isWaterbendable(player, null, testBlock) && (!ElementalAbility.isPlant(testBlock) || plantbending)) {
            return testBlock;
        }
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (ElementalAbility.isTransparent(player, block) || ElementalAbility.isIce(block) || ElementalAbility.isPlant(block) || isSnow(block)) {
                if (!GeneralMethods.isRegionProtectedFromBuild(player, "WaterManipulation", location)) {
                    if (isWaterbendable(player, null, block) && (!ElementalAbility.isPlant(block) || plantbending)) {
                        if (!TempBlockManager.isTempBlock(block) || isBendableWaterTempBlock(block)) {
                            return block;
                        }
                    }
                }
            }
        }
        return null;
    }
    
    public static boolean isAdjacentToFrozenBlock(final Block block) {
        for (final BlockFace face : WaterAbility.FACES) {
            if (PhaseChange.isFrozenTempBlock(block.getRelative(face))) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isIcebendable(final Player player, final Block block, final boolean onlyIce) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && ElementalAbility.isIce(block) && bPlayer.canIcebend() && (!onlyIce || block.getType() == Material.ICE);
    }
    
    public static boolean isPlantbendable(final Player player, final Block block, final boolean onlyLeaves) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        if (onlyLeaves) {
            return ElementalAbility.isPlant(block) && bPlayer.canPlantbend() && isLeaves(block);
        }
        return ElementalAbility.isPlant(block) && bPlayer.canPlantbend();
    }
    
    public static boolean isLeaves(final Block block) {
        return block != null && isLeaves(block.getType());
    }
    
    public static boolean isLeaves(final Material material) {
        return material == Material.OAK_LEAVES || material == Material.BIRCH_LEAVES || material == Material.SPRUCE_LEAVES || material == Material.JUNGLE_LEAVES || material == Material.ACACIA_LEAVES || material == Material.DARK_OAK_LEAVES;
    }
    
    public static boolean isSnow(final Block block) {
        return block != null && isSnow(block.getType());
    }
    
    public static boolean isSnow(final Material material) {
        return material == Material.SNOW || material == Material.SNOW_BLOCK;
    }
    
    public static boolean isWaterbendable(final Player player, final String abilityName, final Block block) {
        final byte full = 0;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && isWaterbendableBlock(block) && !GeneralMethods.isRegionProtectedFromBuild(player, abilityName, block.getLocation()) && (!TempBlockManager.isTempBlock(block) || isBendableWaterTempBlock(block)) && ((ElementalAbility.isWater(block) && block.getData() == 0) || ((!ElementalAbility.isIce(block) || bPlayer.canIcebend()) && (!ElementalAbility.isPlant(block) || bPlayer.canPlantbend())));
    }
    
    public static void playFocusWaterEffect(final Block block) {
        if (block == null) {
            return;
        }
        block.getWorld().playEffect(block.getLocation(), Effect.SMOKE, 4, 20);
    }
    
    public static void playIcebendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Water.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Water.IceSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Water.IceSound.Pitch");
            Sound sound = Sound.ITEM_FLINTANDSTEEL_USE;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Water.IceSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Water.IceSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playPlantbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Water.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Water.PlantSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Water.PlantSound.Pitch");
            Sound sound = Sound.BLOCK_GRASS_STEP;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Water.PlantSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Water.PlantSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playWaterbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Water.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Water.WaterSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Water.WaterSound.Pitch");
            Sound sound = Sound.BLOCK_WATER_AMBIENT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Water.WaterSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Water.WaterSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    @Deprecated
    public static void removeWaterSpouts(final Location loc, final double radius, final Player source) {
        WaterSpout.removeSpouts(loc, radius, source);
    }
    
    @Deprecated
    public static void removeWaterSpouts(final Location loc, final Player source) {
        removeWaterSpouts(loc, 1.5, source);
    }
    
    public static void stopBending() {
        SurgeWall.removeAllCleanup();
        SurgeWave.removeAllCleanup();
        WaterArms.removeAllCleanup();
    }
    
    public boolean canAutoSource() {
        return CoreAbility.getConfig().getBoolean("Abilities." + String.valueOf(this.getElement()) + "." + this.getName() + ".CanAutoSource");
    }
    
    public boolean canDynamicSource() {
        return CoreAbility.getConfig().getBoolean("Abilities." + String.valueOf(this.getElement()) + "." + this.getName() + ".CanDynamicSource");
    }
    
    @Override
    public Element getElement() {
        return Element.WATER;
    }
    
    public Block getIceSourceBlock(final double range) {
        return getIceSourceBlock(this.player, range);
    }
    
    public double getNightFactor() {
        if (this.getLocation() != null) {
            return getNightFactor(this.getLocation().getWorld());
        }
        return (this.player != null) ? getNightFactor(this.player.getLocation().getWorld()) : 1.0;
    }
    
    public double getNightFactor(final double value) {
        return (this.player != null) ? getNightFactor(value, this.player.getWorld()) : value;
    }
    
    public Block getPlantSourceBlock(final double range) {
        return this.getPlantSourceBlock(range, false);
    }
    
    public Block getPlantSourceBlock(final double range, final boolean onlyLeaves) {
        return getPlantSourceBlock(this.player, range, onlyLeaves);
    }
    
    @Override
    public boolean isExplosiveAbility() {
        return false;
    }
    
    @Override
    public boolean isIgniteAbility() {
        return false;
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        super.handleCollision(collision);
        if (collision.isRemovingFirst()) {
            final ParticleEffect.ParticleData particleData = new ParticleEffect.BlockData(Material.WATER);
            ParticleEffect.BLOCK_CRACK.display(particleData, 1.0f, 1.0f, 1.0f, 0.1f, 10, collision.getLocationFirst(), 50.0);
        }
    }
    
    public boolean isIcebendable(final Block block) {
        return isIcebendable(this.player, block, false);
    }
    
    public boolean isPlantbendable(final Block block) {
        return isPlantbendable(this.player, block, false);
    }
    
    public boolean isWaterbendable(final Block block) {
        return this.isWaterbendable(this.player, block);
    }
    
    public boolean isWaterbendable(final Player player, final Block block) {
        return isWaterbendable(player, null, block);
    }
    
    public boolean allowBreakPlants() {
        return true;
    }
    
    static {
        FACES = new BlockFace[] { BlockFace.DOWN, BlockFace.UP, BlockFace.NORTH, BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH };
    }
}
