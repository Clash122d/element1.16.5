// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import com.onarandombox.MultiverseCore.api.MVDestination;
import java.util.logging.Level;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.List;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.entity.Player;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.pneumaticraft.commandhandler.multiverse.PermissionsInterface;

public class MVPermissions implements PermissionsInterface
{
    private MultiverseCore plugin;
    private MVWorldManager worldMgr;
    
    public MVPermissions(final MultiverseCore plugin) {
        this.plugin = plugin;
        this.worldMgr = plugin.getMVWorldManager();
    }
    
    public boolean canIgnoreGameModeRestriction(final Player p, final MultiverseWorld w) {
        return p.hasPermission("mv.bypass.gamemode." + w.getName());
    }
    
    public boolean canTravelFromWorld(final Player p, final MultiverseWorld w) {
        final List<String> blackList = w.getWorldBlacklist();
        boolean returnValue = true;
        for (final String s : blackList) {
            if (s.equalsIgnoreCase(p.getWorld().getName())) {
                returnValue = false;
                break;
            }
        }
        return returnValue;
    }
    
    public boolean canTravelFromLocation(final CommandSender sender, final Location location) {
        if (location == null) {
            return false;
        }
        if (!(sender instanceof Player)) {
            return true;
        }
        final Player teleporter = (Player)sender;
        return this.worldMgr.isMVWorld(location.getWorld().getName()) && this.canTravelFromWorld(teleporter, this.worldMgr.getMVWorld(location.getWorld().getName()));
    }
    
    public boolean canEnterWorld(final Player p, final MultiverseWorld w) {
        if (!this.plugin.getMVConfig().getEnforceAccess()) {
            this.plugin.log(Level.FINEST, "EnforceAccess is OFF. Player was allowed in " + w.getAlias());
            return true;
        }
        return this.hasPermission((CommandSender)p, "multiverse.access." + w.getName(), false);
    }
    
    private boolean canEnterLocation(final Player p, final Location l) {
        if (l == null) {
            return false;
        }
        final String worldName = l.getWorld().getName();
        return this.plugin.getMVWorldManager().isMVWorld(worldName) && this.hasPermission((CommandSender)p, "multiverse.access." + worldName, false);
    }
    
    public boolean canEnterDestination(final CommandSender sender, final MVDestination d) {
        if (!(sender instanceof Player)) {
            return true;
        }
        final Player p = (Player)sender;
        if (d == null || d.getLocation((Entity)p) == null) {
            return false;
        }
        final String worldName = d.getLocation((Entity)p).getWorld().getName();
        return this.worldMgr.isMVWorld(worldName) && this.canEnterLocation(p, d.getLocation((Entity)p)) && this.hasPermission((CommandSender)p, d.getRequiredPermission(), false);
    }
    
