// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.util.List;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import java.util.HashMap;
import java.util.logging.Logger;

public class CustomRegion
{
    static Logger log;
    public static HashMap<String, Cuboid> mycmdRegions;
    
    static {
        CustomRegion.log = Logger.getLogger("Minecraft");
        CustomRegion.mycmdRegions = new HashMap<String, Cuboid>();
    }
    
    public static void loadRegionsFromDb() {
        CustomRegion.mycmdRegions.clear();
        int count = 0;
        if (Main.instance.othersdb.isSet("region")) {
            final String[] Stored_Regions = Main.instance.othersdb.getConfigurationSection("region").getKeys(false).toArray(new String[0]);
            String[] array;
            for (int length = (array = Stored_Regions).length, i = 0; i < length; ++i) {
                final String region_name = array[i];
                final String region_loc = Main.instance.othersdb.getString("region." + region_name);
                if (region_loc.split(":").length > 6) {
                    final String world_name = region_loc.split(":")[0];
                    final int lx1 = Integer.valueOf(region_loc.split(":")[1]);
                    final int ly1 = Integer.valueOf(region_loc.split(":")[2]);
                    final int lz1 = Integer.valueOf(region_loc.split(":")[3]);
                    final int lx2 = Integer.valueOf(region_loc.split(":")[4]);
                    final int ly2 = Integer.valueOf(region_loc.split(":")[5]);
                    final int lz2 = Integer.valueOf(region_loc.split(":")[6]);
                    CustomRegion.mycmdRegions.put(region_name, new Cuboid(new Location(Bukkit.getWorld(world_name), (double)lx1, (double)ly1, (double)lz1), new Location(Bukkit.getWorld(world_name), (double)lx2, (double)ly2, (double)lz2)));
                    ++count;
                }
                else {
                    CustomRegion.log.info("| Can't load the region " + region_name + ". Update it!");
                }
            }
        }
        if (count > 0) {
            CustomRegion.log.info("| " + count + " mycmd regions loaded.");
        }
    }
    
    public static String findRegionName(final Player player) {
        String matched_regions = "";
        boolean first = true;
        for (final String region_name : CustomRegion.mycmdRegions.keySet()) {
            if (isInside(player, region_name)) {
                if (first) {
                    matched_regions = region_name;
                    first = false;
                }
                else {
                    matched_regions = String.valueOf(matched_regions) + ", " + region_name;
                }
            }
        }
        if (matched_regions.equalsIgnoreCase("")) {
            return "NoRegion";
        }
        return matched_regions;
    }
    
    public static boolean isInside(final Player player, final String RegionName) {
        return CustomRegion.mycmdRegions.containsKey(RegionName) && CustomRegion.mycmdRegions.get(RegionName).isIn(player);
    }
    
    public static boolean inAllowedRegionFromList(final List<String> RegionsName, final Player player, String CmdError) {
        for (final String allowed_region : RegionsName) {
            if (isInside(player, allowed_region)) {
                return true;
            }
        }
        if (CmdError != null) {
            CmdError = ReplaceVariables.Replace(player, CmdError, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            player.sendMessage(CmdError);
        }
        else {
            player.sendMessage("§cThis command is not accessible from this region!");
        }
        return false;
    }
}
