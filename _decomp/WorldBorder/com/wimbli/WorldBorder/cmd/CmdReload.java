// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import com.wimbli.WorldBorder.WorldBorder;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdReload extends WBCmd
{
    public CmdReload() {
        final String s = "reload";
        this.permission = s;
        this.name = s;
        final int n = 0;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "- re-load data from config.yml.");
        this.helpText = "If you make manual changes to config.yml while the server is running, you can use this command to make WorldBorder load the changes without needing to restart the server.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        if (player != null) {
            Config.log("Reloading config file at the command of player \"" + player.getName() + "\".");
        }
        Config.load(WorldBorder.plugin, true);
        if (player != null) {
            sender.sendMessage("WorldBorder configuration reloaded.");
        }
    }
}
