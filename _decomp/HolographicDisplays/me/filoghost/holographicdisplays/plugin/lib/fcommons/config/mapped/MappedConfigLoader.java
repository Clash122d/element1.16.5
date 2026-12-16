// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped;

import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigSaveException;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigLoadException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import java.nio.file.Path;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigValue;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigPath;
import java.util.Map;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigLoader;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;

public class MappedConfigLoader<T extends MappedConfig>
{
    private final TypeInfo<T> mappedTypeInfo;
    private ConfigMapper<T> configMapper;
    private final ConfigLoader configLoader;
    private Map<ConfigPath, ConfigValue> defaultValues;
    
    public MappedConfigLoader(final Path rootDataFolder, final Path configPath, final Class<T> mappedConfigClass) {
        this.mappedTypeInfo = TypeInfo.of(mappedConfigClass);
        this.configLoader = new ConfigLoader(rootDataFolder, configPath);
    }
    
    protected ConfigMapper<T> getMapper() throws ConfigMappingException {
        if (this.configMapper == null) {
            this.configMapper = new ConfigMapper<T>(this.mappedTypeInfo);
        }
        return this.configMapper;
    }
    
    @NotNull
    public T load() throws ConfigLoadException {
        final Config config = this.configLoader.load();
        try {
            final T mappedObject = this.getMapper().newMappedObjectInstance();
            mappedObject.beforeLoad(config);
            this.getMapper().setFieldsFromConfig(mappedObject, config);
            return mappedObject;
        }
        catch (final ConfigMappingException e) {
            throw new ConfigLoadException(e.getMessage(), e);
        }
        catch (final ConfigValueException e2) {
            throw new ConfigLoadException("Invalid \"" + e2.getConfigPath() + "\", " + e2.getMessage());
        }
    }
    
    @NotNull
    public T init() throws ConfigLoadException, ConfigSaveException {
        final Config config = this.configLoader.init();
        try {
            final T mappedObject = this.getMapper().newMappedObjectInstance();
            final boolean modifiedBeforeLoad = mappedObject.beforeLoad(config);
            if (this.defaultValues == null) {
                this.defaultValues = this.getMapper().getFieldsAsConfigValues(mappedObject);
            }
            final boolean addedNewDefaultValues = this.addMissingDefaultValues(config, this.defaultValues);
            this.getMapper().setFieldsFromConfig(mappedObject, config);
            if (modifiedBeforeLoad || addedNewDefaultValues) {
                this.saveInternal(mappedObject, config, false);
            }
            return mappedObject;
        }
        catch (final ConfigMappingException e) {
            throw new ConfigLoadException(e.getMessage(), e);
        }
        catch (final ConfigValueException e2) {
            throw new ConfigLoadException("Invalid \"" + e2.getConfigPath() + "\", " + e2.getMessage());
        }
    }
    
    private boolean addMissingDefaultValues(final ConfigSection config, final Map<ConfigPath, ConfigValue> defaultValues) {
        boolean modified = false;
        for (final Map.Entry<ConfigPath, ConfigValue> entry : defaultValues.entrySet()) {
            if (!config.contains(entry.getKey())) {
                config.set(entry.getKey(), entry.getValue());
                modified = true;
            }
        }
        return modified;
    }
    
    public boolean saveIfDifferent(@NotNull final T newMappedObject) throws ConfigLoadException, ConfigSaveException {
        if (!this.configLoader.fileExists()) {
            this.save(newMappedObject);
            return true;
        }
        final Config config = this.configLoader.load();
        try {
            if (this.getMapper().equalsConfig(newMappedObject, config)) {
                return false;
            }
            this.saveInternal(newMappedObject, config, true);
            return true;
        }
        catch (final ConfigMappingException e) {
            throw new ConfigLoadException(e.getMessage(), e);
        }
    }
    
    public void save(@NotNull final T mappedObject) throws ConfigSaveException {
        this.saveInternal(mappedObject, new Config(), true);
    }
    
    private void saveInternal(@NotNull final T mappedObject, @NotNull final Config config, final boolean writeMappedObject) throws ConfigSaveException {
        if (writeMappedObject) {
            try {
                this.getMapper().setConfigFromFields(mappedObject, config);
            }
            catch (final ConfigMappingException e) {
                throw new ConfigSaveException(e.getMessage(), e);
            }
        }
        config.setHeader(mappedObject.getHeader());
        this.configLoader.save(config);
    }
    
    public Path getFile() {
        return this.configLoader.getFile();
    }
}
