// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands.impl.cloud;

import me.clip.placeholderapi.expansion.manager.CloudExpansionManager;
import me.clip.placeholderapi.util.Msg;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.commands.PlaceholderCommand;

public final class CommandECloudStatus extends PlaceholderCommand
{
    public CommandECloudStatus() {
        super("status", new String[0]);
    }
    
    @Override
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
        final CloudExpansionManager manager = plugin.getCloudExpansionManager();
        final int updateCount = manager.getCloudUpdateCount();
        final int authorCount = manager.getCloudExpansionAuthorCount();
        final int expansionCount = manager.getCloudExpansions().size();
        final StringBuilder builder = new StringBuilder();
        builder.append("&bThere are &a").append(expansionCount).append("&b expansions available on the eCloud.").append('\n');
        builder.append("&7A total of &f").append(authorCount).append("&7 authors have contributed to the eCloud.").append('\n');
        if (updateCount > 0) {
            builder.append("&eYou have &f").append(updateCount).append((updateCount > 1) ? "&e expansions" : "&e expansion").append("installed that ").append((updateCount > 1) ? "have an" : "has an").append(" update available.");
        }
        Msg.msg(sender, builder.toString());
    }
}
