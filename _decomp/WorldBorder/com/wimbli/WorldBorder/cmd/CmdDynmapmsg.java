// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdDynmapmsg extends WBCmd
{
    public CmdDynmapmsg() {
        final String s = "dynmapmsg";
        this.permission = s;
        this.name = s;
        this.minParams = 1;
        this.addCmdExample(this.nameEmphasized() + "<text> - DynMap border labels will show this.");
        this.helpText = "Default value: \"The border of the world.\". If you are running the DynMap plugin and the " + this.commandEmphasized("dynmap") + CmdDynmapmsg.C_DESC + "command setting is enabled, the borders shown in DynMap will be labelled with this text.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdDynmapmsg.C_HEAD + "DynMap border label is set to: " + CmdDynmapmsg.C_ERR + Config.DynmapMessage());
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        final StringBuilder message = new StringBuilder();
        boolean first = true;
        for (final String param : params) {
            if (!first) {
                message.append(" ");
            }
            message.append(param);
            first = false;
        }
        Config.setDynmapMessage(message.toString());
        if (player != null) {
            this.cmdStatus(sender);
        }
    }
}
