// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.Collection;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.World;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class ListCommand extends PaginatedCoreCommand<String>
{
    public ListCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("World Listing");
        this.setCommandUsage("/mv list");
        this.setArgRange(0, 2);
        this.addKey("mvlist");
        this.addKey("mvl");
        this.addKey("mv list");
        this.setPermission("multiverse.core.list.worlds", "Displays a listing of all worlds that you can enter.", PermissionDefault.OP);
        this.setItemsPerPage(8);
    }
    
    private List<String> getFancyWorldList(final Player p) {
        final List<String> worldList = new ArrayList<String>();
        for (final MultiverseWorld world : this.plugin.getMVWorldManager().getMVWorlds()) {
            if (p != null && !this.plugin.getMVPerms().canEnterWorld(p, world)) {
                continue;
            }
            ChatColor color = ChatColor.GOLD;
            final World.Environment env = world.getEnvironment();
            if (env == World.Environment.NETHER) {
                color = ChatColor.RED;
            }
            else if (env == World.Environment.NORMAL) {
                color = ChatColor.GREEN;
            }
            else if (env == World.Environment.THE_END) {
                color = ChatColor.AQUA;
            }
            final StringBuilder builder = new StringBuilder();
            builder.append(world.getColoredWorldString()).append(ChatColor.WHITE);
            builder.append(" - ").append(color).append(world.getEnvironment());
            if (world.isHidden()) {
                if (p != null && !this.plugin.getMVPerms().hasPermission((CommandSender)p, "multiverse.core.modify", true)) {
                    continue;
                }
                worldList.add(ChatColor.GRAY + "[H]" + builder.toString());
            }
            else {
                worldList.add(builder.toString());
            }
        }
        for (final String name : this.plugin.getMVWorldManager().getUnloadedWorlds()) {
            if (p == null || this.plugin.getMVPerms().hasPermission((CommandSender)p, "multiverse.access." + name, true)) {
                worldList.add(ChatColor.GRAY + name + " - UNLOADED");
            }
        }
        return worldList;
    }
    
    @Override
    protected List<String> getFilteredItems(final List<String> availableItems, final String filter) {
        final List<String> filtered = new ArrayList<String>();
        for (final String s : availableItems) {
            if (s.matches("(?i).*" + filter + ".*")) {
                filtered.add(s);
            }
        }
        return filtered;
    }
    
    @Override
    protected String getItemText(final String item) {
        return item;
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        sender.sendMessage(ChatColor.LIGHT_PURPLE + "====[ Multiverse World List ]====");
        Player p = null;
        if (sender instanceof Player) {
            p = (Player)sender;
        }
        final FilterObject filterObject = this.getPageAndFilter(args);
        List<String> availableWorlds = new ArrayList<String>(this.getFancyWorldList(p));
        if (filterObject.getFilter().length() > 0) {
            availableWorlds = this.getFilteredItems(availableWorlds, filterObject.getFilter());
            if (availableWorlds.size() == 0) {
                sender.sendMessage(ChatColor.RED + "Sorry... " + ChatColor.WHITE + "No worlds matched your filter: " + ChatColor.AQUA + filterObject.getFilter());
                return;
            }
        }
        if (!(sender instanceof Player)) {
            for (final String c : availableWorlds) {
                sender.sendMessage(c);
            }
            return;
        }
        final int totalPages = (int)Math.ceil(availableWorlds.size() / (this.itemsPerPage + 0.0));
        if (filterObject.getPage() > totalPages) {
            filterObject.setPage(totalPages);
        }
        sender.sendMessage(ChatColor.AQUA + " Page " + filterObject.getPage() + " of " + totalPages);
        this.showPage(filterObject.getPage(), sender, availableWorlds);
    }
}
