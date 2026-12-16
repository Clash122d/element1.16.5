// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdPreventPlace extends WBCmd
{
    public CmdPreventPlace() {
        final String s = "preventblockplace";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - stop block placement past border.");
        this.helpText = "Default value: off. When enabled, this setting will prevent players from placing blocks outside the world's border.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdPreventPlace.C_HEAD + "Prevention of block placement outside the border is " + this.enabledColored(Config.preventBlockPlace()) + CmdPreventPlace.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setPreventBlockPlace(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.preventBlockPlace() ? "Enabled" : "Disabled") + " preventblockplace at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
