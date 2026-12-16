// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base.manager;

import java.time.Duration;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Set;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.commands.api.Sender;
import java.nio.file.Path;
import ru.cwcode.tkach.config.Utils;
import java.sql.Timestamp;
import java.util.Optional;
import ru.cwcode.tkach.config.server.ServerPlatform;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import java.util.function.Consumer;
import java.util.HashMap;
import ru.cwcode.tkach.config.base.ConfigPlatform;
import java.util.Map;
import ru.cwcode.tkach.config.base.Config;

public abstract class ConfigManager<C extends Config<C>>
{
    public static final Map<String, ConfigManager<? extends Config<?>>> managers;
    protected final ConfigPlatform platform;
    protected final ConfigLoader<C> loader;
    protected final ConfigPersister<C> persister;
    protected final ConfigMapper<C> mapper;
    protected final ConfigCreator<C> creator;
    protected HashMap<String, C> configs;
    
    public ConfigManager(final ConfigPlatform configPlatform, final ConfigLoader<C> loader, final ConfigPersister<C> persister, final ConfigMapper<C> mapper, final ConfigCreator<C> creator) {
        this.configs = new HashMap<String, C>();
        this.platform = configPlatform;
        this.loader = loader;
        this.persister = persister;
        this.mapper = mapper;
        this.creator = creator;
        loader.setConfigManager((ConfigManager<? extends C>)this);
        persister.setConfigManager(this);
        mapper.setConfigManager(this);
        creator.setConfigManager(this);
        ConfigManager.managers.put(configPlatform.name(), this);
    }
    
    @NotNull
    private static ConfigPersistOptions loadOptions(final Consumer<ConfigPersistOptions> options) {
        final ConfigPersistOptions persistOptions = new ConfigPersistOptions();
        options.accept(persistOptions);
        return persistOptions;
    }
    
    public ConfigLoader<C> loader() {
        return this.loader;
    }
    
    public ConfigPersister<C> persister() {
        return this.persister;
    }
    
    public ConfigMapper<C> mapper() {
        return this.mapper;
    }
    
    public ConfigPlatform platform() {
        return this.platform;
    }
    
    public <V extends C> V load(final String name, final Class<V> configClass) {
        return this.load(name, configClass, ConfigPersistOptions.DEFAULT);
    }
    
    public <V extends C> V load(final String name, final Class<V> configClass, final Consumer<ConfigPersistOptions> options) {
        return this.load(name, configClass, loadOptions(options));
    }
    
    public <V extends C> V load(final String name, final Class<V> configClass, final ConfigPersistOptions options) {
        final AtomicBoolean shouldSave = new AtomicBoolean(false);
        final Optional<String> data = this.loader.load(name, options);
        Optional<V> config = data.flatMap(x -> this.mapper.map(x, (Class<Config>)configClass, options));
        if (config.isEmpty()) {
            shouldSave.set(true);
            if (data.isPresent()) {
                this.backupConfigFile(name, options);
            }
            config = this.creator.create(name, configClass, options);
        }
        config.ifPresentOrElse(c -> {
            this.updateConfig(name, c);
            if (!options.isSilent()) {
                this.platform.info(ServerPlatform.l10n.get("config.manager.loaded", new Object[] { name }));
            }
            if (shouldSave.get()) {
                this.save((C)c, options);
            }
            return;
        }, () -> {
            if (!options.isSilent()) {
                this.platform.info(ServerPlatform.l10n.get("config.manager.cantLoad", new Object[] { name }));
            }
            this.platform.disable();
            return;
        });
        return config.orElse(null);
    }
    
    public <V extends C> void updateConfig(final String name, final V instance) {
        final C previous = this.configs.put(name, instance);
        if (previous != null) {
            previous.onUnload();
        }
        instance.setName(name);
        instance.setManager(this);
        instance.onLoad();
    }
    
    public void backupConfigFile(final String name, final Consumer<ConfigPersistOptions> options) {
        this.backupConfigFile(name, loadOptions(options));
    }
    
    public void backupConfigFile(final String name, final ConfigPersistOptions options) {
        final Path original = this.getPath(name);
        final Path backup = this.getPath(name + " " + new Timestamp(System.currentTimeMillis()).toString().replace(":", "-"));
        if (!options.isSilent()) {
            this.platform.warning(ServerPlatform.l10n.get("config.manager.backup", new Object[] { name, backup }));
        }
        Utils.copy(original, backup);
    }
    
    public <V extends C> void save(final V config) {
        this.save(config, __ -> {});
    }
    
    public void save(final C config, final Consumer<ConfigPersistOptions> options) {
        this.save(config, loadOptions(options));
    }
    
    public void save(final C config, final ConfigPersistOptions options) {
        if (config == null) {
            return;
        }
        this.mapper.map(config, options).ifPresentOrElse(data -> this.persister.persist((C)config, data, this.getPath(config.name()), options), () -> {
            if (!options.isSilent()) {
                this.platform.info(ServerPlatform.l10n.get("config.manager.cantMap", new Object[] { config.name() }));
            }
        });
    }
    
    public void saveAll() {
        this.saveAll(__ -> {});
    }
    
    public void saveAll(final Consumer<ConfigPersistOptions> options) {
        this.saveAll(loadOptions(options));
    }
    
    public void saveAll(final ConfigPersistOptions options) {
        if (options.isAsync()) {
            options.async(false);
            this.platform.runAsync(() -> this.saveAll0(options));
        }
        else {
            this.saveAll0(options);
        }
    }
    
    public boolean reload(final Sender sender, final C config) {
        if (!(config instanceof Reloadable)) {
            return false;
        }
        final Reloadable reloadable = (Reloadable)config;
        if (reloadable.reload()) {
            sender.sendMessage(ServerPlatform.l10n.get("config.manager.reloaded", new Object[] { config.name() }));
            return true;
        }
        sender.sendMessage(ServerPlatform.l10n.get("config.manager.cantReload", new Object[] { config.name() }));
        return false;
    }
    
    public List<C> reloadAll(final Sender sender) {
        final List<C> reloaded = new ArrayList<C>();
        this.configs.forEach((name, config) -> {
            if (this.reload(sender, (C)config)) {
                this.findConfig(config.name());
                Objects.requireNonNull(reloaded);
                final Optional<C> optional;
                optional.ifPresent(reloaded::add);
            }
            return;
        });
        return reloaded;
    }
    
    protected void saveAll0(final ConfigPersistOptions options) {
        if (!options.isSilent()) {
            this.platform.info(ServerPlatform.l10n.get("config.manager.saveAll", new Object[0]));
        }
        this.configs.values().forEach(config -> {
            if (config.saveAllEnabled()) {
                this.save((C)config, options);
            }
        });
    }
    
    public Path getPath(final String name) {
        return this.platform.dataFolder().resolve(name + ".yml");
    }
    
    public <V extends C> String toString(final V config) {
        return this.mapper.map(config, ConfigPersistOptions.DEFAULT).orElse(null);
    }
    
    public Set<String> getConfigNames(final Predicate<C> predicate) {
        return this.configs.values().stream().filter(predicate).map((Function<? super C, ?>)Config::name).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public void scheduleAutosave(final Duration frequency, final Consumer<ConfigPersistOptions> options) {
        this.platform.schedule(() -> this.saveAll(loadOptions(options)), frequency, loadOptions(options).isAsync());
    }
    
    public Optional<C> findConfig(final String name) {
        return Optional.ofNullable(this.configs.get(name));
    }
    
    static {
        managers = new HashMap<String, ConfigManager<? extends Config<?>>>();
    }
}
