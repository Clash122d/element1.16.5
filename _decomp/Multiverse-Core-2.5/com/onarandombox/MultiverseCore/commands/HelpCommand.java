// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.pneumaticraft.commandhandler.multiverse.Command;

public class HelpCommand extends PaginatedCoreCommand<Command>
{
    public HelpCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Get Help with Multiverse");
        this.setCommandUsage("/mv " + ChatColor.GOLD + "[FILTER] [PAGE #]");
        this.setArgRange(0, 2);
        this.addKey("mv");
        this.addKey("mvh");
        this.addKey("mvhelp");
        this.addKey("mv help");
        this.addKey("mvsearch");
        this.addKey("mv search");
        this.addCommandExample("/mv help ?");
        this.setPermission("multiverse.help", "Displays a nice help menu.", PermissionDefault.TRUE);
        this.setItemsPerPage(7);
    }
    
    @Override
    protected List<Command> getFilteredItems(final List<Command> availableItems, final String filter) {
        final List<Command> filtered = new ArrayList<Command>();
        for (final Command c : availableItems) {
            if (this.stitchThisString(c.getKeyStrings()).matches("(?i).*" + filter + ".*")) {
                filtered.add(c);
            }
            else if (c.getCommandName().matches("(?i).*" + filter + ".*")) {
                filtered.add(c);
            }
            else if (c.getCommandDesc().matches("(?i).*" + filter + ".*")) {
                filtered.add(c);
            }
            else if (c.getCommandUsage().matches("(?i).*" + filter + ".*")) {
                filtered.add(c);
            }
            else {
                for (final String example : c.getCommandExamples()) {
                    if (example.matches("(?i).*" + filter + ".*")) {
                        filtered.add(c);
                        break;
                    }
                }
            }
        }
        return filtered;
    }
    
    @Override
    protected String getItemText(final Command item) {
        return ChatColor.AQUA + item.getCommandUsage();
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        sender.sendMessage(ChatColor.AQUA + "====[ Multiverse Help ]====");
        final FilterObject filterObject = this.getPageAndFilter(args);
        List<Command> availableCommands = new ArrayList<Command>(this.plugin.getCommandHandler().getCommands(sender));
        if (filterObject.getFilter().length() > 0) {
            availableCommands = this.getFilteredItems(availableCommands, filterObject.getFilter());
            if (availableCommands.size() == 0) {
                sender.sendMessage(ChatColor.RED + "Sorry... " + ChatColor.WHITE + "No commands matched your filter: " + ChatColor.AQUA + filterObject.getFilter());
                return;
            }
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.AQUA + " Add a '" + ChatColor.DARK_PURPLE + "?" + ChatColor.AQUA + "' after a command to see more about it.");
            for (final Command c : availableCommands) {
                sender.sendMessage(ChatColor.AQUA + c.getCommandUsage());
            }
            return;
        }
        final int totalPages = (int)Math.ceil(availableCommands.size() / (this.itemsPerPage + 0.0));
        if (filterObject.getPage() > totalPages) {
            filterObject.setPage(totalPages);
        }
        sender.sendMessage(ChatColor.AQUA + " Page " + filterObject.getPage() + " of " + totalPages);
        sender.sendMessage(ChatColor.AQUA + " Add a '" + ChatColor.DARK_PURPLE + "?" + ChatColor.AQUA + "' after a command to see more about it.");
        this.showPage(filterObject.getPage(), sender, availableCommands);
    }
}
