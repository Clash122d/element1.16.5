// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdPortal extends WBCmd
{
    public CmdPortal() {
        final String s = "portal";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - turn portal redirection on or off.");
        this.helpText = "Default value: on. This feature monitors new portal creation and changes the target new portal location if it is outside of the border. Try disabling this if you have problems with other plugins related to portals.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdPortal.C_HEAD + "Portal redirection is " + this.enabledColored(Config.portalRedirection()) + CmdPortal.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setPortalRedirection(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.portalRedirection() ? "Enabled" : "Disabled") + " portal redirection at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
