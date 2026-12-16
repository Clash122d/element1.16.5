// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import com.onarandombox.MultiverseCore.api.Teleporter;
import org.bukkit.World;
import com.onarandombox.MultiverseCore.api.MVDestination;
import com.onarandombox.MultiverseCore.destination.DestinationFactory;
import java.util.ArrayList;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.enums.TeleportResult;
import com.onarandombox.MultiverseCore.destination.CustomTeleporterDestination;
import com.onarandombox.MultiverseCore.destination.WorldDestination;
import org.bukkit.entity.Entity;
import com.onarandombox.MultiverseCore.destination.InvalidDestination;
import java.util.logging.Level;
import org.bukkit.event.Event;
import com.onarandombox.MultiverseCore.event.MVTeleportEvent;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.SafeTTeleporter;

public class TeleportCommand extends MultiverseCommand
{
    private SafeTTeleporter playerTeleporter;
    private static final int UNSAFE_TELEPORT_EXPIRE_DELAY = 15;
    
    public TeleportCommand(final MultiverseCore plugin) {
        super(plugin);
        final Permission menu = new Permission("multiverse.teleport.*", "Allows you to display the teleport menu.", PermissionDefault.OP);
        this.setName("Teleport");
        this.setCommandUsage("/mv tp " + ChatColor.GOLD + "[PLAYER]" + ChatColor.GREEN + " {WORLD}");
        this.setArgRange(1, 2);
        this.addKey("mvtp");
        this.addKey("mv tp");
        this.playerTeleporter = this.plugin.getSafeTTeleporter();
        this.setPermission(menu);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        final CommandSender teleporter = sender;
        Player teleportee = null;
        String destinationName;
        if (args.size() == 2) {
            teleportee = this.plugin.getServer().getPlayer((String)args.get(0));
            if (teleportee == null) {
                this.messaging.sendMessage(sender, String.format("Sorry, I couldn't find player: %s%s", ChatColor.GOLD, args.get(0)), false);
                return;
            }
            destinationName = args.get(1);
        }
        else {
            destinationName = args.get(0);
            if (!(sender instanceof Player)) {
                this.messaging.sendMessage(sender, String.format("From the console, you must specify a player to teleport", new Object[0]), false);
                return;
            }
            teleportee = (Player)sender;
        }
        if (destinationName.matches("(?i)cannon-[\\d]+(\\.[\\d]+)?")) {
            final String[] cannonSpeed = destinationName.split("-");
            try {
                final double speed = Double.parseDouble(cannonSpeed[1]);
                destinationName = "ca:" + teleportee.getWorld().getName() + ":" + teleportee.getLocation().getX() + "," + teleportee.getLocation().getY() + "," + teleportee.getLocation().getZ() + ":" + teleportee.getLocation().getPitch() + ":" + teleportee.getLocation().getYaw() + ":" + speed;
            }
            catch (final Exception e) {
                destinationName = "i:invalid";
            }
        }
        final DestinationFactory df = this.plugin.getDestFactory();
        final MVDestination d = df.getDestination(destinationName);
        final MVTeleportEvent teleportEvent = new MVTeleportEvent(d, teleportee, teleporter, true);
        this.plugin.getServer().getPluginManager().callEvent((Event)teleportEvent);
        if (teleportEvent.isCancelled()) {
            this.plugin.log(Level.FINE, "Someone else cancelled the MVTeleport Event!!!");
            return;
        }
        if (d != null && d instanceof InvalidDestination) {
            this.messaging.sendMessage(sender, String.format("Multiverse does not know how to take you to %s%s", ChatColor.RED, destinationName), false);
            return;
        }
        if (!this.checkSendPermissions(teleporter, teleportee, d)) {
            return;
        }
        if (this.plugin.getMVConfig().getEnforceAccess() && teleporter != null && !this.plugin.getMVPerms().canEnterDestination(teleporter, d)) {
            if (teleportee.equals(teleporter)) {
                teleporter.sendMessage("Doesn't look like you're allowed to go " + ChatColor.RED + "there...");
            }
            else {
                teleporter.sendMessage("Doesn't look like you're allowed to send " + ChatColor.GOLD + teleportee.getName() + ChatColor.WHITE + " to " + ChatColor.RED + "there...");
            }
            return;
        }
        if (teleporter != null && !this.plugin.getMVPerms().canTravelFromLocation(teleporter, d.getLocation((Entity)teleportee))) {
            if (teleportee.equals(teleporter)) {
                this.messaging.sendMessage(teleporter, String.format("DOH! Doesn't look like you can get to %s%s %sfrom where you are...", ChatColor.GREEN, d.toString(), ChatColor.WHITE), false);
            }
            else {
                this.messaging.sendMessage(teleporter, String.format("DOH! Doesn't look like %s%s %scan get to %sTHERE from where they are...", ChatColor.GREEN, ((Player)teleporter).getWorld().getName(), ChatColor.WHITE, ChatColor.RED), false);
            }
            return;
        }
        if (d instanceof WorldDestination) {
            final World w = d.getLocation((Entity)teleportee).getWorld();
            if (teleportee.getWorld().equals(w)) {
                if (teleporter.equals(teleportee)) {
                    if (!this.plugin.getMVPerms().hasPermission(teleporter, "multiverse.core.spawn.self", true)) {
                        this.messaging.sendMessages(teleporter, new String[] { String.format("Sorry you don't have permission to go to the world spawn!", new Object[0]), String.format("%s  (multiverse.core.spawn.self)", ChatColor.RED) }, false);
                        return;
                    }
                }
                else if (!this.plugin.getMVPerms().hasPermission(teleporter, "multiverse.core.spawn.other", true)) {
                    this.messaging.sendMessages(teleporter, new String[] { String.format("Sorry you don't have permission to send %s to the world spawn!", teleportee.getDisplayName()), String.format("%s  (multiverse.core.spawn.other)", ChatColor.RED) }, false);
                    return;
                }
            }
        }
        if (d.getLocation((Entity)teleportee) == null) {
            this.messaging.sendMessage(teleporter, "Sorry Boss, I tried everything, but just couldn't teleport ya there!", false);
            return;
        }
        final Teleporter teleportObject = (d instanceof CustomTeleporterDestination) ? ((CustomTeleporterDestination)d).getTeleporter() : this.playerTeleporter;
        final TeleportResult result = teleportObject.teleport(teleporter, teleportee, d);
        if (result == TeleportResult.FAIL_UNSAFE) {
            this.plugin.log(Level.FINE, "Could not teleport " + teleportee.getName() + " to " + this.plugin.getLocationManipulation().strCoordsRaw(d.getLocation((Entity)teleportee)));
            this.plugin.log(Level.FINE, "Queueing Command");
            final Class[] paramTypes = { CommandSender.class, Player.class, Location.class };
            final List<Object> items = new ArrayList<Object>();
            items.add(teleporter);
            items.add(teleportee);
            items.add(d.getLocation((Entity)teleportee));
            String player = "you";
            if (!teleportee.equals(teleporter)) {
                player = teleportee.getName();
            }
            final String message = String.format("%sMultiverse %sdid not teleport %s%s %sto %s%s %sbecause it was unsafe.", ChatColor.GREEN, ChatColor.WHITE, ChatColor.AQUA, player, ChatColor.WHITE, ChatColor.DARK_AQUA, d.getName(), ChatColor.WHITE);
            this.plugin.getCommandHandler().queueCommand(sender, "mvteleport", "teleportPlayer", items, paramTypes, message, "Would you like to try anyway?", "", "", 15);
        }
    }
    
    private boolean checkSendPermissions(final CommandSender teleporter, final Player teleportee, final MVDestination destination) {
        if (teleporter.equals(teleportee)) {
            if (!this.plugin.getMVPerms().hasPermission(teleporter, "multiverse.teleport.self." + destination.getIdentifier(), true)) {
                this.messaging.sendMessages(teleporter, new String[] { String.format("%sYou don't have permission to teleport %syourself %sto a %s%s %sDestination", ChatColor.WHITE, ChatColor.AQUA, ChatColor.WHITE, ChatColor.RED, destination.getType(), ChatColor.WHITE), String.format("%s   (multiverse.teleport.self.%s)", ChatColor.RED, destination.getIdentifier()) }, false);
                return false;
            }
        }
        else if (!this.plugin.getMVPerms().hasPermission(teleporter, "multiverse.teleport.other." + destination.getIdentifier(), true)) {
            this.messaging.sendMessages(teleporter, new String[] { String.format("You don't have permission to teleport another player to a %s%s Destination.", ChatColor.GREEN, destination.getType()), String.format("%s(multiverse.teleport.other.%s)", ChatColor.RED, destination.getIdentifier()) }, false);
            return false;
        }
        return true;
    }
}
