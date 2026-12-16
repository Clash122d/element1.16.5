// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.Iterator;
import java.util.Collection;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVWorldManager;

public class WhoCommand extends MultiverseCommand
{
    private MVWorldManager worldManager;
    
    public WhoCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Who?");
        this.setCommandUsage("/mv who" + ChatColor.GOLD + " [WORLD|--all]");
        this.setArgRange(0, 1);
        this.addKey("mv who");
        this.addKey("mvw");
        this.addKey("mvwho");
        this.addCommandExample("/mv who");
        this.addCommandExample(String.format("/mv who %s--all", ChatColor.GREEN));
        this.addCommandExample(String.format("/mv who %smyworld", ChatColor.GOLD));
        this.setPermission("multiverse.core.list.who", "States who is in what world.", PermissionDefault.OP);
        this.worldManager = this.plugin.getMVWorldManager();
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        Player p = null;
        boolean showAll = true;
        if (sender instanceof Player) {
            p = (Player)sender;
            showAll = false;
        }
        final Collection onlinePlayers = this.plugin.getServer().getOnlinePlayers();
        final Collection<Player> visiblePlayers = new HashSet<Player>(onlinePlayers.size());
        for (final Object player : onlinePlayers) {
            if (player instanceof Player && (p == null || p.canSee((Player)player))) {
                visiblePlayers.add((Player)player);
            }
        }
        if (args.size() == 1) {
            if (args.get(0).equalsIgnoreCase("--all") || args.get(0).equalsIgnoreCase("-a")) {
                showAll = true;
            }
            else {
                final MultiverseWorld world = this.worldManager.getMVWorld(args.get(0));
                if (world == null) {
                    sender.sendMessage(ChatColor.RED + "That world does not exist.");
                    return;
                }
                if (!this.plugin.getMVPerms().canEnterWorld(p, world)) {
                    sender.sendMessage(ChatColor.RED + "You aren't allowed to access to this world!");
                    return;
                }
                sender.sendMessage(String.format("%s--- Players in %s%s ---", ChatColor.AQUA, world.getColoredWorldString(), ChatColor.AQUA));
                sender.sendMessage(buildPlayerString(world, p, visiblePlayers));
                return;
            }
        }
        sender.sendMessage(ChatColor.AQUA + "--- Worlds and their players --- " + visiblePlayers.size() + "/" + this.plugin.getServer().getMaxPlayers());
        boolean shownOne = false;
        for (final MultiverseWorld world2 : this.worldManager.getMVWorlds()) {
            if (this.plugin.getMVPerms().canEnterWorld(p, world2) && (showAll || !world2.getCBWorld().getPlayers().isEmpty())) {
                sender.sendMessage(String.format("%s%s - %s", world2.getColoredWorldString(), ChatColor.WHITE, buildPlayerString(world2, p, visiblePlayers)));
                shownOne = true;
            }
        }
        if (!shownOne) {
            sender.sendMessage("No worlds found.");
        }
    }
    
    private static String buildPlayerString(final MultiverseWorld world, final Player viewer, final Collection<Player> visiblePlayers) {
        final List<Player> players = world.getCBWorld().getPlayers();
        final StringBuilder playerBuilder = new StringBuilder();
        for (final Player player : players) {
            if (visiblePlayers.contains(player)) {
                playerBuilder.append(player.getDisplayName()).append(", ");
            }
        }
        final String bString = playerBuilder.toString();
        return (bString.length() == 0) ? "No players found." : bString.substring(0, bString.length() - 2);
    }
}
