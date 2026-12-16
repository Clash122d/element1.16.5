// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.cloud;

import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandECloudClear extends PlaceholderCommand
{
    public CommandECloudClear() {
        super("clear", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        plugin.getCloudExpansionManager().clean();
        Msg.msg(sender, "&aThe eCloud cache has been cleared!");
    }
}
