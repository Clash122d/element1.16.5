// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.paper;

import org.bukkit.configuration.file.YamlConfiguration;
import java.util.Optional;
import org.bukkit.Server;

public class PaperUtil
{
    public static Optional<YamlConfiguration> getPaperConfig(final Server server) {
        try {
            return Optional.of(server.spigot().getPaperConfig());
        }
        catch (final Throwable ignored) {
            return Optional.empty();
        }
    }
}
