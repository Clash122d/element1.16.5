// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import java.util.SortedSet;
import java.util.Set;
import java.util.Iterator;
import com.janboerman.invsee.spigot.api.InvseeAPI;
import com.janboerman.invsee.spigot.perworldinventory.PwiCommandArgs;
import com.janboerman.invsee.spigot.perworldinventory.PerWorldInventorySeeApi;
import com.janboerman.invsee.utils.StringHelper;
import java.util.Collection;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.janboerman.invsee.utils.Compat;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class InvseeTabCompleter implements TabCompleter
{
    private final InvseePlusPlus plugin;
    
    public InvseeTabCompleter(final InvseePlusPlus plugin) {
        this.plugin = plugin;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!sender.hasPermission("invseeplusplus.tabcomplete")) {
            return Compat.emptyList();
        }
        final InvseeAPI api = this.plugin.getApi();
        final Player player = (sender instanceof Player) ? sender : null;
        if (args.length == 0) {
            final Collection<? extends Player> onlinePlayers = sender.getServer().getOnlinePlayers();
            final List<String> onlineNames = new ArrayList<String>(onlinePlayers.size());
            if (player == null) {
                for (final Player onlinePlayer : onlinePlayers) {
                    onlineNames.add(onlinePlayer.getName());
                }
            }
            else {
                for (final Player onlinePlayer : onlinePlayers) {
                    if (player.canSee(onlinePlayer)) {
                        onlineNames.add(onlinePlayer.getName());
                    }
                }
            }
            if (this.plugin.offlinePlayerSupport() && this.plugin.offlinePlayerSupport()) {
                final Set<String> offlineNames = api.getUuidCache().keySet();
                final SortedSet<String> allNames = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                allNames.addAll((Collection<?>)onlineNames);
                allNames.addAll((Collection<?>)offlineNames);
                return Compat.listCopy(allNames);
            }
            onlineNames.sort(String.CASE_INSENSITIVE_ORDER);
            return onlineNames;
        }
        else if (args.length == 1) {
            final String prefix = args[0];
            final Collection<? extends Player> onlinePlayers2 = sender.getServer().getOnlinePlayers();
            final List<String> onlineNames2 = new ArrayList<String>();
            if (player == null) {
                for (final Player onlinePlayer2 : onlinePlayers2) {
                    final String onlineName = onlinePlayer2.getName();
                    if (StringHelper.startsWithIgnoreCase(onlineName, prefix)) {
                        onlineNames2.add(onlineName);
                    }
                }
            }
            else {
                for (final Player onlinePlayer2 : onlinePlayers2) {
                    final String onlineName = onlinePlayer2.getName();
                    if (player.canSee(onlinePlayer2) && StringHelper.startsWithIgnoreCase(onlineName, prefix)) {
                        onlineNames2.add(onlineName);
                    }
                }
            }
            if (this.plugin.offlinePlayerSupport() && this.plugin.tabCompleteOfflinePlayers()) {
                final SortedSet<String> allNames = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                allNames.addAll((Collection<?>)onlineNames2);
                for (final String offlineName : api.getUuidCache().keySet()) {
                    if (StringHelper.startsWithIgnoreCase(offlineName, prefix)) {
                        allNames.add(offlineName);
                    }
                }
                return Compat.listCopy(allNames);
            }
            onlineNames2.sort(String.CASE_INSENSITIVE_ORDER);
            return onlineNames2;
        }
        else {
            if (args.length == 2 && api instanceof PerWorldInventorySeeApi) {
                final PerWorldInventorySeeApi pwiApi = (PerWorldInventorySeeApi)api;
                final String pwiArgument = args[1];
                return PwiCommandArgs.complete(pwiArgument, pwiApi.getHook());
            }
            return Compat.emptyList();
        }
    }
}
