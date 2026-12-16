// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.spigot;

import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Optional;
import org.bukkit.Server;

public class SpigotConfigUtil
{
    public static Optional<YamlConfiguration> getSpigotConfig(final Server server) {
        try {
            return Optional.of(server.spigot().getConfig());
        }
        catch (final Throwable ignored) {
            return Optional.empty();
        }
    }
}
