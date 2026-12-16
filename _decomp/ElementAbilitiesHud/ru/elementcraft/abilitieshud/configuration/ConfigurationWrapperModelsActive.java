// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.configuration;

import lombok.Generated;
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

public class ConfigurationWrapperModelsActive
{
    private final ConfigurationProvider<ModelsActive> configurationProvider;
    
    @Inject
    public ConfigurationWrapperModelsActive(final ConfigurationProvider<ModelsActive> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
    
    public static ConfigurationProvider<ModelsActive> createModelsActive(final Plugin plugin) {
        final Module module = Modules.override(new Module[] { (Module)new PaperModule(plugin) }).with(new Module[] { (Module)new AbstractModule() {
                @Provides
                @Singleton
                public ConfigurationProvider<ModelsActive> configurationProvider(final CustomPaperSerializers paperSerializers) {
                    return (ConfigurationProvider<ModelsActive>)new ConfigurateConfigurationProvider((Class)ModelsActive.class, Paths.get(plugin.getDataFolder().getAbsolutePath(), "models-active.yml"), paperSerializers.allSerializers(), configurationOptions -> configurationOptions);
                }
            } });
        final Injector injector = Guice.createInjector(new Module[] { module });
        return ((ConfigurationWrapperModelsActive)injector.getInstance((Class)ConfigurationWrapperModelsActive.class)).getConfigurationProvider();
    }
    
    @Generated
    public ConfigurationProvider<ModelsActive> getConfigurationProvider() {
        return this.configurationProvider;
    }
}
