// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import org.bukkit.entity.Player;
import java.io.InputStream;
import java.io.IOException;
import java.util.logging.Level;
import net.william278.husksync.libraries.commodore.file.CommodoreFileReader;
import org.bukkit.plugin.Plugin;
import net.william278.husksync.libraries.commodore.CommodoreProvider;
import org.bukkit.command.Command;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;

public class BrigadierUtil
{
    protected static void registerCommodore(@NotNull final BukkitHuskSync plugin, @NotNull final Command bukkitCommand, @NotNull final net.william278.husksync.command.Command command) {
        final InputStream commodoreFile = plugin.getResource("commodore/" + bukkitCommand.getName() + ".commodore");
        if (commodoreFile == null) {
            return;
        }
        try {
            CommodoreProvider.getCommodore((Plugin)plugin).register(bukkitCommand, CommodoreFileReader.INSTANCE.parse(commodoreFile), player -> player.hasPermission(command.getPermission(new String[0])));
        }
        catch (final IOException e) {
            plugin.log(Level.SEVERE, String.format("Failed to read command commodore completions for %s", bukkitCommand.getName()), e);
        }
    }
}
