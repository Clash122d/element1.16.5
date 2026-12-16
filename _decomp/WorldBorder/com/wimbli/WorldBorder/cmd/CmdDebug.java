// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdDebug extends WBCmd
{
    public CmdDebug() {
        final String s = "debug";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - turn console debug output on or off.");
        this.helpText = "Default value: off. Debug mode will show some extra debugging data in the server console/log when players are knocked back from the border or are teleported.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdDebug.C_HEAD + "Debug mode is " + this.enabledColored(Config.Debug()) + CmdDebug.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setDebug(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.Debug() ? "Enabled" : "Disabled") + " debug output at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
