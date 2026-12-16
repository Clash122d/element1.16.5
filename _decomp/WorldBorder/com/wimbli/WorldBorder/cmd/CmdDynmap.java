// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdDynmap extends WBCmd
{
    public CmdDynmap() {
        final String s = "dynmap";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - turn DynMap border display on or off.");
        this.helpText = "Default value: on. If you are running the DynMap plugin and this setting is enabled, all borders will be visually shown in DynMap.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdDynmap.C_HEAD + "DynMap border display is " + this.enabledColored(Config.DynmapBorderEnabled()) + CmdDynmap.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setDynmapBorderEnabled(this.strAsBool(params.get(0)));
        if (player != null) {
            this.cmdStatus(sender);
            Config.log((Config.DynmapBorderEnabled() ? "Enabled" : "Disabled") + " DynMap border display at the command of player \"" + player.getName() + "\".");
        }
    }
}
