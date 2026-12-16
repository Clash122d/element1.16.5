// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.cmd.tab;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class EmptyTabComplete implements TabCompleter
{
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, final String[] args) {
        return new ArrayList<String>();
    }
}
