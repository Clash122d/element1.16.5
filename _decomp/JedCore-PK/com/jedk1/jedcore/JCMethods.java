// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore;

import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import com.jedk1.jedcore.util.CooldownEnforcer;
import com.jedk1.jedcore.util.FireTick;
import com.jedk1.jedcore.util.TempFallingBlock;
import com.jedk1.jedcore.util.UpdateChecker;
import org.bukkit.plugin.java.JavaPlugin;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Arrays;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Effect;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Set;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.World;
import java.util.Iterator;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.List;
import org.bukkit.Material;

public class JCMethods
{
    static Material[] unbreakables;
    private static List<String> worlds;
    private static List<String> combos;
    private static byte full;
    
    public static List<String> getDisabledWorlds() {
        return JCMethods.worlds;
    }
    
    public static void registerDisabledWorlds() {
        JCMethods.worlds.clear();
        final List<String> registeredworlds = ProjectKorra.plugin.getConfig().getStringList("Properties.DisabledWorlds");
        if (registeredworlds != null && !registeredworlds.isEmpty()) {
            for (final String s : registeredworlds) {
                JCMethods.worlds.add(s);
            }
        }
    }
    
    public static boolean isDisabledWorld(final World world) {
        return getDisabledWorlds().contains(world.getName());
    }
    
    public static List<String> getCombos() {
        return JCMethods.combos;
    }
    
    public static void registerCombos() {
        JCMethods.combos.clear();
        for (final String s : ComboManager.getComboAbilities().keySet()) {
            JCMethods.combos.add(s);
        }
    }
    
    public static List<Location> getLinePoints(final Location startLoc, final Location endLoc, final int points) {
        final List<Location> locations = new ArrayList<Location>();
        final Location diff = endLoc.subtract(startLoc);
        final double diffX = diff.getX() / points;
        final double diffY = diff.getY() / points;
        final double diffZ = diff.getZ() / points;
        final Location loc = startLoc;
        for (int i = 0; i < points; ++i) {
            loc.add(new Location(startLoc.getWorld(), diffX, diffY, diffZ));
            locations.add(loc.clone());
        }
        return locations;
    }
    
    public static List<Location> getCirclePoints(final Location location, final int points, final double size) {
        return getCirclePoints(location, points, size, 0.0);
    }
    
    public static List<Location> getCirclePoints(final Location location, final int points, final double size, final double startangle) {
        final List<Location> locations = new ArrayList<Location>();
        for (int i = 0; i < 360; i += 360 / points) {
            final double angle = i * 3.141592653589793 / 180.0;
            final double x = size * Math.cos(angle + startangle);
            final double z = size * Math.sin(angle + startangle);
            final Location loc = location.clone();
            loc.add(x, 0.0, z);
            locations.add(loc);
        }
        return locations;
    }
    
    public static List<Location> getVerticalCirclePoints(final Location location, final int points, final double size, final float yawOffset) {
        final List<Location> locations = new ArrayList<Location>();
        final Location fakeLoc = location.clone();
        fakeLoc.setPitch(0.0f);
        fakeLoc.setYaw(yawOffset);
        final Vector direction = fakeLoc.getDirection();
        for (double j = -180.0; j <= 180.0; j += points) {
            final Location tempLoc = fakeLoc.clone();
            final Vector newDir = direction.clone().multiply(size * Math.cos(Math.toRadians(j)));
            tempLoc.add(newDir);
            tempLoc.setY(tempLoc.getY() + size + size * Math.sin(Math.toRadians(j)));
            locations.add(tempLoc.clone());
        }
        return locations;
    }
    
