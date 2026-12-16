// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import java.util.Set;
import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.WorldBorder;
import org.bukkit.command.CommandSender;

public class CmdHelp extends WBCmd
{
    public CmdHelp() {
        final String s = "help";
        this.permission = s;
        this.name = s;
        this.minParams = 0;
        this.maxParams = 10;
        this.addCmdExample(this.nameEmphasized() + "[command] - get help on command usage.");
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        final String commands = WorldBorder.wbCommand.getCommandNames().toString().replace((CharSequence)", ", CmdHelp.C_DESC + ", " + CmdHelp.C_CMD);
        sender.sendMessage(CmdHelp.C_HEAD + "Commands: " + CmdHelp.C_CMD + commands.substring(1, commands.length() - 1));
        sender.sendMessage("Example, for info on \"set\" command: " + this.cmd(sender) + this.nameEmphasized() + CmdHelp.C_CMD + "set");
        sender.sendMessage(CmdHelp.C_HEAD + "For a full command example list, simply run the root " + this.cmd(sender) + CmdHelp.C_HEAD + "command by itself with nothing specified.");
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        if (params.isEmpty()) {
            this.sendCmdHelp(sender);
            return;
        }
        final Set<String> commands = WorldBorder.wbCommand.getCommandNames();
        for (final String param : params) {
            if (commands.contains(param.toLowerCase())) {
                WorldBorder.wbCommand.subCommands.get(param.toLowerCase()).sendCmdHelp(sender);
                return;
            }
        }
        this.sendErrorAndHelp(sender, "No command recognized.");
    }
}
