// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandReload extends PlaceholderCommand
{
    public CommandReload() {
        super("reload", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        plugin.reloadConf(sender);
    }
}
