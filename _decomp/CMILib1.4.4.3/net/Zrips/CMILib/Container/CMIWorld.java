// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import net.Zrips.CMILib.Version.Version;
import org.bukkit.Location;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import java.util.Iterator;
import java.util.List;
import net.Zrips.CMILib.CMILib;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.World;
import java.util.HashMap;

public class CMIWorld
{
    static HashMap<String, String> worldNames;
    
    public static void onDisable() {
        CMIWorld.worldNames.clear();
    }
    
    public static String getWorldNameFormatted(final World world) {
        if (world == null || world.getName() == null) {
            return "Unknown";
        }
        final String name = CMIWorld.worldNames.get(world.getName());
        return (name != null) ? name : world.getName();
    }
    
    public static void initialize() {
        List<String> worlds = new ArrayList<String>();
        for (final World one : Bukkit.getWorlds()) {
            worlds.add(one.getName() + "-&2" + CMIText.everyFirstToUpperCase(one.getName().replace("_", " ")));
        }
        final ConfigReader locale = CMILib.getInstance().getConfigManager().getLocaleConfig();
        worlds = locale.get("Location.WorldNames", worlds);
        CMIWorld.worldNames.clear();
        for (String one2 : worlds) {
            if (one2.endsWith(" ")) {
                one2 = one2.substring(0, one2.length() - 1);
            }
            final String[] wsplit = one2.split("-", 2);
            if (wsplit.length == 1) {
                continue;
            }
            CMIWorld.worldNames.put(wsplit[0], wsplit[1]);
        }
        if (CMIWorld.worldNames.isEmpty()) {
            CMIWorld.worldNames.put("--NothingFound--", "--NothingFound--");
        }
    }
    
    public static boolean insideWorldBorder(final Location loc) {
        try {
            final Location center = loc.getWorld().getWorldBorder().getCenter();
            final double size = loc.getWorld().getWorldBorder().getSize() / 2.0;
            final double minX = center.getX() - size;
            final double maxX = center.getX() + size;
            final double minZ = center.getZ() - size;
            final double maxZ = center.getZ() + size;
            return loc.getX() >= minX && loc.getX() < maxX && loc.getZ() >= minZ && loc.getZ() < maxZ;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return true;
        }
    }
    
    public static int getMinHeight(final World world) {
        if (Version.isCurrentEqualOrLower(Version.v1_16_R3)) {
            return 0;
        }
        return world.getMinHeight();
    }
    
    public static int getMaxHeight(final World world) {
        if (world == null) {
            return 256;
        }
        if (world.getEnvironment() == null) {
            return 256;
        }
        try {
            switch (world.getEnvironment()) {
                case NETHER: {
                    return 128;
                }
                case NORMAL:
                case THE_END: {
                    if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                        return world.getMaxHeight();
                    }
                    return 256;
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return 256;
    }
    
    public static World getWorld(String name) {
        final World w = Bukkit.getWorld(name);
        if (w != null) {
            return w;
        }
        name = name.replaceAll("[_|.|-]", "");
        for (final World one : Bukkit.getWorlds()) {
            final String n = one.getName().replaceAll("[_|.|-]", "");
            if (n.equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
    
    static {
        CMIWorld.worldNames = new HashMap<String, String>();
    }
}