    public static boolean removeItemFromInventory(final Player player, final Material material, final int amount) {
        for (final ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.getType() == material) {
                if (item.getAmount() == amount) {
                    final Map<Integer, ? extends ItemStack> remaining = player.getInventory().removeItem(new ItemStack[] { item });
                    if (!remaining.isEmpty()) {
                        final ItemStack offhand = player.getInventory().getItemInOffHand();
                        if (offhand != null && offhand.getType() == material && offhand.getAmount() == amount) {
                            player.getInventory().setItemInOffHand((ItemStack)null);
                        }
                    }
                }
                else if (item.getAmount() > amount) {
                    item.setAmount(item.getAmount() - amount);
                }
                return true;
            }
        }
        return false;
    }
    
    public static List<Location> getSpiralPoints(final Location location, final int points, final int spiralCount, final int startAngle, final double startSize, final double finalSize, final boolean noClip) {
        return getSpiralPoints(location, points, spiralCount, 0.0, startAngle, startSize, finalSize, noClip);
    }
    
    public static List<Location> getSpiralPoints(final Location location, int points, final int spiralCount, final double height, final int startAngle, final double startSize, final double finalSize, final boolean noClip) {
        final List<Location> locations = new ArrayList<Location>();
        points /= spiralCount;
        final double sizeIncr = (finalSize - startSize) / points / spiralCount;
        double hightIncr = height / points / spiralCount;
        double size = startSize;
        for (int i = 0; i < spiralCount; ++i) {
            for (int j = 0; j < 360; j += 360 / points) {
                hightIncr += height / points / spiralCount;
                size += sizeIncr;
                final double angle = j * 3.141592653589793 / 180.0;
                final double x = size * Math.cos(angle + startAngle);
                final double z = size * Math.sin(angle + startAngle);
                final Location loc = location.clone();
                loc.add(x, hightIncr, z);
                if (!noClip && loc.getBlock().getType().equals((Object)Material.AIR)) {
                    locations.add(loc);
                }
                else if (noClip) {
                    locations.add(loc);
                }
            }
        }
        return locations;
    }
    
    public static void extinguishBlocks(final Player player, final String ability, final int range, final int radius, final boolean fire, final boolean lava) {
        for (final Block block : GeneralMethods.getBlocksAroundPoint(player.getTargetBlock((Set)null, range).getLocation(), 2.0)) {
            final Material mat = block.getType();
            if (mat != Material.FIRE && mat != Material.LAVA && mat != Material.LAVA) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(player, ability, block.getLocation())) {
                continue;
            }
            if (block.getType() == Material.FIRE && fire) {
                block.setType(Material.AIR);
                block.getWorld().playEffect(block.getLocation(), Effect.EXTINGUISH, 0);
            }
            else if (block.getType() == Material.LAVA && lava) {
                block.setType(Material.OBSIDIAN);
                block.getWorld().playEffect(block.getLocation(), Effect.EXTINGUISH, 0);
            }
            else {
                if (block.getType() != Material.LAVA) {
                    continue;
                }
                if (!lava) {
                    continue;
                }
                if (block.getData() == JCMethods.full) {
                    block.setType(Material.OBSIDIAN);
                }
                else {
                    block.setType(Material.COBBLESTONE);
                }
                block.getWorld().playEffect(block.getLocation(), Effect.EXTINGUISH, 0);
            }
        }
    }
    
    public static boolean isAdjacentToThreeOrMoreSources(final Block block, final Material type) {
        if (TempBlockManager.isTempBlock(block)) {
            return false;
        }
        int sources = 0;
        final BlockFace[] faces;
        final BlockFace[] array2;
        final BlockFace[] array = array2 = (faces = new BlockFace[] { BlockFace.EAST, BlockFace.WEST, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.UP, BlockFace.DOWN });
        for (final BlockFace face : array2) {
            final Block blocki = block.getRelative(face);
            if (blocki.getType() == type) {
                ++sources;
            }
        }
        return sources >= 2;
    }
    
    public static boolean isUnbreakable(final Block block) {
        return block.getState() instanceof InventoryHolder || Arrays.asList(JCMethods.unbreakables).contains(block.getType());
    }
    
    public static void reload() {
        JedCore.log.info("JedCore Reloaded.");
        JedCore.plugin.reloadConfig();
        JedCore.logDebug = JedCoreConfig.getConfig((World)null).getBoolean("Properties.LogDebug");
        JedCoreConfig.board.reloadConfig();
        CoreAbility.registerPluginAbilities((JavaPlugin)JedCore.plugin, "com.jedk1.jedcore.ability");
        registerDisabledWorlds();
        registerCombos();
        UpdateChecker.fetch();
        TempFallingBlock.removeAllFallingBlocks();
        JedCore.plugin.initializeCollisions();
        FireTick.loadMethod();
        CooldownEnforcer.onConfigReload();
        if (UpdateChecker.hasUpdate()) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.hasPermission("jedcore.admin.notify") && JedCore.plugin.getConfig().getBoolean("Settings.Updater.Notify")) {
                    player.sendMessage(String.valueOf(ChatColor.DARK_RED) + "JedCore: " + String.valueOf(ChatColor.RED) + "There is an update available for JedCore!");
                }
            }
        }
    }
    
    static {
        JCMethods.worlds = new ArrayList<String>();
        JCMethods.combos = new ArrayList<String>();
        JCMethods.full = 0;
        JCMethods.unbreakables = new Material[] { Material.BEDROCK, Material.BARRIER, Material.NETHER_PORTAL, Material.END_PORTAL, Material.END_PORTAL_FRAME, Material.OBSIDIAN };
    }
}
