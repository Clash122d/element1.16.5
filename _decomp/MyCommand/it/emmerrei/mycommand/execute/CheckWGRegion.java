// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import java.util.Iterator;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import org.bukkit.Location;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.logging.Logger;

public class CheckWGRegion
{
    static Logger log;
    
    static {
        CheckWGRegion.log = Logger.getLogger("Minecraft");
    }
    
    public static WorldGuardPlugin getWorldGuard() {
        final Plugin plugin = Main.instance.getServer().getPluginManager().getPlugin("WorldGuard");
        if (plugin == null || !(plugin instanceof WorldGuardPlugin)) {
            CheckWGRegion.log.severe("[MyCmd] WorldGuard Plugin not found!");
            return null;
        }
        return (WorldGuardPlugin)plugin;
    }
    
    public static boolean isInaBlockedRegion(final List<String> RegionsName, final Player player, String CmdError) {
        if (getWorldGuard() == null) {
            return false;
        }
        final String CurrentRegion = GetRegionName(player);
        if (RegionsName.contains(CurrentRegion)) {
            if (CmdError != null) {
                CmdError = ReplaceVariables.Replace(player, CmdError, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(CmdError);
            }
            else {
                player.sendMessage("§cThis command is not accessible from this region!");
            }
            return false;
        }
        return true;
    }
    
    public static boolean isInAllowedRegion(final List<String> RegionsName, final Player player, String CmdError) {
        if (getWorldGuard() == null) {
            return false;
        }
        final String CurrentRegion = GetRegionName(player);
        if (!RegionsName.contains(CurrentRegion)) {
            if (CmdError != null) {
                CmdError = ReplaceVariables.Replace(player, CmdError, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(CmdError);
            }
            else {
                player.sendMessage("§cThis command is not accessible from this region!");
            }
            return false;
        }
        return true;
    }
    
    public static String GetRegionName(final Player player) {
        final Location loc = player.getLocation();
        final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        final RegionQuery query = container.createQuery();
        final ApplicableRegionSet set = query.getApplicableRegions(BukkitAdapter.adapt(loc));
        final Iterator iterator = set.iterator();
        if (iterator.hasNext()) {
            final ProtectedRegion region = (ProtectedRegion)iterator.next();
            return region.getId();
        }
        return "__global__";
    }
    
    public static boolean isOwner(final Player player) {
        final Location loc = player.getLocation();
        final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        final RegionQuery query = container.createQuery();
        final ApplicableRegionSet set = query.getApplicableRegions(BukkitAdapter.adapt(loc));
        for (final ProtectedRegion region : set) {
            if (region.getOwners().contains(player.getUniqueId())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isMember(final Player player) {
        final Location loc = player.getLocation();
        final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        final RegionQuery query = container.createQuery();
        final ApplicableRegionSet set = query.getApplicableRegions(BukkitAdapter.adapt(loc));
        for (final ProtectedRegion region : set) {
            if (region.getMembers().contains(player.getUniqueId())) {
                return true;
            }
        }
        return false;
    }
}
