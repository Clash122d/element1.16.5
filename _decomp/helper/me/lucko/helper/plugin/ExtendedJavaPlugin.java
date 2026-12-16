// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.plugin;

import me.lucko.helper.config.ConfigFactory;
import me.lucko.helper.config.ConfigurationNode;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import javax.annotation.Nullable;
import org.bukkit.plugin.ServicePriority;
import me.lucko.helper.Services;
import me.lucko.helper.utils.CommandMapUtil;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.lucko.helper.terminable.module.TerminableModule;
import javax.annotation.Nonnull;
import me.lucko.helper.scheduler.HelperExecutors;
import me.lucko.helper.scheduler.builder.ContextualTaskBuilder;
import me.lucko.helper.terminable.TerminableConsumer;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.Schedulers;
import me.lucko.helper.maven.LibraryLoader;
import me.lucko.helper.internal.LoaderUtils;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import org.bukkit.plugin.java.JavaPlugin;

public class ExtendedJavaPlugin extends JavaPlugin implements HelperPlugin
{
    private CompositeTerminable terminableRegistry;
    private boolean isLoaderPlugin;
    
    protected void load() {
    }
    
    protected void enable() {
    }
    
    protected void disable() {
    }
    
    public final void onLoad() {
        final HelperPlugin loaderPlugin = LoaderUtils.getPlugin();
        this.isLoaderPlugin = (this == loaderPlugin);
        this.terminableRegistry = CompositeTerminable.create();
        LibraryLoader.loadAll(this.getClass());
        this.load();
    }
    
    public final void onEnable() {
        final ContextualTaskBuilder every = Schedulers.builder().async().after(10L, TimeUnit.SECONDS).every(30L, TimeUnit.SECONDS);
        final CompositeTerminable terminableRegistry = this.terminableRegistry;
        Objects.requireNonNull(terminableRegistry);
        every.run(terminableRegistry::cleanup).bindWith(this.terminableRegistry);
        if (this.isLoaderPlugin) {
            HelperServices.setup(this);
        }
        this.enable();
    }
    
    public final void onDisable() {
        this.disable();
        this.terminableRegistry.closeAndReportException();
        if (this.isLoaderPlugin) {
            HelperExecutors.shutdown();
        }
    }
    
    @Nonnull
    public <T extends AutoCloseable> T bind(@Nonnull final T terminable) {
        return this.terminableRegistry.bind(terminable);
    }
    
    @Nonnull
    public <T extends TerminableModule> T bindModule(@Nonnull final T module) {
        return this.terminableRegistry.bindModule(module);
    }
    
    @Nonnull
    public <T extends Listener> T registerListener(@Nonnull final T listener) {
        Objects.requireNonNull(listener, "listener");
        this.getServer().getPluginManager().registerEvents((Listener)listener, (Plugin)this);
        return listener;
    }
    
    @Nonnull
    public <T extends CommandExecutor> T registerCommand(@Nonnull final T command, final String permission, final String permissionMessage, final String description, @Nonnull final String... aliases) {
        return CommandMapUtil.registerCommand((Plugin)this, command, permission, permissionMessage, description, aliases);
    }
    
    @Nonnull
    public <T> T getService(@Nonnull final Class<T> service) {
        return Services.load(service);
    }
    
    @Nonnull
    public <T> T provideService(@Nonnull final Class<T> clazz, @Nonnull final T instance, @Nonnull final ServicePriority priority) {
        return Services.provide(clazz, instance, (Plugin)this, priority);
    }
    
    @Nonnull
    public <T> T provideService(@Nonnull final Class<T> clazz, @Nonnull final T instance) {
        return this.provideService(clazz, instance, ServicePriority.Normal);
    }
    
    public boolean isPluginPresent(@Nonnull final String name) {
        return this.getServer().getPluginManager().getPlugin(name) != null;
    }
    
    @Nullable
    public <T> T getPlugin(@Nonnull final String name, @Nonnull final Class<T> pluginClass) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(pluginClass, "pluginClass");
        return (T)this.getServer().getPluginManager().getPlugin(name);
    }
    
    private File getRelativeFile(@Nonnull final String name) {
        this.getDataFolder().mkdirs();
        return new File(this.getDataFolder(), name);
    }
    
    @Nonnull
    public File getBundledFile(@Nonnull final String name) {
        Objects.requireNonNull(name, "name");
        final File file = this.getRelativeFile(name);
        if (!file.exists()) {
            this.saveResource(name, false);
        }
        return file;
    }
    
    @Nonnull
    public YamlConfiguration loadConfig(@Nonnull final String file) {
        Objects.requireNonNull(file, "file");
        return YamlConfiguration.loadConfiguration(this.getBundledFile(file));
    }
    
    @Nonnull
    public ConfigurationNode loadConfigNode(@Nonnull final String file) {
        Objects.requireNonNull(file, "file");
        return ConfigFactory.yaml().load(this.getBundledFile(file));
    }
    
    @Nonnull
    public <T> T setupConfig(@Nonnull final String file, @Nonnull final T configObject) {
        Objects.requireNonNull(file, "file");
        Objects.requireNonNull(configObject, "configObject");
        final File f = this.getRelativeFile(file);
        ConfigFactory.yaml().load(f, configObject);
        return configObject;
    }
    
    @Nonnull
    public ClassLoader getClassloader() {
        return super.getClassLoader();
    }
}
