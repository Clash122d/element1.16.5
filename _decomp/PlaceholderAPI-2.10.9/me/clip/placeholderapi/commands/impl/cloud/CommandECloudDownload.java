// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.cloud;

import java.io.File;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.function.Function;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandECloudDownload extends PlaceholderCommand
{
    public CommandECloudDownload() {
        super("download", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        if (params.isEmpty()) {
            Msg.msg(sender, "&cYou must supply the name of an expansion.");
            return;
        }
        final CloudExpansion expansion = plugin.getCloudExpansionManager().findCloudExpansionByName(params.get(0)).orElse(null);
        if (expansion == null) {
            Msg.msg(sender, "&cFailed to find an expansion named: &f" + params.get(0));
            return;
        }
        CloudExpansion.Version version;
        if (params.size() < 2) {
            version = expansion.getVersion(expansion.getLatestVersion());
            if (version == null) {
                Msg.msg(sender, "&cCould not find latest version for expansion.");
                return;
            }
        }
        else {
            version = expansion.getVersion(params.get(1));
            if (version == null) {
                Msg.msg(sender, "&cCould not find specified version: &f" + params.get(1), "&7Available versions: &f" + expansion.getAvailableVersions());
                return;
            }
        }
        plugin.getCloudExpansionManager().downloadExpansion(expansion, version).whenComplete((file, exception) -> {
            if (exception != null) {
                Msg.msg(sender, "&cFailed to download expansion: &f" + exception.getMessage());
            }
            else {
                Msg.msg(sender, "&aSuccessfully downloaded expansion &f" + expansion.getName() + " [" + version.getVersion() + "] &ato file: &f" + file.getName(), "&aMake sure to type &f/papi reload &ato enable your new expansion!");
                plugin.getCloudExpansionManager().clean();
                plugin.getCloudExpansionManager().fetch(plugin.getPlaceholderAPIConfig().cloudAllowUnverifiedExpansions());
            }
        });
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 2) {
            return;
        }
        if (params.size() <= 1) {
            final Stream<String> names = plugin.getCloudExpansionManager().getCloudExpansions().values().stream().map((Function<? super CloudExpansion, ?>)CloudExpansion::getName).map(name -> name.replace(' ', '_'));
            PlaceholderCommand.suggestByParameter(names, suggestions, params.isEmpty() ? null : params.get(0));
            return;
        }
        final Optional<CloudExpansion> expansion = plugin.getCloudExpansionManager().findCloudExpansionByName(params.get(0));
        if (!expansion.isPresent()) {
            return;
        }
        PlaceholderCommand.suggestByParameter(expansion.get().getAvailableVersions().stream(), suggestions, params.get(1));
    }
}
