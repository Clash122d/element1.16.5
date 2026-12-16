// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.cloud;

import com.google.common.collect.Lists;
import org.bukkit.plugin.Plugin;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import me.clip.placeholderapi.util.Msg;
import org.bukkit.command.CommandSender;
import java.util.stream.Collector;
import me.clip.placeholderapi.util.Futures;
import java.util.function.Function;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.concurrent.CompletableFuture;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import java.util.List;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandECloudUpdate extends PlaceholderCommand
{
    public CommandECloudUpdate() {
        super("update", new String[0]);
    }
    
    private static CompletableFuture<List<Class<? extends PlaceholderExpansion>>> downloadAndDiscover(@NotNull final List<CloudExpansion> expansions, @NotNull final PlaceholderAPIPlugin plugin) {
        return expansions.stream().map(expansion -> plugin.getCloudExpansionManager().downloadExpansion(expansion, expansion.getVersion())).map(future -> future.thenCompose((Function)plugin.getLocalExpansionManager()::findExpansionInFile)).collect((Collector<? super Object, ?, CompletableFuture<List<Class<? extends PlaceholderExpansion>>>>)Futures.collector());
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        if (params.isEmpty()) {
            Msg.msg(sender, "&cYou must define 'all' or the name of an expansion to update.");
            return;
        }
        final boolean multiple = params.get(0).equalsIgnoreCase("all");
        final List<CloudExpansion> expansions = new ArrayList<CloudExpansion>();
        if (multiple) {
            expansions.addAll(plugin.getCloudExpansionManager().getCloudExpansionsInstalled().values());
        }
        else {
            plugin.getCloudExpansionManager().findCloudExpansionByName(params.get(0)).ifPresent(expansions::add);
        }
        expansions.removeIf(expansion -> !expansion.shouldUpdate());
        if (expansions.isEmpty()) {
            Msg.msg(sender, "&cNo updates available for " + (multiple ? "your active expansions." : "this expansion."));
            return;
        }
        Msg.msg(sender, "&aUpdating expansions: " + expansions.stream().map((Function<? super Object, ?>)CloudExpansion::getName).collect((Collector<? super Object, ?, String>)Collectors.joining("&7, &6", "&8[&6", "&8]&r")));
        Futures.onMainThread((Plugin)plugin, downloadAndDiscover(expansions, plugin), (classes, exception) -> {
            if (exception != null) {
                Msg.msg(sender, "&cFailed to update expansions: &e" + exception.getMessage());
            }
            else {
                Msg.msg(sender, "&aSuccessfully downloaded updates, registering new versions.");
                final String message = (String)classes.stream().filter(Objects::nonNull).map(plugin.getLocalExpansionManager()::register).filter(Optional::isPresent).map(Optional::get).map(expansion -> "  &a" + expansion.getName() + " &f" + expansion.getVersion()).collect(Collectors.joining("\n"));
                Msg.msg(sender, "&7Registered expansions:", message);
            }
        });
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 1) {
            return;
        }
        final List<CloudExpansion> installed = Lists.newArrayList((Iterable)plugin.getCloudExpansionManager().getCloudExpansionsInstalled().values());
        installed.removeIf(expansion -> !expansion.shouldUpdate());
        if (!installed.isEmpty() && (params.isEmpty() || "all".startsWith(params.get(0).toLowerCase()))) {
            suggestions.add("all");
        }
        PlaceholderCommand.suggestByParameter(installed.stream().map((Function<? super Object, ?>)CloudExpansion::getName).map(name -> name.replace(" ", "_")), suggestions, params.isEmpty() ? null : params.get(0));
    }
}
