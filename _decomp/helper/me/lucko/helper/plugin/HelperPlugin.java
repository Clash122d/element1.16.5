// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin;

import me.lucko.helper.config.ConfigurationNode;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import javax.annotation.Nullable;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import org.bukkit.plugin.Plugin;

public interface HelperPlugin extends Plugin, TerminableConsumer
{
    @Nonnull
     <T extends Listener> T registerListener(@Nonnull final T p0);
    
    @Nonnull
    default <T extends CommandExecutor> T registerCommand(@Nonnull final T command, @Nonnull final String... aliases) {
        return this.registerCommand(command, (String)null, null, null, aliases);
    }
    
    @Nonnull
     <T extends CommandExecutor> T registerCommand(@Nonnull final T p0, final String p1, final String p2, final String p3, @Nonnull final String... p4);
    
    @Nonnull
     <T> T getService(@Nonnull final Class<T> p0);
    
    @Nonnull
     <T> T provideService(@Nonnull final Class<T> p0, @Nonnull final T p1, @Nonnull final ServicePriority p2);
    
    @Nonnull
     <T> T provideService(@Nonnull final Class<T> p0, @Nonnull final T p1);
    
    boolean isPluginPresent(@Nonnull final String p0);
    
    @Nullable
     <T> T getPlugin(@Nonnull final String p0, @Nonnull final Class<T> p1);
    
    @Nonnull
    File getBundledFile(@Nonnull final String p0);
    
    @Nonnull
    YamlConfiguration loadConfig(@Nonnull final String p0);
    
    @Nonnull
    ConfigurationNode loadConfigNode(@Nonnull final String p0);
    
    @Nonnull
     <T> T setupConfig(@Nonnull final String p0, @Nonnull final T p1);
    
    @Nonnull
    ClassLoader getClassloader();
}
