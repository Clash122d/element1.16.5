// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import java.util.Set;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdList extends WBCmd
{
    public CmdList() {
        final String s = "list";
        this.permission = s;
        this.name = s;
        final int n = 0;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "- show border information for all worlds.");
        this.helpText = "This command will list full information for every border you have set including position, radius, and shape. The default border shape will also be indicated.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        sender.sendMessage("Default border shape for all worlds is \"" + Config.ShapeName() + "\".");
        final Set<String> list = Config.BorderDescriptions();
        if (list.isEmpty()) {
            sender.sendMessage("There are no borders currently set.");
            return;
        }
        for (final String borderDesc : list) {
            sender.sendMessage(borderDesc);
        }
    }
}
