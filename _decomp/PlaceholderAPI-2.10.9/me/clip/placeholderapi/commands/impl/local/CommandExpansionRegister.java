// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.local;

import java.util.Arrays;
import java.util.Optional;
import me.clip.placeholderapi.expansion.manager.LocalExpansionManager;
import org.bukkit.plugin.Plugin;
import me.clip.placeholderapi.util.Futures;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.logging.Level;
import java.io.File;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandExpansionRegister extends PlaceholderCommand
{
    public CommandExpansionRegister() {
        super("register", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        if (params.size() < 1) {
            Msg.msg(sender, "&cYou must specify the name of an expansion file.");
            return;
        }
        final LocalExpansionManager manager = plugin.getLocalExpansionManager();
        final File file = new File(manager.getExpansionsFolder(), params.get(0));
        if (!file.exists()) {
            Msg.msg(sender, "&cThe file &f" + file.getName() + "&c doesn't exist!");
            return;
        }
        Futures.onMainThread((Plugin)plugin, manager.findExpansionInFile(file), (clazz, exception) -> {
            if (exception != null) {
                Msg.msg(sender, "&cFailed to find expansion in file: &f" + file);
                plugin.getLogger().log(Level.WARNING, "failed to find expansion in file: " + file, exception);
            }
            else if (clazz == null) {
                Msg.msg(sender, "&cNo expansion class found in file: &f" + file);
            }
            else {
                final Optional<PlaceholderExpansion> expansion = manager.register(clazz);
                if (!expansion.isPresent()) {
                    Msg.msg(sender, "&cFailed to register expansion from &f" + params.get(0));
                }
                else {
                    Msg.msg(sender, "&aSuccessfully registered expansion: &f" + expansion.get().getName());
                }
            }
        });
    }
    
    @Override
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
        if (params.size() > 1) {
            return;
        }
        final String[] fileNames = plugin.getLocalExpansionManager().getExpansionsFolder().list((dir, name) -> name.endsWith(".jar"));
        if (fileNames == null || fileNames.length == 0) {
            return;
        }
        PlaceholderCommand.suggestByParameter(Arrays.stream(fileNames), suggestions, params.isEmpty() ? null : params.get(0));
    }
}
