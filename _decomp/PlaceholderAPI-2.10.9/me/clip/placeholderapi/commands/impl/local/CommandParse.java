// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import me.clip.placeholderapi.expansion.cloud.CloudExpansion;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.HashSet;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandParse extends PlaceholderCommand
{
    public CommandParse() {
        super("parse", new String[] { "bcparse", "parserel", "cmdparse" });
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        final String lowerCase = alias.toLowerCase();
        switch (lowerCase) {
            case "parserel": {
                this.evaluateParseRelation(sender, params);
                break;
            }
            case "parse": {
                this.evaluateParseSingular(sender, params, false, false);
                break;
            }
            case "bcparse": {
                this.evaluateParseSingular(sender, params, true, false);
                break;
            }
            case "cmdparse": {
                this.evaluateParseSingular(sender, params, false, true);
                break;
            }
        }
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        final String lowerCase = alias.toLowerCase();
        switch (lowerCase) {
            case "parserel": {
                this.completeParseRelation(params, suggestions);
                break;
            }
            case "parse":
            case "bcparse":
            case "cmdparse": {
                this.completeParseSingular(sender, params, suggestions);
                break;
            }
        }
    }
    
    private void evaluateParseSingular(@NotNull final CommandSender sender, @NotNull final List<String> params, final boolean broadcast, final boolean command) {
        if (params.size() < 2) {
            Msg.msg(sender, "&cYou must supply a target, and a message: &b/papi " + (broadcast ? "bcparse" : "parse") + " &7{target} &a{message}");
            return;
        }
        OfflinePlayer player;
        if ("me".equalsIgnoreCase(params.get(0))) {
            if (!(sender instanceof Player)) {
                Msg.msg(sender, "&cYou must be a player to use &7me&c as a target!");
                return;
            }
            player = (OfflinePlayer)sender;
        }
        else {
            final OfflinePlayer target = this.resolvePlayer(params.get(0));
            if (target == null) {
                Msg.msg(sender, "&cFailed to find player: &7" + params.get(0));
                return;
            }
            player = target;
        }
        final String message = PlaceholderAPI.setPlaceholders(player, String.join(" ", params.subList(1, params.size())));
        if (command) {
            Bukkit.dispatchCommand(sender, message);
            return;
        }
        if (broadcast) {
            Msg.broadcast(message);
        }
        else if (!(sender instanceof Player)) {
            Msg.msg(sender, message);
        }
        else {
            ((Player)sender).spigot().sendMessage(TextComponent.fromLegacyText(message));
        }
    }
    
    private void evaluateParseRelation(@NotNull final CommandSender sender, @NotNull final List<String> params) {
        if (params.size() < 3) {
            Msg.msg(sender, "&cYou must supply two targets, and a message: &b/papi parserel &7{target one} {target two} &a{message}");
            return;
        }
        final OfflinePlayer targetOne = this.resolvePlayer(params.get(0));
        if (targetOne == null || !targetOne.isOnline()) {
            Msg.msg(sender, "&cFailed to find player: &f" + params.get(0));
            return;
        }
        final OfflinePlayer targetTwo = this.resolvePlayer(params.get(1));
        if (targetTwo == null || !targetTwo.isOnline()) {
            Msg.msg(sender, "&cFailed to find player: &f" + params.get(1));
            return;
        }
        final String message = PlaceholderAPI.setRelationalPlaceholders((Player)targetOne, (Player)targetTwo, String.join(" ", params.subList(2, params.size())));
        Msg.msg(sender, message);
    }
    
    private void completeParseSingular(@NotNull final CommandSender sender, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() <= 1) {
            if (sender instanceof Player && (params.isEmpty() || "me".startsWith(params.get(0).toLowerCase()))) {
                suggestions.add("me");
            }
            final Stream<String> names = Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ? extends String>)OfflinePlayer::getName);
            PlaceholderCommand.suggestByParameter(names, suggestions, params.isEmpty() ? null : params.get(0));
            return;
        }
        final String name = params.get(params.size() - 1);
        if (!name.startsWith("%") || name.endsWith("%")) {
            return;
        }
        final int index = name.indexOf(95);
        if (index == -1) {
            return;
        }
        final PlaceholderExpansion expansion = PlaceholderAPIPlugin.getInstance().getLocalExpansionManager().findExpansionByIdentifier(name.substring(1, index)).orElse(null);
        if (expansion == null) {
            return;
        }
        final Set<String> possible = new HashSet<String>(expansion.getPlaceholders());
        PlaceholderAPIPlugin.getInstance().getCloudExpansionManager().findCloudExpansionByName(expansion.getName()).ifPresent(cloud -> possible.addAll(cloud.getPlaceholders()));
        PlaceholderCommand.suggestByParameter(possible.stream(), suggestions, params.get(params.size() - 1));
    }
    
    private void completeParseRelation(@NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 2) {
            return;
        }
        final Stream<String> names = Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ? extends String>)OfflinePlayer::getName);
        PlaceholderCommand.suggestByParameter(names, suggestions, params.isEmpty() ? null : params.get(params.size() - 1));
    }
    
    @Nullable
    private OfflinePlayer resolvePlayer(@NotNull final String name) {
        OfflinePlayer target = (OfflinePlayer)Bukkit.getPlayer(name);
        if (target == null) {
            target = Bukkit.getOfflinePlayer(name);
        }
        return target.hasPlayedBefore() ? target : null;
    }
}
