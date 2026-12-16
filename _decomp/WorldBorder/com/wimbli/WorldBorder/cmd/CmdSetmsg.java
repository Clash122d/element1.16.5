// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdSetmsg extends WBCmd
{
    public CmdSetmsg() {
        final String s = "setmsg";
        this.permission = s;
        this.name = s;
        this.minParams = 1;
        this.addCmdExample(this.nameEmphasized() + "<text> - set border message.");
        this.helpText = "Default value: \"&cYou have reached the edge of this world.\". This command lets you set the message shown to players who are knocked back from the border.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdSetmsg.C_HEAD + "Border message is set to:");
        sender.sendMessage(Config.MessageRaw());
        sender.sendMessage(CmdSetmsg.C_HEAD + "Formatted border message:");
        sender.sendMessage(Config.Message());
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
        Config.setMessage(message.toString());
        this.cmdStatus(sender);
    }
}
