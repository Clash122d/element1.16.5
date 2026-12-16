// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Map;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import com.wimbli.WorldBorder.UUID.NameFetcher;
import com.wimbli.WorldBorder.WorldBorder;
import org.bukkit.Bukkit;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdBypasslist extends WBCmd
{
    public CmdBypasslist() {
        final String s = "bypasslist";
        this.permission = s;
        this.name = s;
        final int n = 0;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "- list players with border bypass enabled.");
        this.helpText = "The bypass list will persist between server restarts, and applies to all worlds. Use the " + this.commandEmphasized("bypass") + CmdBypasslist.C_DESC + "command to add or remove players.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        final ArrayList<UUID> uuids = Config.getPlayerBypassList();
        if (uuids == null || uuids.isEmpty()) {
            sender.sendMessage("Players with border bypass enabled: <none>");
            return;
        }
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)WorldBorder.plugin, () -> {
            try {
                final NameFetcher fetcher = new NameFetcher(uuids);
                final Map<UUID, String> names = fetcher.call();
                final String nameString = names.values().toString();
                sender.sendMessage("Players with border bypass enabled: " + nameString.substring(1, nameString.length() - 1));
            }
            catch (final Exception ex) {
                this.sendErrorAndHelp(sender, "Failed to look up names for the UUIDs in the border bypass list. " + ex.getLocalizedMessage());
            }
        });
    }
}
