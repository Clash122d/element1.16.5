// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdGetmsg extends WBCmd
{
    public CmdGetmsg() {
        final String s = "getmsg";
        this.permission = s;
        this.name = s;
        final int n = 0;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "- display border message.");
        this.helpText = "This command simply displays the message shown to players knocked back from the border.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        sender.sendMessage("Border message is currently set to:");
        sender.sendMessage(Config.MessageRaw());
        sender.sendMessage("Formatted border message:");
        sender.sendMessage(Config.Message());
    }
}
