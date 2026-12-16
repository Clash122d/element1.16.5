// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector;

import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Guice;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provides;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurateConfigurationProvider;
import java.nio.file.Paths;
import ru.elementcraft.commons.paper.configuration.configurate.CustomPaperSerializers;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.elementabilitycollector.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;

public class ConfigurationWrapper
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public ConfigurationWrapper(final ConfigurationProvider<Configuration> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
    
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    public static ConfigurationProvider<Configuration> create(final Plugin plugin) {
        final Module module = Modules.override(new Module[] { (Module)new PaperModule(plugin) }).with(new Module[] { (Module)new AbstractModule() {
                @Provides
                @Singleton
                public ConfigurationProvider<Configuration> configurationProvider(final CustomPaperSerializers paperSerializers) {
                    return (ConfigurationProvider<Configuration>)new ConfigurateConfigurationProvider((Class)Configuration.class, Paths.get(plugin.getDataFolder().getAbsolutePath(), "config.yml"), paperSerializers.allSerializers(), configurationOptions -> configurationOptions);
                }
            } });
        final Injector injector = Guice.createInjector(new Module[] { module });
        return ((ConfigurationWrapper)injector.getInstance((Class)ConfigurationWrapper.class)).getConfigurationProvider();
    }
}
