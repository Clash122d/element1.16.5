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

public class ConfigurationWrapperModelsCooldown
{
    private final ConfigurationProvider<ModelsCooldown> configurationProvider;
    
    @Inject
    public ConfigurationWrapperModelsCooldown(final ConfigurationProvider<ModelsCooldown> configurationProvider) {
        this.configurationProvider = configurationProvider;
    }
    
    public static ConfigurationProvider<ModelsCooldown> createModelsCooldown(final Plugin plugin) {
        final Module module = Modules.override(new Module[] { (Module)new PaperModule(plugin) }).with(new Module[] { (Module)new AbstractModule() {
                @Provides
                @Singleton
                public ConfigurationProvider<ModelsCooldown> configurationProvider(final CustomPaperSerializers paperSerializers) {
                    return (ConfigurationProvider<ModelsCooldown>)new ConfigurateConfigurationProvider((Class)ModelsCooldown.class, Paths.get(plugin.getDataFolder().getAbsolutePath(), "models-cooldown.yml"), paperSerializers.allSerializers(), configurationOptions -> configurationOptions);
                }
            } });
        final Injector injector = Guice.createInjector(new Module[] { module });
        return ((ConfigurationWrapperModelsCooldown)injector.getInstance((Class)ConfigurationWrapperModelsCooldown.class)).getConfigurationProvider();
    }
    
    @Generated
    public ConfigurationProvider<ModelsCooldown> getConfigurationProvider() {
        return this.configurationProvider;
    }
}
