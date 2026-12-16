// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.earthbending.passive.DensityShift;
import com.projectkorra.projectkorra.earthbending.RaiseEarth;
import java.util.Iterator;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.ChatColor;
import com.destroystokyo.paper.block.TargetBlockInfo;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import com.projectkorra.projectkorra.patch.MaterialData;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.util.Information;
import java.util.Map;
import org.bukkit.block.Block;
import java.util.Set;

public abstract class EarthAbility extends ElementalAbility
{
    private static final Set<Block> PREVENT_EARTHBENDING;
    private static final Map<Block, Information> MOVED_EARTH;
    private static final Map<Integer, Information> TEMP_AIR_LOCATIONS;
    private static final List<Block> PREVENT_PHYSICS;
    
    public EarthAbility(final Player player) {
        super(player);
    }
    
    public static boolean isEarthbendable(final Block block, final boolean metal, final boolean sand, final boolean lava) {
        return ElementalAbility.isEarth(block) || (metal && ElementalAbility.isMetal(block)) || (sand && ElementalAbility.isSand(block)) || (lava && ElementalAbility.isLava(block));
    }
    
    public static boolean isEarthbendable(final MaterialData materialData, final boolean metal, final boolean sand, final boolean lava) {
        return ElementalAbility.isEarth(materialData) || (metal && ElementalAbility.isMetal(materialData)) || (sand && ElementalAbility.isSand(materialData)) || (lava && ElementalAbility.isLava(materialData.getMaterial()));
    }
    
    public static boolean isEarthbendable(final Player player, final Block block) {
        return isEarthbendable(player, null, block);
    }
    
    public static void addTempAirBlock(final Block block) {
        Information info;
        if (EarthAbility.MOVED_EARTH.containsKey(block)) {
            info = EarthAbility.MOVED_EARTH.get(block);
            EarthAbility.MOVED_EARTH.remove(block);
        }
        else {
            info = new Information();
            info.setBlock(block);
            info.setState(block.getState());
            info.setData(block.getData());
        }
        block.setType(Material.AIR);
        info.setTime(System.currentTimeMillis());
        EarthAbility.TEMP_AIR_LOCATIONS.put(info.getID(), info);
    }
    
