// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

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
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;

public class DuelsConfigurationWrapper
{
    private final ConfigurationProvider<DuelsConfiguration> configurationProvider;
    
    @Inject
    public DuelsConfigurationWrapper(final ConfigurationProvider<DuelsConfiguration> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
    
    public ConfigurationProvider<DuelsConfiguration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    public static ConfigurationProvider<DuelsConfiguration> create(final Plugin plugin) {
        final Module module = Modules.override(new Module[] { (Module)new PaperModule(plugin) }).with(new Module[] { (Module)new AbstractModule() {
                @Provides
                @Singleton
                public ConfigurationProvider<DuelsConfiguration> configurationProvider(final CustomPaperSerializers paperSerializers) {
                    return (ConfigurationProvider<DuelsConfiguration>)new ConfigurateConfigurationProvider((Class)DuelsConfiguration.class, Paths.get(plugin.getDataFolder().getAbsolutePath(), "duels.yml"), paperSerializers.allSerializers(), configurationOptions -> configurationOptions);
                }
            } });
        final Injector injector = Guice.createInjector(new Module[] { module });
        return ((DuelsConfigurationWrapper)injector.getInstance((Class)DuelsConfigurationWrapper.class)).getConfigurationProvider();
    }
}
