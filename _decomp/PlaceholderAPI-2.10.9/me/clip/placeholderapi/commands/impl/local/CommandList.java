// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import java.util.Set;
import com.google.common.collect.Lists;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.clip.placeholderapi.util.Msg;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandList extends PlaceholderCommand
{
    public CommandList() {
        super("list", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        final Set<String> identifiers = PlaceholderAPI.getRegisteredIdentifiers();
        if (identifiers.isEmpty()) {
            Msg.msg(sender, "&cThere are no placeholder hooks active!");
            return;
        }
        final List<List<String>> partitions = Lists.partition((List)identifiers.stream().sorted().collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), 10);
        Msg.msg(sender, "&7A total of &f" + identifiers.size() + "&7 placeholder hook(s) are active: &a", partitions.stream().map(partition -> String.join("&7, &a", partition)).collect((Collector<? super Object, ?, String>)Collectors.joining("\n")));
    }
}