    public static void displaySandParticle(final Location loc, final float xOffset, final float yOffset, final float zOffset, final float amount, final float speed, final boolean red) {
        if (amount <= 0.0f) {
            return;
        }
        for (int x = 0; x < amount; ++x) {
            if (!red) {
                ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.SAND), new Vector((Math.random() - 0.5) * xOffset, (Math.random() - 0.5) * yOffset, (Math.random() - 0.5) * zOffset), speed, loc, 255.0);
                ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.SANDSTONE), new Vector((Math.random() - 0.5) * xOffset, (Math.random() - 0.5) * yOffset, (Math.random() - 0.5) * zOffset), speed, loc, 255.0);
            }
            else if (red) {
                ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.SAND), new Vector((Math.random() - 0.5) * xOffset, (Math.random() - 0.5) * yOffset, (Math.random() - 0.5) * zOffset), speed, loc, 255.0);
                ParticleEffect.ITEM_CRACK.display(new ParticleEffect.ItemData(Material.RED_SANDSTONE), new Vector((Math.random() - 0.5) * xOffset, (Math.random() - 0.5) * yOffset, (Math.random() - 0.5) * zOffset), speed, loc, 255.0);
            }
        }
    }
    
    public static Block getEarthSourceBlock(final Player player, final String abilityName, final double range) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final Block testBlock = player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), (int)range);
        if (bPlayer == null) {
            return null;
        }
        if (isEarthbendable(testBlock, true, true, true)) {
            return testBlock;
        }
        if (!ElementalAbility.isTransparent(player, testBlock)) {
            return null;
        }
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(player, abilityName, location)) {
                if (isEarthbendable(player, block)) {
                    return block;
                }
            }
        }
        return null;
    }
    
    public static Block getLavaSourceBlock(final Player player, final double range) {
        final Block targetBlock = player.getTargetBlock((int)range, TargetBlockInfo.FluidMode.SOURCE_ONLY);
        if (targetBlock != null && targetBlock.getType() == Material.LAVA) {
            return targetBlock;
        }
        return null;
    }
    
    public static double getMetalAugment(final double value) {
        return value * CoreAbility.getConfig().getDouble("Properties.Earth.MetalPowerFactor");
    }
    
    public static Map<Block, Information> getMovedEarth() {
        return EarthAbility.MOVED_EARTH;
    }
    
    public static Block getNearbyEarthBlock(final Location loc, final double radius, final int maxVertical) {
        if (loc == null) {
            return null;
        }
        final int rotation = 30;
        for (int i = 0; i < radius; ++i) {
            Vector tracer = new Vector(i, 1, 0);
            for (int deg = 0; deg < 360; deg += 30) {
                final Location searchLoc = loc.clone().add(tracer);
                final Block block = GeneralMethods.getTopBlock(searchLoc, maxVertical);
                if (block != null && isEarthbendable(block, true, true, true)) {
                    return block;
                }
                tracer = GeneralMethods.rotateXZ(tracer, 30.0);
            }
        }
        return null;
    }
    
    public static Set<Block> getPreventEarthbendingBlocks() {
        return EarthAbility.PREVENT_EARTHBENDING;
    }
    
    public static List<Block> getPreventPhysicsBlocks() {
        return EarthAbility.PREVENT_PHYSICS;
    }
    
    public static ChatColor getSubChatColor() {
        return ChatColor.valueOf(ConfigManager.getConfig().getString("Properties.Chat.Colors.EarthSub"));
    }
    
    public static Block getTargetEarthBlock(final Player player, final int range) {
        return player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), range);
    }
    
    public static Map<Integer, Information> getTempAirLocations() {
        return EarthAbility.TEMP_AIR_LOCATIONS;
    }
    
    public static boolean isEarthbendable(final Player player, final String abilityName, final Block block) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && isEarthbendable(block, true, true, true) && !EarthAbility.PREVENT_EARTHBENDING.contains(block) && !GeneralMethods.isRegionProtectedFromBuild(player, abilityName, block.getLocation()) && (!ElementalAbility.isMetal(block) || bPlayer.canMetalbend()) && (!ElementalAbility.isSand(block) || bPlayer.canSandbend()) && (!ElementalAbility.isLava(block) || bPlayer.canLavabend());
    }
    
    public static boolean isEarthRevertOn() {
        return CoreAbility.getConfig().getBoolean("Properties.Earth.RevertEarthbending");
    }
    
    public static boolean isLavabendable(final Player player, final Block block) {
        final byte full = 0;
        return ElementalAbility.isLava(block) && block.getData() == 0;
    }
    
    public static boolean isMetalbendable(final Player player, final Block block) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return (bPlayer == null) ? null : Boolean.valueOf(ElementalAbility.isMetal(block) && bPlayer.canMetalbend());
    }
    
    public static boolean isMetalbendable(final Player player, final MaterialData materialData) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return (bPlayer == null) ? null : Boolean.valueOf(ElementalAbility.isMetal(materialData) && bPlayer.canMetalbend());
    }
    
    public static boolean isSandbendable(final Player player, final Block block) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return (bPlayer == null) ? null : Boolean.valueOf(ElementalAbility.isSand(block) && bPlayer.canSandbend());
    }
    
    public static void moveEarthBlock(final Block source, final Block target) {
        Information info;
        if (EarthAbility.MOVED_EARTH.containsKey(source)) {
            info = EarthAbility.MOVED_EARTH.get(source);
            EarthAbility.MOVED_EARTH.remove(source);
        }
        else {
            info = new Information();
            info.setBlock(source);
            info.setTime(System.currentTimeMillis());
            info.setState(source.getState());
        }
        info.setTime(System.currentTimeMillis());
        EarthAbility.MOVED_EARTH.put(target, info);
        if (info.getState().getType() == Material.SAND) {
            if (info.getState().getRawData() == 1) {
                target.setType(Material.RED_SANDSTONE);
            }
            else {
                target.setType(Material.SANDSTONE);
            }
        }
        else if (info.getState().getType() == Material.GRAVEL) {
            target.setType(Material.STONE);
        }
        else {
            target.setType(info.getState().getType());
        }
        source.setType(Material.AIR);
    }
    
    public static void playEarthbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Earth.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Earth.EarthSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Earth.EarthSound.Pitch");
            Sound sound = Sound.ENTITY_GHAST_SHOOT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Earth.EarthSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Earth.EarthSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playMetalbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Earth.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Earth.MetalSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Earth.MetalSound.Pitch");
            Sound sound = Sound.ENTITY_IRON_GOLEM_HURT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Earth.MetalSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Earth.MetalSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playSandbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Earth.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Earth.SandSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Earth.SandSound.Pitch");
            Sound sound = Sound.BLOCK_SAND_BREAK;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Earth.SandSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Earth.SandSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void playLavabendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Earth.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Earth.LavaSound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Earth.LavaSound.Pitch");
            Sound sound = Sound.BLOCK_LAVA_AMBIENT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Earth.LavaSound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Earth.LavaSound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    public static void removeAllEarthbendedBlocks() {
        for (final Block block : EarthAbility.MOVED_EARTH.keySet()) {
            revertBlock(block);
        }
        for (final Integer i : EarthAbility.TEMP_AIR_LOCATIONS.keySet()) {
            revertAirBlock(i, true);
        }
    }
    
    public static void removeRevertIndex(final Block block) {
        if (EarthAbility.MOVED_EARTH.containsKey(block)) {
            final Information info = EarthAbility.MOVED_EARTH.get(block);
            if (block.getType() == Material.SANDSTONE && info.getType() == Material.SAND) {
                block.setType(Material.SAND);
            }
            if (RaiseEarth.blockInAllAffectedBlocks(block)) {
                revertBlock(block);
            }
            EarthAbility.MOVED_EARTH.remove(block);
        }
    }
    
    public static void revertAirBlock(final int i) {
        revertAirBlock(i, false);
    }
    
    public static void revertAirBlock(final int i, final boolean force) {
        if (!EarthAbility.TEMP_AIR_LOCATIONS.containsKey(i)) {
            return;
        }
        final Information info = EarthAbility.TEMP_AIR_LOCATIONS.get(i);
        final Block block = info.getState().getBlock();
        if (block.getType() != Material.AIR && !block.isLiquid()) {
            if (force || !EarthAbility.MOVED_EARTH.containsKey(block)) {
                EarthAbility.TEMP_AIR_LOCATIONS.remove(i);
            }
            else {
                info.setTime(info.getTime() + 10000L);
            }
            return;
        }
        info.getState().update(true);
        EarthAbility.TEMP_AIR_LOCATIONS.remove(i);
    }
    
    public static boolean revertBlock(final Block block) {
        final byte full = 0;
        if (!isEarthRevertOn()) {
            EarthAbility.MOVED_EARTH.remove(block);
            return false;
        }
        if (EarthAbility.MOVED_EARTH.containsKey(block)) {
            final Information info = EarthAbility.MOVED_EARTH.get(block);
            final Block sourceblock = info.getState().getBlock();
            if (info.getState().getType() == Material.AIR) {
                EarthAbility.MOVED_EARTH.remove(block);
                return true;
            }
            if (block.equals(sourceblock)) {
                info.getState().update(true);
                if (RaiseEarth.blockInAllAffectedBlocks(sourceblock)) {
                    revertBlock(sourceblock);
                }
                if (RaiseEarth.blockInAllAffectedBlocks(block)) {
                    revertBlock(block);
                }
                EarthAbility.MOVED_EARTH.remove(block);
                return true;
            }
            if (EarthAbility.MOVED_EARTH.containsKey(sourceblock)) {
                addTempAirBlock(block);
                EarthAbility.MOVED_EARTH.remove(block);
                return true;
            }
            if (sourceblock.getType() == Material.AIR || sourceblock.isLiquid()) {
                info.getState().update(true);
            }
            if (GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.WATER);
            }
            else {
                block.setType(Material.AIR);
            }
            if (RaiseEarth.blockInAllAffectedBlocks(sourceblock)) {
                revertBlock(sourceblock);
            }
            if (RaiseEarth.blockInAllAffectedBlocks(block)) {
                revertBlock(block);
            }
            EarthAbility.MOVED_EARTH.remove(block);
        }
        return true;
    }
    
    public static void stopBending() {
        DensityShift.removeAll();
        if (isEarthRevertOn()) {
            removeAllEarthbendedBlocks();
        }
    }
    
    public int getEarthbendableBlocksLength(final Block block, Vector direction, final int maxlength) {
        final Location location = block.getLocation();
        direction = direction.normalize();
        for (int i = 0; i <= maxlength; ++i) {
            final double j = i;
            if (!this.isEarthbendable(location.clone().add(direction.clone().multiply(j)).getBlock())) {
                return i;
            }
        }
        return maxlength;
    }
    
    public Block getEarthSourceBlock(final double range) {
        return getEarthSourceBlock(this.player, this.getName(), range);
    }
    
    @Override
    public Element getElement() {
        return Element.EARTH;
    }
    
    public Block getTargetEarthBlock(final int range) {
        return getTargetEarthBlock(this.player, range);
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
            final ParticleEffect.ParticleData particleData = new ParticleEffect.BlockData(Material.DIRT);
            ParticleEffect.BLOCK_CRACK.display(particleData, 1.0f, 1.0f, 1.0f, 0.1f, 10, collision.getLocationFirst(), 50.0);
        }
    }
    
    public boolean isEarthbendable(final Block block) {
        return isEarthbendable(this.player, this.getName(), block);
    }
    
    public boolean isLavabendable(final Block block) {
        return isLavabendable(this.player, block);
    }
    
    public boolean isMetalbendable(final Block block) {
        return isMetalbendable(this.player, block);
    }
    
    public boolean isMetalbendable(final MaterialData materialData) {
        return isMetalbendable(this.player, materialData);
    }
    
    public boolean isSandbendable(final Block block) {
        return isSandbendable(this.player, block);
    }
    
    public void moveEarth(final Block block, final Vector direction, final int chainlength) {
        this.moveEarth(block, direction, chainlength, true);
    }
    
    public boolean moveEarth(Block block, final Vector direction, final int chainlength, final boolean throwplayer) {
        if (!this.isEarthbendable(block) || GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            return false;
        }
        boolean up = false;
        boolean down = false;
        final Vector norm = direction.clone().normalize();
        if (norm.dot(new Vector(0, 1, 0)) == 1.0) {
            up = true;
        }
        else if (norm.dot(new Vector(0, -1, 0)) == 1.0) {
            down = true;
        }
        final Vector negnorm = norm.clone().multiply(-1);
        final Location location = block.getLocation();
        final ArrayList<Block> blocks = new ArrayList<Block>();
        for (double j = -2.0; j <= chainlength; ++j) {
            final Block checkblock = location.clone().add(negnorm.clone().multiply(j)).getBlock();
            if (!EarthAbility.PREVENT_PHYSICS.contains(checkblock)) {
                blocks.add(checkblock);
                EarthAbility.PREVENT_PHYSICS.add(checkblock);
            }
        }
        Block affectedblock = location.clone().add(norm).getBlock();
        if (DensityShift.isPassiveSand(block)) {
            DensityShift.revertSand(block);
        }
        if (affectedblock == null) {
            return false;
        }
        if (this.isTransparent(affectedblock)) {
            if (throwplayer) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(affectedblock.getLocation(), 1.75)) {
                    if (entity instanceof final LivingEntity lentity) {
                        if (lentity.getEyeLocation().getBlockX() != affectedblock.getX() || lentity.getEyeLocation().getBlockZ() != affectedblock.getZ() || entity instanceof FallingBlock) {
                            continue;
                        }
                        entity.setVelocity(norm.clone().multiply(0.75));
                    }
                    else {
                        if (entity.getLocation().getBlockX() != affectedblock.getX() || entity.getLocation().getBlockZ() != affectedblock.getZ() || entity instanceof FallingBlock) {
                            continue;
                        }
                        entity.setVelocity(norm.clone().multiply(0.75));
                    }
                }
            }
            if (up) {
                final Block topblock = affectedblock.getRelative(BlockFace.UP);
                if (topblock.getType() != Material.AIR) {
                    GeneralMethods.breakBlock(affectedblock);
                }
                else if (!affectedblock.isLiquid() && affectedblock.getType() != Material.AIR) {
                    moveEarthBlock(affectedblock, topblock);
                }
            }
            else {
                GeneralMethods.breakBlock(affectedblock);
            }
            moveEarthBlock(block, affectedblock);
            playEarthbendingSound(block.getLocation());
            double i = 1.0;
            while (i < chainlength) {
                affectedblock = location.clone().add(negnorm.getX() * i, negnorm.getY() * i, negnorm.getZ() * i).getBlock();
                if (!this.isEarthbendable(affectedblock)) {
                    if (down && this.isTransparent(affectedblock) && !affectedblock.isLiquid() && affectedblock.getType() != Material.AIR) {
                        moveEarthBlock(affectedblock, block);
                        break;
                    }
                    break;
                }
                else {
                    if (DensityShift.isPassiveSand(affectedblock)) {
                        DensityShift.revertSand(affectedblock);
                    }
                    if (block == null) {
                        for (final Block checkblock2 : blocks) {
                            EarthAbility.PREVENT_PHYSICS.remove(checkblock2);
                        }
                        return false;
                    }
                    moveEarthBlock(affectedblock, block);
                    block = affectedblock;
                    ++i;
                }
            }
            final int k = chainlength;
            affectedblock = location.clone().add(negnorm.getX() * k, negnorm.getY() * k, negnorm.getZ() * k).getBlock();
            if (!this.isEarthbendable(affectedblock) && down && this.isTransparent(affectedblock) && !affectedblock.isLiquid()) {
                moveEarthBlock(affectedblock, block);
            }
            for (final Block checkblock : blocks) {
                EarthAbility.PREVENT_PHYSICS.remove(checkblock);
            }
            return true;
        }
        final Iterator<Block> iterator4 = blocks.iterator();
        while (iterator4.hasNext()) {
            final Block checkblock = iterator4.next();
            EarthAbility.PREVENT_PHYSICS.remove(checkblock);
        }
        return false;
    }
    
    public void moveEarth(final Location location, final Vector direction, final int chainlength) {
        this.moveEarth(location, direction, chainlength, true);
    }
    
    public void moveEarth(final Location location, final Vector direction, final int chainlength, final boolean throwplayer) {
        this.moveEarth(location.getBlock(), direction, chainlength, throwplayer);
    }
    
    static {
        PREVENT_EARTHBENDING = (Set)FastSet.objects.create();
        MOVED_EARTH = new ConcurrentHashMap<Block, Information>();
        TEMP_AIR_LOCATIONS = new ConcurrentHashMap<Integer, Information>();
        PREVENT_PHYSICS = (List)FastList.objects.create();
    }
}
