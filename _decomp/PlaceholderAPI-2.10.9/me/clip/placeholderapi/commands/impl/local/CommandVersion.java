// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import org.bukkit.plugin.PluginDescriptionFile;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandVersion extends PlaceholderCommand
{
    public CommandVersion() {
        super("version", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        final PluginDescriptionFile description = plugin.getDescription();
        Msg.msg(sender, "&b&lPlaceholderAPI &7(&f" + description.getVersion() + "&7)", "&7Author: &f" + description.getAuthors(), "&7PAPI Commands: &b/papi &fhelp", "&7eCloud Commands&8: &b/papi &fecloud");
    }
}
