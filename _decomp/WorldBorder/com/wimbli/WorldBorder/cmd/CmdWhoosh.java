// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdWhoosh extends WBCmd
{
    public CmdWhoosh() {
        final String s = "whoosh";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - turn knockback effect on or off.");
        this.helpText = "Default value: on. This will show a particle effect and play a sound where a player is knocked back from the border.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdWhoosh.C_HEAD + "\"Whoosh\" knockback effect is " + this.enabledColored(Config.whooshEffect()) + CmdWhoosh.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setWhooshEffect(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.whooshEffect() ? "Enabled" : "Disabled") + " \"whoosh\" knockback effect at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