    public void tellMeWhyICantDoThis(final CommandSender asker, final CommandSender playerInQuestion, final MVDestination d) {
        boolean cango = true;
        if (!(playerInQuestion instanceof Player)) {
            asker.sendMessage(String.format("The console can do %severything%s.", ChatColor.RED, ChatColor.WHITE));
            return;
        }
        final Player p = (Player)playerInQuestion;
        if (d == null) {
            asker.sendMessage(String.format("The provided Destination is %sNULL%s, and therefore %sINVALID%s.", ChatColor.RED, ChatColor.WHITE, ChatColor.RED, ChatColor.WHITE));
            cango = false;
        }
        if (d.getLocation((Entity)p) == null) {
            asker.sendMessage(String.format("The player will spawn at an %sindeterminate location%s. Talk to the MV Devs if you see this", ChatColor.RED, ChatColor.WHITE));
            cango = false;
        }
        final String worldName = d.getLocation((Entity)p).getWorld().getName();
        if (!this.worldMgr.isMVWorld(worldName)) {
            asker.sendMessage(String.format("The destination resides in a world(%s%s%s) that is not managed by Multiverse.", ChatColor.AQUA, worldName, ChatColor.WHITE));
            asker.sendMessage(String.format("Type %s/mv import ?%s to see the import command's help page.", ChatColor.DARK_AQUA, ChatColor.WHITE));
            cango = false;
        }
        if (!this.hasPermission((CommandSender)p, "multiverse.access." + worldName, false)) {
            asker.sendMessage(String.format("The player (%s%s%s) does not have the required world entry permission (%s%s%s) to go to the destination (%s%s%s).", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, "multiverse.access." + worldName, ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            cango = false;
        }
        if (!this.hasPermission((CommandSender)p, d.getRequiredPermission(), false)) {
            asker.sendMessage(String.format("The player (%s%s%s) does not have the required entry permission (%s%s%s) to go to the destination (%s%s%s).", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, d.getRequiredPermission(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            cango = false;
        }
        if (cango) {
            asker.sendMessage(String.format("The player (%s%s%s) CAN go to the destination (%s%s%s).", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            if (!this.hasPermission((CommandSender)p, "multiverse.teleport.self." + d.getIdentifier(), false)) {
                asker.sendMessage(String.format("The player (%s%s%s) does not have the required teleport permission (%s%s%s) to use %s/mvtp %s%s.", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, "multiverse.teleport.self." + d.getIdentifier(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            }
            else {
                asker.sendMessage(String.format("The player (%s%s%s) has the required teleport permission (%s%s%s) to use %s/mvtp %s%s.", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, "multiverse.teleport.self." + d.getIdentifier(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            }
            if (!this.hasPermission((CommandSender)p, "multiverse.teleport.other." + d.getIdentifier(), false)) {
                asker.sendMessage(String.format("The player (%s%s%s) does not have the required teleport permission (%s%s%s) to send others to %s%s%s via mvtp.", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, "multiverse.teleport.other." + d.getIdentifier(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            }
            else {
                asker.sendMessage(String.format("The player (%s%s%s) has required teleport permission (%s%s%s) to send others to %s%s%s via mvtp.", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.GREEN, "multiverse.teleport.other." + d.getIdentifier(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
            }
            return;
        }
        asker.sendMessage(String.format("The player (%s%s%s) cannot access the destination %s%s%s. Therefore they can't use mvtp at all for this.", ChatColor.AQUA, p.getDisplayName(), ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE));
    }
    
    @Override
    public boolean hasPermission(final CommandSender sender, final String node, final boolean isOpRequired) {
        return !(sender instanceof Player) || (node != null && (node.equals("") || this.checkActualPermission(sender, node)));
    }
    
    private boolean checkActualPermission(final CommandSender sender, final String node) {
        final Player player = (Player)sender;
        final boolean hasPermission = sender.hasPermission(node);
        if (!sender.isPermissionSet(node)) {
            this.plugin.log(Level.FINER, String.format("The node [%s%s%s] was %sNOT%s set for [%s%s%s].", ChatColor.RED, node, ChatColor.WHITE, ChatColor.RED, ChatColor.WHITE, ChatColor.AQUA, player.getDisplayName(), ChatColor.WHITE));
        }
        if (hasPermission) {
            this.plugin.log(Level.FINER, "Checking to see if player [" + player.getName() + "] has permission [" + node + "]... YES");
        }
        else {
            this.plugin.log(Level.FINER, "Checking to see if player [" + player.getName() + "] has permission [" + node + "]... NO");
        }
        return hasPermission;
    }
    
    private boolean hasAnyParentPermission(final CommandSender sender, final String node) {
        final String parentPerm = pullOneLevelOff(node);
        return parentPerm != null && (this.checkActualPermission(sender, String.valueOf(parentPerm) + ".*") || this.hasAnyParentPermission(sender, parentPerm));
    }
    
    private static String pullOneLevelOff(final String node) {
        if (node == null) {
            return null;
        }
        final int index = node.lastIndexOf(".");
        if (index > 0) {
            return node.substring(0, index);
        }
        return null;
    }
    
    public String getType() {
        return "Bukkit Permissions (SuperPerms)";
    }
    
    @Override
    public boolean hasAnyPermission(final CommandSender sender, final List<String> nodes, final boolean isOpRequired) {
        for (final String node : nodes) {
            if (this.hasPermission(sender, node, isOpRequired)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean hasAllPermission(final CommandSender sender, final List<String> nodes, final boolean isOpRequired) {
        for (final String node : nodes) {
            if (!this.hasPermission(sender, node, isOpRequired)) {
                return false;
            }
        }
        return true;
    }
    
    public Permission addPermission(final String string, final PermissionDefault defaultValue) {
        if (this.plugin.getServer().getPluginManager().getPermission(string) == null) {
            final Permission permission = new Permission(string, defaultValue);
            this.plugin.getServer().getPluginManager().addPermission(permission);
            this.addToParentPerms(string);
        }
        return this.plugin.getServer().getPluginManager().getPermission(string);
    }
    
    private void addToParentPerms(final String permString) {
        final String permStringChopped = permString.replace(".*", "");
        final String[] seperated = permStringChopped.split("\\.");
        final String parentPermString = getParentPerm(seperated);
        if (parentPermString == null) {
            this.addToRootPermission("*", permStringChopped);
            this.addToRootPermission("*.*", permStringChopped);
            return;
        }
        Permission parentPermission = this.plugin.getServer().getPluginManager().getPermission(parentPermString);
        if (parentPermission == null) {
            parentPermission = new Permission(parentPermString);
            this.plugin.getServer().getPluginManager().addPermission(parentPermission);
            this.addToParentPerms(parentPermString);
        }
        Permission actualPermission = this.plugin.getServer().getPluginManager().getPermission(permString);
        if (actualPermission == null) {
            actualPermission = new Permission(permString);
            this.plugin.getServer().getPluginManager().addPermission(actualPermission);
        }
        if (!parentPermission.getChildren().containsKey(permString)) {
            parentPermission.getChildren().put(actualPermission.getName(), true);
            this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(parentPermission);
        }
    }
    
    private void addToRootPermission(final String rootPerm, final String permStringChopped) {
        Permission rootPermission = this.plugin.getServer().getPluginManager().getPermission(rootPerm);
        if (rootPermission == null) {
            rootPermission = new Permission(rootPerm);
            this.plugin.getServer().getPluginManager().addPermission(rootPermission);
        }
        rootPermission.getChildren().put(String.valueOf(permStringChopped) + ".*", true);
        this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(rootPermission);
    }
    
    private static String getParentPerm(final String[] seperated) {
        if (seperated.length == 1) {
            return null;
        }
        String returnString = "";
        for (int i = 0; i < seperated.length - 1; ++i) {
            returnString = String.valueOf(returnString) + seperated[i] + ".";
        }
        return String.valueOf(returnString) + "*";
    }
}
