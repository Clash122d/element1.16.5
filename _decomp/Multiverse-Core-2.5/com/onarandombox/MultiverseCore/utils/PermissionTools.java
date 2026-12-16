// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.util.logging.Level;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.permissions.Permission;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class PermissionTools
{
    private MultiverseCore plugin;
    
    public PermissionTools(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    public void addToParentPerms(final String permString) {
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
    
    private static String getParentPerm(final String[] separatedPermissionString) {
        if (separatedPermissionString.length == 1) {
            return null;
        }
        String returnString = "";
        for (int i = 0; i < separatedPermissionString.length - 1; ++i) {
            returnString = String.valueOf(returnString) + separatedPermissionString[i] + ".";
        }
        return String.valueOf(returnString) + "*";
    }
    
    public boolean playerHasMoneyToEnter(final MultiverseWorld fromWorld, final MultiverseWorld toWorld, CommandSender teleporter, final Player teleportee, final boolean pay) {
        Player teleporterPlayer;
        if (this.plugin.getMVConfig().getTeleportIntercept()) {
            if (teleporter instanceof ConsoleCommandSender) {
                return true;
            }
            if (teleporter == null) {
                teleporter = (CommandSender)teleportee;
            }
            if (!(teleporter instanceof Player)) {
                return false;
            }
            teleporterPlayer = (Player)teleporter;
        }
        else {
            if (teleporter instanceof Player) {
                teleporterPlayer = (Player)teleporter;
            }
            else {
                teleporterPlayer = null;
            }
            if (teleporterPlayer == null) {
                return true;
            }
        }
        if (toWorld == null) {
            return true;
        }
        if (!toWorld.equals(fromWorld)) {
            final double price = toWorld.getPrice();
            if (price == 0.0) {
                return true;
            }
            if (this.plugin.getMVPerms().hasPermission(teleporter, toWorld.getExemptPermission().getName(), true)) {
                return true;
            }
            final MVEconomist economist = this.plugin.getEconomist();
            final int currency = toWorld.getCurrency();
            final String formattedAmount = economist.formatPrice(price, currency);
            if (!economist.isPlayerWealthyEnough(teleporterPlayer, price, currency)) {
                if (teleportee.equals(teleporter)) {
                    teleporterPlayer.sendMessage(economist.getNSFMessage(currency, "You need " + formattedAmount + " to enter " + toWorld.getColoredWorldString()));
                }
                else {
                    teleporterPlayer.sendMessage(economist.getNSFMessage(currency, "You need " + formattedAmount + " to send " + teleportee.getName() + " to " + toWorld.getColoredWorldString()));
                }
                return false;
            }
            if (pay) {
                if (price < 0.0) {
                    economist.deposit(teleporterPlayer, -price, currency);
                }
                else {
                    economist.withdraw(teleporterPlayer, price, currency);
                }
                this.sendTeleportPaymentMessage(economist, teleporterPlayer, teleportee, toWorld.getColoredWorldString(), price, currency);
            }
        }
        return true;
    }
    
    private void sendTeleportPaymentMessage(final MVEconomist economist, final Player teleporterPlayer, final Player teleportee, final String toWorld, double price, final int currency) {
        price = Math.abs(price);
        if (teleporterPlayer.equals(teleportee)) {
            teleporterPlayer.sendMessage("You were " + ((price > 0.0) ? "charged " : "given ") + economist.formatPrice(price, currency) + " for teleporting to " + toWorld);
        }
        else {
            teleporterPlayer.sendMessage("You were " + ((price > 0.0) ? "charged " : "given ") + economist.formatPrice(price, currency) + " for teleporting " + teleportee.getName() + " to " + toWorld);
        }
    }
    
    public boolean playerCanGoFromTo(final MultiverseWorld fromWorld, final MultiverseWorld toWorld, CommandSender teleporter, final Player teleportee) {
        this.plugin.log(Level.FINEST, "Checking '" + teleporter + "' can send '" + teleportee + "' somewhere");
        Player teleporterPlayer;
        if (this.plugin.getMVConfig().getTeleportIntercept()) {
            if (teleporter instanceof ConsoleCommandSender) {
                return true;
            }
            if (teleporter == null) {
                teleporter = (CommandSender)teleportee;
            }
            if (!(teleporter instanceof Player)) {
                return false;
            }
            teleporterPlayer = (Player)teleporter;
        }
        else {
            if (teleporter instanceof Player) {
                teleporterPlayer = (Player)teleporter;
            }
            else {
                teleporterPlayer = null;
            }
            if (teleporterPlayer == null) {
                return true;
            }
        }
        if (toWorld == null) {
            return true;
        }
        if (!this.plugin.getMVPerms().canEnterWorld(teleporterPlayer, toWorld)) {
            if (teleportee.equals(teleporter)) {
                teleporter.sendMessage("You don't have access to go here...");
            }
            else {
                teleporter.sendMessage("You can't send " + teleportee.getName() + " here...");
            }
            return false;
        }
        if (fromWorld != null && fromWorld.getWorldBlacklist().contains(toWorld.getName())) {
            if (teleportee.equals(teleporter)) {
                teleporter.sendMessage("You don't have access to go to " + toWorld.getColoredWorldString() + " from " + fromWorld.getColoredWorldString());
            }
            else {
                teleporter.sendMessage("You don't have access to send " + teleportee.getName() + " from " + fromWorld.getColoredWorldString() + " to " + toWorld.getColoredWorldString());
            }
            return false;
        }
        return true;
    }
    
    public boolean playerCanBypassPlayerLimit(final MultiverseWorld toWorld, CommandSender teleporter, final Player teleportee) {
        if (teleporter == null) {
            teleporter = (CommandSender)teleportee;
        }
        if (!(teleporter instanceof Player)) {
            return true;
        }
        final MVPermissions perms = this.plugin.getMVPerms();
        if (perms.hasPermission((CommandSender)teleportee, "mv.bypass.playerlimit." + toWorld.getName(), false)) {
            return true;
        }
        teleporter.sendMessage("The world " + toWorld.getColoredWorldString() + " is full");
        return false;
    }
    
    public boolean playerCanIgnoreGameModeRestriction(final MultiverseWorld toWorld, final Player teleportee) {
        return toWorld == null || this.plugin.getMVPerms().canIgnoreGameModeRestriction(teleportee, toWorld);
    }
}
