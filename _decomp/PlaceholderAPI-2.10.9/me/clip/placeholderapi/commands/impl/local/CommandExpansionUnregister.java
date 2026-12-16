// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import me.clip.placeholderapi.PlaceholderAPI;
import java.util.Optional;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandExpansionUnregister extends PlaceholderCommand
{
    public CommandExpansionUnregister() {
        super("unregister", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        if (params.isEmpty()) {
            Msg.msg(sender, "&cYou must specify the name of the expansion.");
            return;
        }
        final Optional<PlaceholderExpansion> expansion = plugin.getLocalExpansionManager().findExpansionByName(params.get(0));
        if (!expansion.isPresent()) {
            Msg.msg(sender, "&cThere is no expansion loaded with the identifier: &f" + params.get(0));
            return;
        }
        final String message = expansion.get().unregister() ? "&aSuccessfully unregistered expansion: &f" : "&cFailed to unregister expansion: &f";
        Msg.msg(sender, message + expansion.get().getName());
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 1) {
            return;
        }
        PlaceholderCommand.suggestByParameter(PlaceholderAPI.getRegisteredIdentifiers().stream(), suggestions, params.isEmpty() ? null : params.get(0));
    }
}
