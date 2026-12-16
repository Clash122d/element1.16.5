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

public final class CommandECloudToggle extends PlaceholderCommand
{
    public CommandECloudToggle() {
        super("toggle", new String[] { "enable", "disable" });
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        final boolean currentState = plugin.getPlaceholderAPIConfig().isCloudEnabled();
        final String lowerCase = alias.toLowerCase();
        boolean desiredState = false;
        switch (lowerCase) {
            case "enable": {
                desiredState = true;
                break;
            }
            case "disable": {
                desiredState = false;
                break;
            }
            default: {
                desiredState = !currentState;
                break;
            }
        }
        if (desiredState == currentState) {
            Msg.msg(sender, "&7The eCloud Manager is already " + (desiredState ? "enabled" : "disabled"));
            return;
        }
        plugin.getPlaceholderAPIConfig().setCloudEnabled(desiredState);
        if (desiredState) {
            plugin.getCloudExpansionManager().load();
        }
        else {
            plugin.getCloudExpansionManager().kill();
        }
        Msg.msg(sender, "&aThe eCloud Manager has been " + (desiredState ? "enabled" : "disabled"));
    }
}
