// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import com.wimbli.WorldBorder.WorldBorder;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdCommands extends WBCmd
{
    private static final int pageSize = 8;
    
    public CmdCommands() {
        this.name = "commands";
        this.permission = "help";
        this.hasWorldNameInput = false;
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        int page = (player != null) ? 1 : 0;
        if (!params.isEmpty()) {
            try {
                page = Integer.parseInt(params.get(0));
            }
            catch (final NumberFormatException ex) {}
        }
        final List<String> examples = (player == null) ? CmdCommands.cmdExamplesConsole : CmdCommands.cmdExamplesPlayer;
        final int pageCount = (int)Math.ceil(examples.size() / 8.0);
        if (page < 0 || page > pageCount) {
            page = ((player != null) ? 1 : 0);
        }
        sender.sendMessage(CmdCommands.C_HEAD + WorldBorder.plugin.getDescription().getFullName() + "  -  key: " + this.commandEmphasized("command") + CmdCommands.C_REQ + "<required> " + CmdCommands.C_OPT + "[optional]");
        if (page > 0) {
            for (int first = (page - 1) * 8, count = Math.min(8, examples.size() - first), i = first; i < first + count; ++i) {
                sender.sendMessage((String)examples.get(i));
            }
            final String footer = CmdCommands.C_HEAD + " (Page " + page + "/" + pageCount + ")              " + this.cmd(sender);
            if (page < pageCount) {
                sender.sendMessage(footer + Integer.toString(page + 1) + CmdCommands.C_DESC + " - view next page of commands.");
            }
            else if (page > 1) {
                sender.sendMessage(footer + CmdCommands.C_DESC + "- view first page of commands.");
            }
        }
        else {
            for (final String example : examples) {
                sender.sendMessage(example);
            }
        }
    }
}
