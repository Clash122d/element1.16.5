// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.rating;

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

public class RatingConfigurationWrapper
{
    private final ConfigurationProvider<RatingConfiguration> configurationProvider;
    
    @Inject
    public RatingConfigurationWrapper(final ConfigurationProvider<RatingConfiguration> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
    
    public ConfigurationProvider<RatingConfiguration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    public static ConfigurationProvider<RatingConfiguration> create(final Plugin plugin) {
        final Module module = Modules.override(new Module[] { (Module)new PaperModule(plugin) }).with(new Module[] { (Module)new AbstractModule() {
                @Provides
                @Singleton
                public ConfigurationProvider<RatingConfiguration> configurationProvider(final CustomPaperSerializers paperSerializers) {
                    return (ConfigurationProvider<RatingConfiguration>)new ConfigurateConfigurationProvider((Class)RatingConfiguration.class, Paths.get(plugin.getDataFolder().getAbsolutePath(), "settings.yml"), paperSerializers.allSerializers(), configurationOptions -> configurationOptions);
                }
            } });
        final Injector injector = Guice.createInjector(new Module[] { module });
        return ((RatingConfigurationWrapper)injector.getInstance((Class)RatingConfigurationWrapper.class)).getConfigurationProvider();
    }
}
