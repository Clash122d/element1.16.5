// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdDenypearl extends WBCmd
{
    public CmdDenypearl() {
        final String s = "denypearl";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - stop ender pearls past the border.");
        this.helpText = "Default value: on. When enabled, this setting will directly cancel attempts to use an ender pearl to get past the border rather than just knocking the player back. This should prevent usage of ender pearls to glitch into areas otherwise inaccessible at the border edge.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdDenypearl.C_HEAD + "Direct cancellation of ender pearls thrown past the border is " + this.enabledColored(Config.getDenyEnderpearl()) + CmdDenypearl.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setDenyEnderpearl(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.getDenyEnderpearl() ? "Enabled" : "Disabled") + " direct cancellation of ender pearls thrown past the border at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
